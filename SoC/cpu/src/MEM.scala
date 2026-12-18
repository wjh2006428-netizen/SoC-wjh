package cpu
import chisel3._
import chisel3.util._

// MEM/WB 合并级：完成数据存储器读写、load 扩展，把结果写回 rd。
// 三个通道（读存储器、写存储器、写 rd）各用 "addr/data 是否已握手" 的 Reg 记住进度；
// mem_done 之前 io.stall=1，让上游停住。
class MEM extends Module {
  val io = IO(new Bundle {
    val mem_interface = new MEM_interface
    val store = Input(Bool())
    val load = Input(Bool())
    val store_data = Input(UInt(32.W))
    val rd_wen = Input(Bool())
    val rd_addr = Input(UInt(5.W))
    val rd_data = Input(UInt(32.W))     // ALU 的结果（load/store 时是地址）
    val ls_ext = Input(Bool())          // 1 = load 零扩展
    val load_type = Input(LS_OP())
    val store_type = Input(LS_OP())
    val stall = Output(Bool())
    val load_type_o = Output(LS_OP())
    val store_type_o = Output(LS_OP())
    val ls_ext_o = Output(Bool())
    // 写回值 / 转发口：load 时为扩展后的 load 数据，否则为 ALU 结果
    val rd_data_o = Output(UInt(32.W))
  })

  val read  = io.mem_interface.read_out
  val write = io.mem_interface.write_out
  val regw  = io.mem_interface.write_reg

  // load/store 的地址就是 ALU 的结果
  val ls_addr = io.rd_data

  // 握手进度寄存器
  val rd_addr_sent  = RegInit(false.B)
  val rd_data_got   = RegInit(false.B)
  val rdata_buf     = RegInit(0.U(32.W))
  val wr_addr_sent  = RegInit(false.B)
  val wr_data_sent  = RegInit(false.B)
  val reg_addr_sent = RegInit(false.B)
  val reg_data_sent = RegInit(false.B)

  // ---- load：读数据存储器 ----
  read.addr.valid := io.load && !rd_addr_sent
  read.addr.bits  := ls_addr
  read.data.ready := io.load && rd_addr_sent
  when (read.addr.fire) { rd_addr_sent := true.B }
  when (read.data.fire) {
    rdata_buf   := read.data.bits
    rd_data_got := true.B
  }

  // ---- store：写数据存储器 ----
  write.addr.valid := io.store && !wr_addr_sent
  write.addr.bits  := ls_addr
  write.data.valid := io.store && !wr_data_sent
  write.data.bits  := io.store_data
  when (write.addr.fire) { wr_addr_sent := true.B }
  when (write.data.fire) { wr_data_sent := true.B }

  // ---- load 结果扩展（ls_ext=1 零扩展，否则符号扩展；WORD 保持原值）----
  val load_val = WireDefault(rdata_buf)
  when (io.load_type === LS_OP.BYTE) {
    load_val := Mux(io.ls_ext, zero_ext(rdata_buf(7,0), 32), sign_ext(rdata_buf(7,0), 32))
  } .elsewhen (io.load_type === LS_OP.HW) {
    load_val := Mux(io.ls_ext, zero_ext(rdata_buf(15,0), 32), sign_ext(rdata_buf(15,0), 32))
  }

  // ---- 写回 rd（load 要等数据回来才能写）----
  val wb_data = Mux(io.load, load_val, io.rd_data)
  val reg_start = io.rd_wen && (!io.load || rd_data_got)
  regw.addr.valid := reg_start && !reg_addr_sent
  regw.addr.bits  := io.rd_addr
  regw.data.valid := reg_start && !reg_data_sent
  regw.data.bits  := wb_data
  when (regw.addr.fire) { reg_addr_sent := true.B }
  when (regw.data.fire) { reg_data_sent := true.B }

  // ---- 完成 / stall：本拍 fire 也算“已完成” ----
  val wr_done  = (wr_addr_sent || write.addr.fire) && (wr_data_sent || write.data.fire)
  val reg_done = (reg_addr_sent || regw.addr.fire) && (reg_data_sent || regw.data.fire)
  val mem_done = (!io.load || rd_data_got) && (!io.store || wr_done) && (!io.rd_wen || reg_done)
  io.stall := !mem_done
  when (mem_done) {
    // 本指令完成，清进度；下一拍接新指令
    rd_addr_sent  := false.B
    rd_data_got   := false.B
    wr_addr_sent  := false.B
    wr_data_sent  := false.B
    reg_addr_sent := false.B
    reg_data_sent := false.B
  }

  io.load_type_o  := io.load_type
  io.store_type_o := io.store_type
  io.ls_ext_o     := io.ls_ext
  io.rd_data_o    := wb_data
}
