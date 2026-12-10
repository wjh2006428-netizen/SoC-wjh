package maincode
import chisel3._
import chisel3.util._
import dependencies._
class Adder extends Module {
  val io = IO(new Bundle {
    val a = Input(UInt(8.W))
    val b = Input(UInt(8.W))
    val sum = Output(UInt(8.W))
  })
  val depend = Module(new Depend())
  depend.io.a := io.a
  depend.io.b := io.b
  io.sum := depend.io.sum
  
}