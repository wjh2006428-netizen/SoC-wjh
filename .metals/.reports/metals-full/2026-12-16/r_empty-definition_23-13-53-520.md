error id: file://<WORKSPACE>/SoC/cpu/src/CSR.scala:elsewhen.
file://<WORKSPACE>/SoC/cpu/src/CSR.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 798
uri: file://<WORKSPACE>/SoC/cpu/src/CSR.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class CSR extends Module {
    val io = IO(new Bundle {
        val addr = Input(UInt(12.W)),
        val csr_wdata = Input(UInt(32.W)),
        val is_csr = Input(Bool()),
        val csr_op = Input(CSR_OP()),
        val csr_type = Input(CSR_TYPE()),
        val is_ecall = Input(Bool()),
        val is_ebreak = Input(Bool()),
        val pc_i = Input(UInt(32.W)),
        val is_mret = Input(Bool()),
        val csr_rdata = Output(UInt(32.W)),
        val csr_rdata_valid = Output(Bool()),
        val jump_pc = Output(UInt(32.W)),
        val mei_req = Input(Bool()),
        val flush = Output(Bool()),

    })
    val csr_data = RegInit(VecInit(Seq.fill(4096)(0.U(32.W))))
    when(io.mei_req){
        csr_data(0x344)(11) := 1.B
    }.els@@ewhen(io.is_ecall){
        csr_data(0x342) := "0x0000000B".U
        csr_data(0x341) := io.pc_i
        csr_data(0x300)(3) := 0.B
        csr_data(0x300)(7) := csr_data(0x300)(3)
        csr_data(0x300)(12,11) := "b11".U
        csr_data(0x343) := 0.U(32.W)
        io.jump_pc := csr_data(0x305)
    }.elsewhen(io.is_ebreak){
        csr_data(0x342) := "0x00000003".U
        csr_data(0x341) := io.pc_i
        csr_data(0x300)(3) := 0.B
        csr_data(0x300)(7) := csr_data(0x300)(3)
        csr_data(0x300)(12,11) := "b11".U
        csr_data(0x343) := 0.U(32.W)
        io.jump_pc := csr_data(0x305)
    }.elsewhen(io.is_mret){
        io.jump_pc := csr_data(0x341)
        csr_data(0x300)(3) := csr_data(0x300)(7)
        csr_data(0x300)(12,11) := "b11".U
        csr_data(0x300)(7) := 1.B
    }.elsewhen(io.is_csr){
        when(io.csr_op === CSR_OP.CSRRW||io.csr_op === CSR_OP.CSRRWI){
            csr_data(io.addr) := io.csr_wdata
            when(io.csr_type === CSR_TYPE.W){
                io.csr_rdata := 0.U(32.W)
            }.otherwise{
                io.csr_rdata := csr_data(io.addr)
            }
        }.elsewhen(io.csr_op === CSR_OP.CSRRS||io.csr_op === CSR_OP.CSRRSI){
            when(io.csr_type === CSR_TYPE.R){
                io.csr_rdata := csr_data(io.addr)
            }.otherwise{
                io.csr_rdata := 0.U(32.W)
            }
            csr_data(io.addr) := io.csr_wdata | csr_data(io.addr)
        }.elsewhen(io.csr_op === CSR_OP.CSRRC||io.csr_op === CSR_OP.CSRRCI){
            when(io.csr_type === CSR_TYPE.R){
                io.csr_rdata := csr_data(io.addr)
            }.otherwise{
                io.csr_rdata := 0.U(32.W)
            }
            csr_data(io.addr) := csr_data(io.addr) & (~io.csr_wdata)
        }
    }.otherwise{
        io.csr_rdata := 0.U(32.W)
    }
    when()
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 