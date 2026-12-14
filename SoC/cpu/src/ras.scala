package cpu
import chisel3._
import chisel3.util._
class RAS (val depth: Int) extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W)),
        val pc_ex = Input(UInt(32.W)),
        val ras_type = Input(RAS_TYPE()),
        val taget_if = Output(UInt(32.W)),
        val wrong = Input(Bool()),
        val empty = Output(Bool()),
        val full = Output(Bool())
    })
    val ras_data = RegInit(VecInit(Seq.fill(depth)(0.U(32.W))))
    val ptr = RegInit(0.U(log2Ceil(depth).W))
    def push(target: UInt): Unit = {
        when(ptr < depth.U){
            ras_data(ptr) := target
            ptr := ptr + 1.U
        }.otherwise {
            ras_data(ptr) := ras_data(ptr)
            ptr := ptr
        }
    }
    def pop(): Unit = {
        when(ptr > 0.U){
            io.taget_if := ras_data(ptr-1.U)
            ptr := ptr - 1.U
        }.otherwise {
            io.taget_if := 0.U
            ptr := ptr
        }
    }
    def pop_push(target: UInt): Unit = {
        when(ptr > 0.U){
            io.taget_if := ras_data(ptr-1.U)
            ras_data(ptr-1.U) := target
        }.otherwise {
            io.taget_if := 0.U
            ptr := ptr
        }
    }
    def updateRas(ras_type: RAS_TYPE(), target: UInt): Unit = {
        switch(ras_type) {
            is(RAS_TYPE.PUSH)     { push(target) }
            is(RAS_TYPE.POP)      { pop() }
            is(RAS_TYPE.POP_PUSH) { pop_push(target) }
            is(RAS_TYPE.NONE)     { }
        }
    }
    val databackup = RegInit(0.U(32.W))
    val ptrbackup = RegInit(0.U(log2Ceil(depth).W))
    databackup := ras_data(ptr-1.U)
    ptrbackup := ptr-1.U
    val databackup1 = RegNext(databackup)
    val ptrbackup1 = RegNext(ptrbackup)
    val databackup2 = RegNext(databackup1)
    val ptrbackup2 = RegNext(ptrbackup1)
    when(io.wrong){
        ras_data(ptrbackup1) := databackup1
        ras_data(ptrbackup2) := databackup2
        ptr := ptrbackup2
    }.otherwise {
        updateRas(io.ras_type, io.pc_if+4.U)
    }
    io.empty := (ptr === 0.U)
    io.full := (ptr === (depth-1).U)
}