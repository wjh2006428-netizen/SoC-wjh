package cpu
import chisel3._
import chisel3.util._
class BTB extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W))
        val pc_ex = Input(UInt(32.W))   // ex 返回的 pc
        val enable = Input(Bool())
        val jump_ex = Input(Bool())
        val target_if = Output(UInt(32.W))
        val target_ex = Input(UInt(32.W))
        val miss = Output(Bool())
    })
    val btb_idx_if = io.pc_if(6,2)
    val btb_idx_ex = io.pc_ex(6,2)
    val btb_tag_if = io.pc_if(31,7)
    val btb_tag_ex = io.pc_ex(31,7)
    val btb_valid = RegInit(VecInit(Seq.fill(32)(false.B)))
    val btb_tag = RegInit(VecInit(Seq.fill(32)(0.U(25.W))))
    val btb_data = RegInit(VecInit(Seq.fill(32)(0.U(32.W))))
    val hit = WireInit(0.B)
    hit := Mux(io.enable,btb_tag(btb_idx_if)===btb_tag_if && btb_valid(btb_idx_if),false.B)
    when(hit){
        io.target_if := btb_data(btb_idx_if)
    }.otherwise{
        io.target_if := 0.U
    }
    io.miss := !hit
    // [新改] BTB 项只在 taken 时分配/更新；not-taken 不再失效（方向由 BHT 预测）
    when(io.jump_ex){
        when(btb_tag(btb_idx_ex)===btb_tag_ex && btb_valid(btb_idx_ex)){
            btb_data(btb_idx_ex) := io.target_ex
        } .otherwise {
            btb_valid(btb_idx_ex) := true.B
            btb_tag(btb_idx_ex):=btb_tag_ex
            btb_data(btb_idx_ex) := io.target_ex
        }
    }
}