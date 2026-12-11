package cpu
import chisel3._
import chisel3.util._

class PC (val resetvalue: Int) extends Module {
  val io = IO(new Bundle {
    val jump = Input(Bool())
    val next_pc = Input(UInt(32.W))
    val stall = Input(Bool())
    val pc = Output(UInt(32.W))
  })
    val pcreg = RegInit(resetvalue.U(32.W))
    when(io.jump) {
        pcreg := io.next_pc
    }.elsewhen(io.stall) {
        pcreg := pcreg
    }.otherwise {
        pcreg := pcreg + 4.U
    }
    io.pc := pcreg
}