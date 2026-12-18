package cpu
import chisel3._
import chisel3.util._

// 架构寄存器堆：32×32，x0 恒 0；两个组合读口 + 一个写口。
// 写口的 addr / data 是两路 Decoupled：ready 互看对方的 valid 做 join，
// 只有两路都握手（同一拍）才真正写入。
// 同拍写同一个寄存器时，读口直接旁路写数据（reg 内部的小转发）。
class Reg extends Module {
  val io = IO(new Bundle {
    val id_interface = Flipped(new ID_interface)              // 接 forward.reg_interface
    val write_reg    = Flipped(new write_interface(32, 5))    // 接 MEM 的 write_reg
  })

  val regs = RegInit(VecInit(Seq.fill(32)(0.U(32.W))))

  // ---- 写口：addr / data 两路 join（ready 互看对方 valid）----
  io.write_reg.addr.ready := io.write_reg.data.valid
  io.write_reg.data.ready := io.write_reg.addr.valid

  val we = io.write_reg.addr.fire && io.write_reg.data.fire
  val wa = io.write_reg.addr.bits
  val wd = io.write_reg.data.bits
  // x0 不写
  when (we && wa =/= 0.U) { regs(wa) := wd }

  // ---- 读口：组合读；x0 恒 0；同拍写同寄存器 → 旁路写数据 ----
  io.id_interface.read_1.addr.ready := true.B
  io.id_interface.read_2.addr.ready := true.B
  io.id_interface.read_1.data.valid := io.id_interface.read_1.addr.valid
  io.id_interface.read_2.data.valid := io.id_interface.read_2.addr.valid
  io.id_interface.read_1.data.bits := Mux(io.id_interface.read_1.addr.bits === 0.U, 0.U,
                                      Mux(we && (wa === io.id_interface.read_1.addr.bits), wd,
                                          regs(io.id_interface.read_1.addr.bits)))
  io.id_interface.read_2.data.bits := Mux(io.id_interface.read_2.addr.bits === 0.U, 0.U,
                                      Mux(we && (wa === io.id_interface.read_2.addr.bits), wd,
                                          regs(io.id_interface.read_2.addr.bits)))
}
