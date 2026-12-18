package cpu
import chisel3._
import chisel3.util._

// ---------- EX → MEM/WB 流水线寄存器 ----------
// ALU 的结果（rd_data）、写回/访存控制、store_data、PC。
// 约定：stall=1 保持；flush=1 把 valid 清 0（flush 优先于 stall）；
//       valid 单独一个 RegInit(false)，其余数据字段用普通 Reg（valid=0 时不关心）。
class EX_MEM_Bundle extends Bundle {
  val rd_data = UInt(32.W)
  val rd = UInt(5.W)
  val rd_wen = Bool()
  val store_data = UInt(32.W)
  val load = Bool()
  val load_type = LS_OP()
  val store = Bool()
  val store_type = LS_OP()
  val ls_ext = Bool()
  val pc = UInt(32.W)
}

class EX_MEM extends Module {
  val io = IO(new Bundle {
    val in = Input(new EX_MEM_Bundle)
    val in_valid = Input(Bool())
    val out = Output(new EX_MEM_Bundle)
    val out_valid = Output(Bool())
    val stall = Input(Bool())
    val flush = Input(Bool())
  })
  val valid = RegInit(false.B)
  val r = Reg(new EX_MEM_Bundle)
  when (io.flush) {
    valid := false.B
  } .elsewhen (!io.stall) {
    valid := io.in_valid
    r := io.in
  }
  io.out := r
  io.out_valid := valid
}
