package cpu
import chisel3._
import chisel3.util._
class RAS (val depth: Int) extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W))
        val pc_ex = Input(UInt(32.W))
        val ras_type = Input(RAS_TYPE())
        val taget_if = Output(UInt(32.W))
        val wrong = Input(Bool())
        val empty = Output(Bool())
        val full = Output(Bool())
        val inst_take = Input(Bool())      // [新改] 指令被取走：本拍才更新 RAS
    })
    val ras_data = RegInit(VecInit(Seq.fill(depth)(0.U(32.W))))
    // [新改] ptr 多留一位（0..depth），深度满时 ptr === depth；原先 log2Ceil(depth) 位会在 depth-1 时回绕
    val ptr = RegInit(0.U(log2Ceil(depth+1).W))
    // [新改] 整栈快照：上一次 inst_take 之前的状态；wrong 时恢复到它
    val snap_ptr  = RegInit(0.U(log2Ceil(depth+1).W))
    val snap_data = RegInit(VecInit(Seq.fill(depth)(0.U(32.W))))

    def push(target: UInt): Unit = {
        when(ptr < depth.U){
            ras_data(ptr(log2Ceil(depth)-1, 0)) := target
            ptr := ptr + 1.U
        }
    }
    def pop(): Unit = {
        when(ptr > 0.U){
            io.taget_if := ras_data((ptr - 1.U)(log2Ceil(depth)-1, 0))
            ptr := ptr - 1.U
        }
    }
    def pop_push(target: UInt): Unit = {
        when(ptr > 0.U){
            io.taget_if := ras_data((ptr - 1.U)(log2Ceil(depth)-1, 0))
            ras_data((ptr - 1.U)(log2Ceil(depth)-1, 0)) := target
        }
    }
    def updateRas(ras_type: RAS_TYPE.Type, target: UInt): Unit = {
        switch(ras_type) {
            is(RAS_TYPE.PUSH)     { push(target) }
            is(RAS_TYPE.POP)      { pop() }
            is(RAS_TYPE.POP_PUSH) { pop_push(target) }
            is(RAS_TYPE.NONE)     { }
        }
    }
    // [新改] taget_if 默认 0：非 POP/POP_PUSH 时没有预测目标
    io.taget_if := 0.U(32.W)
    io.empty := (ptr === 0.U)
    io.full  := (ptr === depth.U)

    // [新改] 只在指令被取走时更新；wrong 时恢复到上一次 inst_take 之前的快照
    //        （那条被误预测指令自己的 push/pop 保留，撤销的是它后面年轻指令的改动）
    when(io.wrong){
        ptr := snap_ptr
        ras_data := snap_data
    } .elsewhen(io.inst_take){
        snap_ptr := ptr
        snap_data := ras_data
        updateRas(io.ras_type, io.pc_if + 4.U)
    }
}