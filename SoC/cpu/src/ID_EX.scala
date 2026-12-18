package cpu
import chisel3._
import chisel3.util._

// ---------- ID → EX 流水线寄存器 ----------
// 装 ID 的全部译码输出（对应 ID.io 里除 id_interface 以外的 Output）+ 预测 token。
// 约定：stall=1 保持；flush=1 把 valid 清 0（flush 优先于 stall）；
//       valid 单独一个 RegInit(false)，其余数据字段用普通 Reg（valid=0 时不关心）。
class ID_EX_Bundle extends Bundle {
  val alu_op = ALU_OP()
  val op1 = UInt(32.W)
  val op2 = UInt(32.W)
  val rd = UInt(5.W)
  val rd_wen = Bool()
  val imm = UInt(32.W)
  val store_data = UInt(32.W)
  val b_type = Bool()
  val is_branch = Bool()
  val is_jal = Bool()
  val is_jalr = Bool()
  val is_ecall = Bool()
  val is_ebreak = Bool()
  val is_mret = Bool()
  val is_csr = Bool()
  val csr_addr = UInt(12.W)
  val csr_op = CSR_OP()
  val csr_wdata = UInt(32.W)
  val load = Bool()
  val load_type = LS_OP()
  val store = Bool()
  val store_type = LS_OP()
  val ls_ext = Bool()
  val pc = UInt(32.W)
  val pred_taken = Bool()
  val pred_next_pc = UInt(32.W)
  val is_b = Bool()
}

class ID_EX extends Module {
  val io = IO(new Bundle {
    val in = Input(new ID_EX_Bundle)
    val in_valid = Input(Bool())
    val out = Output(new ID_EX_Bundle)
    val out_valid = Output(Bool())
    val stall = Input(Bool())
    val flush = Input(Bool())
  })
  val valid = RegInit(false.B)
  val r = Reg(new ID_EX_Bundle)
  when (io.flush) {
    valid := false.B
  } .elsewhen (!io.stall) {
    valid := io.in_valid
    r := io.in
  }
  io.out := r
  io.out_valid := valid
}
