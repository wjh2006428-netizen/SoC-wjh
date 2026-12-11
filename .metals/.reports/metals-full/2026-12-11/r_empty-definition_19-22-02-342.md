error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:valid.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/io/if_interface/read/addr/valid.
	 -chisel3/io/if_interface/read/addr/valid#
	 -chisel3/io/if_interface/read/addr/valid().
	 -chisel3/util/io/if_interface/read/addr/valid.
	 -chisel3/util/io/if_interface/read/addr/valid#
	 -chisel3/util/io/if_interface/read/addr/valid().
	 -io/if_interface/read/addr/valid.
	 -io/if_interface/read/addr/valid#
	 -io/if_interface/read/addr/valid().
	 -scala/Predef.io.if_interface.read.addr.valid.
	 -scala/Predef.io.if_interface.read.addr.valid#
	 -scala/Predef.io.if_interface.read.addr.valid().
offset: 794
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
  valid := !io.stall_out|!io.jump
  io.stall_out := io.stall_in||!io.if_interface.read.data.fire
  when(io.if_interface.read.data.fire) {
    inst := io.if_interface.read.data.bits
  }
  io.if_interface.read.addr.val@@id := valid
  pc.io.stall := io.stall_out
  io.inst_out := inst
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 