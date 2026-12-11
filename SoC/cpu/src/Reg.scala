package cpu
import chisel3._
import chisel3.util._

class Reg extends Module {
  val io = IO(new Bundle {
    val in_data = Flipped(Decoupled(UInt(32.W)))
    val out_data = Decoupled(UInt(32.W))
    val in_addr = Flipped(Decoupled(UInt(5.W)))
    val out_addr = Decoupled(UInt(5.W))
  })
    val reg = RegInit(VecInit(Seq.fill(32)(0.U(32.W))))
    when(io.in_addr.fire&&io.in_data.fire) {
        reg(io.in_addr.bits) := io.in_data.bits
    }
    when(io.out_addr.fire&&io.out_data.fire) {
        io.out_data.bits := reg(io.out_addr.bits)
    }
    io.in_data.ready := io.in_addr.fire
    io.out_data.valid := io.out_addr.fire
}