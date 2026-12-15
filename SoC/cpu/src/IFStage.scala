package cpu
import chisel3._
import chisel3.util._

// IF 阶段顶层：IF（取指 + 预译码）+ Branch（BTB/BHT/RAS 预测）。
// 对外暴露：指令 + 指令 PC + 预测 token（pred_taken / pred_next_pc / is_b）；
// EX 把实际结果 + token 送回来，Branch 算 wrong → 通过 if_.io.flush 冲刷并重定向。
class IFStage extends Module {
  val io = IO(new Bundle {
    // 取指存储接口（读）
    val if_interface = new IF_interface
    // 与 ID 的握手
    val stall_in = Input(Bool())
    val stall_out = Output(Bool())
    val inst_out = Output(UInt(32.W))
    val inst_valid_o = Output(Bool())
    val inst_pc = Output(UInt(32.W))
    val inst_take = Output(Bool())
    // 预测 token（随指令进流水线，EX 再送回来比对）
    val pred_taken_o = Output(Bool())
    val pred_next_pc_o = Output(UInt(32.W))
    val is_b_o = Output(Bool())
    // EX 报 wrong 的那一拍（= Branch 的 wrong_predict，也用来 flush ID）
    val wrong = Output(Bool())
    // FENCE.I（IF 内部）
    val pipe_drained = Input(Bool())
    val icache_invalidate = Output(Bool())
    val icache_invalidate_done = Input(Bool())
    // EX 送回来的实际结果
    val pc_ex = Input(UInt(32.W))
    val jump_ex = Input(Bool())
    val jump_ex_addr = Input(UInt(32.W))
    // EX 送回来的 token
    val pred_taken_ex = Input(Bool())
    val pred_next_pc_ex = Input(UInt(32.W))
    val is_b_ex = Input(Bool())
  })

  val if_ = Module(new IF)
  val br  = Module(new Branch)

  // 取指存储接口：直通
  io.if_interface.read.addr.valid := if_.io.if_interface.read.addr.valid
  io.if_interface.read.addr.bits  := if_.io.if_interface.read.addr.bits
  if_.io.if_interface.read.addr.ready := io.if_interface.read.addr.ready
  if_.io.if_interface.read.data.valid := io.if_interface.read.data.valid
  if_.io.if_interface.read.data.bits  := io.if_interface.read.data.bits
  io.if_interface.read.data.ready := if_.io.if_interface.read.data.ready

  if_.io.stall_in := io.stall_in
  io.stall_out := if_.io.stall_out
  io.inst_out := if_.io.inst_out
  io.inst_valid_o := if_.io.inst_valid_o
  io.inst_pc := if_.io.inst_pc
  io.inst_take := if_.io.inst_take_o
  if_.io.pipe_drained := io.pipe_drained
  if_.io.icache_invalidate_done := io.icache_invalidate_done
  io.icache_invalidate := if_.io.icache_invalidate

  // IF 预译码 → Branch
  br.io.pc_if      := if_.io.inst_pc
  br.io.ras_type   := if_.io.ras_type
  br.io.is_jal     := if_.io.is_jal_o
  br.io.is_jalr    := if_.io.is_jalr_o
  br.io.is_b       := if_.io.is_b_o
  br.io.jal_target := if_.io.jal_target
  br.io.inst_take  := if_.io.inst_take_o
  br.io.btb_bht_en := if_.io.btb_bht_en

  // Branch 预测 → IF；wrong 时 IF 用 EX 的纠正地址（jump_ex_addr）冲刷并重定向
  if_.io.jump    := br.io.jump
  if_.io.flush   := br.io.wrong_predict
  if_.io.next_pc := Mux(br.io.wrong_predict, io.jump_ex_addr, br.io.jump_addr)

  // EX 回送
  br.io.pc_ex           := io.pc_ex
  br.io.jump_ex         := io.jump_ex
  br.io.jump_ex_addr    := io.jump_ex_addr
  br.io.pred_taken_ex   := io.pred_taken_ex
  br.io.pred_next_pc_ex := io.pred_next_pc_ex
  br.io.is_b_ex         := io.is_b_ex

  // 预测 token
  io.pred_taken_o := br.io.jump
  io.pred_next_pc_o := br.io.jump_addr
  io.is_b_o := if_.io.is_b_o
  io.wrong := br.io.wrong_predict
}