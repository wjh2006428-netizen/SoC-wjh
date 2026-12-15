package cpu
import chisel3._
import chisel3.util._
class BHT extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W))
        val pc_ex = Input(UInt(32.W))
        val enable = Input(Bool())
        val jump_ex = Input(Bool())
        // [新改] EX 的是条件分支，本拍才更新方向计数器
        val update = Input(Bool())
        val jump_if = Output(Bool())
    })
    val bht_idx_if = io.pc_if(9,2)
    val bht_idx_ex = io.pc_ex(9,2)
    val bht_data = RegInit(VecInit(Seq.fill(256)(0.U(2.W))))
    io.jump_if := Mux(io.enable,bht_data(bht_idx_if)>1.U,false.B)
    // [新改] taken +1 / not-taken -1（饱和）
    when(io.update){
        when(io.jump_ex){
            bht_data(bht_idx_ex) := Mux(bht_data(bht_idx_ex)===3.U,3.U,bht_data(bht_idx_ex)+1.U)
        }.otherwise{
            bht_data(bht_idx_ex) := Mux(bht_data(bht_idx_ex)===0.U,0.U,bht_data(bht_idx_ex)-1.U)
        }
    }
}