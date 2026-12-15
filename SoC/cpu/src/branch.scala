package cpu
import chisel3._
import chisel3.util._
class Branch extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W))
        val pc_ex = Input(UInt(32.W))
        val ras_type = Input(RAS_TYPE())
        val is_jal = Input(Bool())
        val is_jalr = Input(Bool())
        // [新改] 预译码的 is_b、IF 算好的 JAL 目标、IF 的取走握手
        val is_b = Input(Bool())
        val jal_target = Input(UInt(32.W))
        val inst_take = Input(Bool())
        val btb_bht_en = Input(Bool())
        val jump = Output(Bool())
        val jump_addr = Output(UInt(32.W))
        val jump_ex = Input(Bool())
        val jump_ex_addr = Input(UInt(32.W))
        // [新改] 随指令到 EX 的预测 token（替代原来的 3 级移位寄存器）
        val pred_taken_ex = Input(Bool())
        val pred_next_pc_ex = Input(UInt(32.W))
        val is_b_ex = Input(Bool())
        val wrong_predict = Output(Bool())
    })
    val btb = Module(new BTB())
    val bht = Module(new BHT())
    val ras = Module(new RAS(8))
    // [新改] enable = 走 BTB/BHT 通道；否则走 RAS 通道（只给 POP/POP_PUSH 用）
    val enable = Wire(Bool())
    enable := io.btb_bht_en || (((io.ras_type === RAS_TYPE.POP)||(io.ras_type === RAS_TYPE.POP_PUSH))&&(ras.io.empty === true.B))
    // [新改] 预测：JAL 用 IF 算好的目标；JALR/B 走 BTB/BHT；POP/POP_PUSH 走 RAS
    val pred_take = WireInit(false.B)
    val pred_target = WireInit(0.U(32.W))
    pred_take := Mux(io.is_jal, true.B,
                 Mux(enable, !btb.io.miss && (io.is_jalr || (io.is_b && bht.io.jump_if)), io.is_jalr))
    pred_target := Mux(io.is_jal, io.jal_target, Mux(enable, btb.io.target_if, ras.io.taget_if))
    io.jump := pred_take
    io.jump_addr := Mux(pred_take, pred_target, io.pc_if + 4.U)
    // [新改] wrong：与 EX 送回来的 token 比较
    val wrong = WireInit(false.B)
    wrong := (io.pred_taken_ex =/= io.jump_ex) || (io.pred_next_pc_ex =/= io.jump_ex_addr)
    io.wrong_predict := wrong
    btb.io.pc_if     := io.pc_if
    btb.io.pc_ex     := io.pc_ex
    btb.io.enable    := enable
    btb.io.jump_ex   := io.jump_ex
    btb.io.target_ex := io.jump_ex_addr
    bht.io.pc_if   := io.pc_if
    bht.io.pc_ex   := io.pc_ex
    bht.io.enable  := enable
    bht.io.jump_ex := io.jump_ex
    // [新改] 只有条件分支才训练 BHT
    bht.io.update  := io.is_b_ex
    ras.io.pc_if    := io.pc_if
    ras.io.pc_ex    := io.pc_ex
    ras.io.ras_type := io.ras_type
    ras.io.wrong    := wrong
    // [新改] RAS 只在指令被取走时更新
    ras.io.inst_take := io.inst_take
}
