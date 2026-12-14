package cpu
import chisel3._
import chisel3.util._
object RAS_TYPE extends ChiselEnum {
  val NONE,  PUSH, POP ,POP_PUSH= Value
}
class IF extends Module {
  val io = IO(
    new Bundle {
      val if_interface = new IF_interface
      val stall_in = Input(Bool())
      val stall_out = Output(Bool())
      val next_pc = Input(UInt(32.W))
      val jump = Input(Bool())
      val inst_out = Output(UInt(32.W))
      val inst_valid_o = Output(Bool())
      // ===== 改：新增 FENCE.I 相关端口 =====
      val inst_pc = Output(UInt(32.W))              // 随指令走的 PC
      val pipe_drained = Input(Bool())              // 后端“全级都是 NOP”
      val icache_invalidate = Output(Bool())        // 通知 I-Cache 全无效
      val icache_invalidate_done = Input(Bool())    // I-Cache 完成无效化
      val ras_type = Output(RAS_TYPE())
      val btb_bht_en = Output(Bool())
    }
  )
  val req  = io.if_interface.read.addr
  val resp = io.if_interface.read.data
  val pc        = Module(new PC(0))
  val can_issue = RegInit(true.B)
  val kill      = RegInit(false.B)
  val kill_addr = RegInit(0.U(32.W))
  val buf_valid = RegInit(false.B)
  val buf_inst  = RegInit(0.U(32.W))
  // ===== 改：新增 FENCE.I 状态 =====
  val fence_pending = RegInit(false.B)   // 正在处理 FENCE.I
  val invalidating  = RegInit(false.B)   // 已向 I-Cache 发出无效化，等待 done
  // ===== 改：把“交付给下游的指令字”提出来，供 FENCE.I 检测使用 =====
  val delivered      = Mux(buf_valid, buf_inst, resp.bits)
  val inst_available = buf_valid || (resp.fire && !kill)
  // ===== 改：检测 FENCE.I（opcode=0001111, funct3=001），跳转优先 =====
  val fence_dec = WireInit(false.B)
  fence_dec := inst_available && !io.jump &&
               delivered(6,0) === "b0001111".U && delivered(14,12) === "b001".U
  // ===== 改：fence 等待期间不再发取指请求 =====
  req.valid  := can_issue && !buf_valid && !fence_pending
  req.bits   := Mux(kill, kill_addr, pc.io.pc)
  resp.ready := !buf_valid
  val inst_valid = inst_available && !io.jump
  // ===== 改：FENCE.I 那一拍和之后的填充都输出 NOP（0x00000013）=====
  val fence_active = fence_pending || fence_dec
  io.inst_out     := Mux(fence_active, 0x00000013.U(32.W), delivered)
  // ===== 改：fence 期间 inst_valid_o 保持 1（让后端排空），跳转优先 =====
  val inst_valid_o_w = Mux(fence_active, !io.jump, inst_valid)
  io.inst_valid_o := inst_valid_o_w
  // ===== 改：新增指令 PC；fence 期间 PC 冻在 FENCE.I+4，输出 pc-4 = FENCE.I =====
  io.inst_pc      := Mux(fence_pending, pc.io.pc - 4.U, pc.io.pc)
  io.stall_out    := !inst_valid_o_w
  val inst_take = inst_valid_o_w && !io.stall_in
  pc.io.jump    := io.jump
  pc.io.next_pc := io.next_pc
  // ===== 改：fence 期间冻结 PC（否则 filler 每拍被取走，PC 会一路 +4）=====
  pc.io.stall   := fence_pending || !inst_take
  when (resp.fire) {
    can_issue := true.B
    kill      := false.B
  } .otherwise {
    when (req.fire) {
      can_issue := false.B
    }
    // ===== 改：fence 期间 req.valid=0 且没有在途请求，此时 jump 不能置 kill =====
    when (io.jump && !buf_valid && (req.valid || !can_issue)) {
      when (req.valid && !req.fire && !kill) {
        kill_addr := pc.io.pc
      }
      kill := true.B
    }
  }
  // ===== 改：FENCE.I 进入等待；跳转或无效化完成时退出 =====
  when (fence_dec && inst_take) {
    fence_pending := true.B
  }
  when (io.jump) {
    fence_pending := false.B
  }
  when (io.icache_invalidate_done) {
    fence_pending := false.B
    invalidating  := false.B
  }
  // ===== 改：排空后向 I-Cache 发无效化请求，等 done 再恢复取指 =====
  when (fence_pending && io.pipe_drained && !io.jump) {
    invalidating := true.B
  }
  io.icache_invalidate := invalidating
  when (io.jump || inst_take) {
    buf_valid := false.B
  } .elsewhen (resp.fire && !kill) {
    buf_inst  := resp.bits
    buf_valid := true.B
  }
// 预译码
 val is_jal = io.inst_out(6,0) === "b1101111".U
 val is_jalr = io.inst_out(6,0) === "b1100111".U
 val ras_type = WireInit(RAS_TYPE.NONE)
when(is_jal){
  ras_type := Mux(io.inst_out(11,7)===1.U || io.inst_out(11,7)===5.U, RAS_TYPE.PUSH, RAS_TYPE.NONE)
} .elsewhen(is_jalr){
  when(io.inst_out(11,7)===1.U || io.inst_out(11,7)===5.U){
    when(io.inst_out(19,15)===1.U || io.inst_out(19,15)===5.U){
      ras_type := Mux(io.inst_out(19,15)===io.inst_out(11,7), RAS_TYPE.PUSH, RAS_TYPE.POP_PUSH)
    } .otherwise {
      ras_type := RAS_TYPE.PUSH
    }
  } .otherwise {
    ras_type := Mux(io.inst_out(19,15)===1.U || io.inst_out(19,15)===5.U, RAS_TYPE.POP, RAS_TYPE.NONE)
  }
} .otherwise {
  ras_type := RAS_TYPE.NONE
}
when(ras_type === RAS_TYPE.NONE){
  io.btb_bht_en := true.B
}.otherwise {
  io.btb_bht_en := false.B
}
io.ras_type := ras_type
}
