package cpu
import chisel3._
import chisel3.util._
class CSR extends Module {
    val io = IO(new Bundle {
        val addr = Input(UInt(12.W))
        val csr_wdata = Input(UInt(32.W))
        val is_csr = Input(Bool())
        val csr_op = Input(CSR_OP())
        val is_ecall = Input(Bool())
        val is_ebreak = Input(Bool())
        val pc_i = Input(UInt(32.W))
        val is_mret = Input(Bool())
        val csr_rdata = Output(UInt(32.W))
        val csr_rdata_valid = Output(Bool())
        val jump_pc = Output(UInt(32.W))
        val mei_req = Input(Bool())
        val req_take = Output(Bool())
        val trap_taken = Output(Bool())
        val mret_taken = Output(Bool())
    })
    val mstatus  = RegInit(0.U(32.W))   // 0x300
    val mie      = RegInit(0.U(32.W))   // 0x304
    val mtvec    = RegInit(0.U(32.W))   // 0x305
    val mscratch = RegInit(0.U(32.W))   // 0x340
    val mepc     = RegInit(0.U(32.W))   // 0x341
    val mcause   = RegInit(0.U(32.W))   // 0x342
    val mtval    = RegInit(0.U(32.W))   // 0x343
    val mip      = RegInit(0.U(32.W))   // 0x344
    val csr_we = (io.csr_op === CSR_OP.CSRRW || io.csr_op === CSR_OP.CSRRWI) ||
                 (io.csr_wdata =/= 0.U)
    val req_take = io.mei_req & mie(11) & mstatus(3)
    io.req_take := req_take
    io.trap_taken := req_take || io.is_ecall || io.is_ebreak
    io.mret_taken := io.is_mret
    io.csr_rdata := 0.U(32.W)
    io.csr_rdata_valid := io.is_csr
    when (io.is_csr) {
        switch (io.addr) {
            is (0x300.U) { io.csr_rdata := mstatus }
            is (0x304.U) { io.csr_rdata := mie }
            is (0x305.U) { io.csr_rdata := mtvec }
            is (0x340.U) { io.csr_rdata := mscratch }
            is (0x341.U) { io.csr_rdata := mepc }
            is (0x342.U) { io.csr_rdata := mcause }
            is (0x343.U) { io.csr_rdata := mtval }
            is (0x344.U) { io.csr_rdata := (mip & "hFFFFF7FF".U) | Mux(io.mei_req, "h800".U, 0.U) }
        }
    }
    def nextVal(old: UInt): UInt = {
        Mux(io.csr_op === CSR_OP.CSRRS || io.csr_op === CSR_OP.CSRRSI, old | io.csr_wdata,
        Mux(io.csr_op === CSR_OP.CSRRC || io.csr_op === CSR_OP.CSRRCI, old & (~io.csr_wdata),
            io.csr_wdata))
    }

    def trapMstatus(old: UInt): UInt =
        (old & "hFFFFE777".U) | "h1800".U | Mux(old(3), "h80".U, 0.U)
    def mretMstatus(old: UInt): UInt =
        (old & "hFFFFE777".U) | "h1800".U | "h80".U | Mux(old(7), "h8".U, 0.U)

    when (req_take) {
        mepc    := io.pc_i
        mcause  := "h8000000B".U
        mtval   := 0.U(32.W)
        mstatus := trapMstatus(mstatus)
    } .elsewhen (io.is_ecall) {
        mepc    := io.pc_i
        mcause  := "h0000000B".U
        mtval   := 0.U(32.W)
        mstatus := trapMstatus(mstatus)
    } .elsewhen (io.is_ebreak) {
        mepc    := io.pc_i
        mcause  := "h00000003".U
        mtval   := 0.U(32.W)
        mstatus := trapMstatus(mstatus)
    } .elsewhen (io.is_mret) {
        mstatus := mretMstatus(mstatus)
    } .elsewhen (io.is_csr) {
        when (csr_we) {
            switch (io.addr) {
                is (0x300.U) { mstatus := nextVal(mstatus) }
                is (0x304.U) { mie := nextVal(mie) }
                is (0x305.U) { mtvec := io.csr_wdata & "hFFFFFFFC".U }
                is (0x340.U) { mscratch := nextVal(mscratch) }
                is (0x341.U) { mepc := nextVal(mepc) }
                is (0x342.U) { mcause := nextVal(mcause) }
                is (0x343.U) { mtval := nextVal(mtval) }
                is (0x344.U) { mip := nextVal(mip) }
            }
        }
    }

    io.jump_pc := Mux(io.trap_taken, mtvec, Mux(io.mret_taken, mepc, 0.U))
}