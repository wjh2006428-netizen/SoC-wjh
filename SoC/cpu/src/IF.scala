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
      val jump = Input(Bool())                // 预测跳转：只改下一次取指的地址，不冲刷当前指令
      val inst_out = Output(UInt(32.W))
      val inst_valid_o = Output(Bool())
      // FENCE.I：inst_pc 是随指令走的 PC；pipe_drained 表示后端全是 NOP（排空完成）；
      // icache_invalidate / icache_invalidate_done 是与 I-Cache 的无效化握手
      val inst_pc = Output(UInt(32.W))
      val pipe_drained = Input(Bool())
      val icache_invalidate = Output(Bool())
      val icache_invalidate_done = Input(Bool())
      val ras_type = Output(RAS_TYPE())
      val btb_bht_en = Output(Bool())
      // [新改] EX 纠正错误预测时用 flush 冲刷 IF；预测跳转只用 jump
      val flush = Input(Bool())
      // [新改] 预译码结果送 Branch
      val is_jal_o = Output(Bool())
      val is_jalr_o = Output(Bool())
      val is_b_o = Output(Bool())
      // [新改] JAL 目标（pc + J-imm），只在 is_jal_o=1 时有效
      val jal_target = Output(UInt(32.W))
      // [新改] 本拍指令被取走（RAS 更新用）
      val inst_take_o = Output(Bool())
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
  // FENCE.I 状态：fence_pending 正在处理；invalidating 已发无效化、等 done
  val fence_pending = RegInit(false.B)
  val invalidating  = RegInit(false.B)
  // 交付给下游的指令字；inst_available 表示本拍有指令可交付
  val delivered      = Mux(buf_valid, buf_inst, resp.bits)
  val inst_available = buf_valid || (resp.fire && !kill)
  // 检测 FENCE.I（opcode=0001111, funct3=001）；flush 优先
  val fence_dec = WireInit(false.B)
  fence_dec := inst_available && !io.flush &&
               delivered(6,0) === "b0001111".U && delivered(14,12) === "b001".U
  // fence 等待期间不再发取指请求
  req.valid  := can_issue && !buf_valid && !fence_pending
  req.bits   := Mux(kill, kill_addr, pc.io.pc)
  resp.ready := !buf_valid
  // [新改] 只有 flush 才让当前指令无效；预测跳转（jump）不杀指令
  val inst_valid = inst_available && !io.flush
  // FENCE.I 那一拍和之后的填充都输出 NOP（0x00000013）
  val fence_active = fence_pending || fence_dec
  io.inst_out     := Mux(fence_active, 0x00000013.U(32.W), delivered)
  // fence 期间 inst_valid_o 保持 1（让后端排空）；flush 优先
  val inst_valid_o_w = Mux(fence_active, !io.flush, inst_valid)
  io.inst_valid_o := inst_valid_o_w
  // 指令 PC；fence 期间 PC 冻在 FENCE.I+4，输出 pc-4 = FENCE.I
  io.inst_pc      := Mux(fence_pending, pc.io.pc - 4.U, pc.io.pc)
  io.stall_out    := !inst_valid_o_w
  val inst_take = inst_valid_o_w && !io.stall_in
  // [新改] 预测跳转只在指令被取走的那一拍改 PC（停顿期间 inst_pc 要留在当前指令地址）
  val predict_take = io.jump && inst_take && !io.flush
  pc.io.jump    := io.flush || predict_take
  pc.io.next_pc := io.next_pc
  // fence 期间冻结 PC（否则 filler 每拍被取走，PC 会一路 +4）
  pc.io.stall   := fence_pending || !inst_take
  when (resp.fire) {
    can_issue := true.B
    kill      := false.B
  } .otherwise {
    when (req.fire) {
      can_issue := false.B
    }
    // [新改] 只有 flush 才需要杀在途请求；fence 期间 req.valid=0 且没有在途请求时不置 kill
    when (io.flush && !buf_valid && (req.valid || !can_issue)) {
      when (req.valid && !req.fire && !kill) {
        kill_addr := pc.io.pc
      }
      kill := true.B
    }
  }
  // FENCE.I 进入等待；flush 或无效化完成时退出
  when (fence_dec && inst_take) {
    fence_pending := true.B
  }
  when (io.flush) {
    fence_pending := false.B
  }
  when (io.icache_invalidate_done) {
    fence_pending := false.B
    invalidating  := false.B
  }
  // 排空后向 I-Cache 发无效化请求，等 done 再恢复取指
  when (fence_pending && io.pipe_drained && !io.flush) {
    invalidating := true.B
  }
  io.icache_invalidate := invalidating
  when (io.flush || inst_take) {
    buf_valid := false.B
  } .elsewhen (resp.fire && !kill) {
    buf_inst  := resp.bits
    buf_valid := true.B
  }
  // 预译码：只有真正有指令交付时才算数（没有指令时 inst_out 可能是总线上的垃圾）
  // [新改] 用 inst_valid_o_w 门控
  val is_jal  = inst_valid_o_w && io.inst_out(6,0) === "b1101111".U
  val is_jalr = inst_valid_o_w && io.inst_out(6,0) === "b1100111".U
  val is_b    = inst_valid_o_w && io.inst_out(6,0) === "b1100011".U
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
  // [新改] JAL 在 IF 直接算目标，不进 BTB/BHT；JALR 的 NONE/PUSH 走 BTB，POP/POP_PUSH 走 RAS；
  //        条件分支走 BTB/BHT
  io.btb_bht_en := is_b || (is_jalr && (ras_type === RAS_TYPE.NONE || ras_type === RAS_TYPE.PUSH))
  io.ras_type := ras_type
  // [新改] 预译码结果送 Branch
  io.is_jal_o := is_jal
  io.is_jalr_o := is_jalr
  io.is_b_o := is_b
  // [新改] JAL 目标 = inst_pc + J-imm（J-imm 的位序：inst[31|19:12|20|30:21|0]）
  io.jal_target := io.inst_pc + sign_ext(
    Cat(io.inst_out(31), io.inst_out(19,12), io.inst_out(20), io.inst_out(30,21), 0.U(1.W)), 32)
  io.inst_take_o := inst_take
}
