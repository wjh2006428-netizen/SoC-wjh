error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:inst_out.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/io/inst_out.
	 -chisel3/io/inst_out#
	 -chisel3/io/inst_out().
	 -chisel3/util/io/inst_out.
	 -chisel3/util/io/inst_out#
	 -chisel3/util/io/inst_out().
	 -io/inst_out.
	 -io/inst_out#
	 -io/inst_out().
	 -scala/Predef.io.inst_out.
	 -scala/Predef.io.inst_out#
	 -scala/Predef.io.inst_out().
offset: 826
uri: file://<WORKSPACE>/SoC/cpu/src/IF.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

class IF extends Module {
  val io = IO(
    new Bundle {
      val if_interface = new IF_interface
      val stall_in = Input(Bool())
      val stall_out = Output(Bool())
      val next_pc = Input(UInt(32.W))
      val jump = Input(Bool())
      val inst_out = Output(UInt(32.W))
    }
  )
  val pc = Module(new PC(0))
  val inst = RegInit(0.U(32.W))
  val valid = RegInit(false.B)
  pc.io.jump := io.jump
  pc.io.next_pc := io.next_pc
  io.if_interface.read.addr.bits := pc.io.pc
  io.if_interface.read.data.ready := true.B
  io.if_interface.read.addr.valid := !io.stall_out|!io.jump
  io.stall_out := io.stall_in||!io.if_interface.read.data.fire
  when(io.if_interface.read.data.fire) {
    inst := io.if_interface.read.data.bits
  }
  pc.io.stall := io.stall_out
  io.in@@st_out := inst
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 