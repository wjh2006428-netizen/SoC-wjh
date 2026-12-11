error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:ready.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/io/if_interface/read/addr/ready.
	 -chisel3/io/if_interface/read/addr/ready#
	 -chisel3/io/if_interface/read/addr/ready().
	 -chisel3/util/io/if_interface/read/addr/ready.
	 -chisel3/util/io/if_interface/read/addr/ready#
	 -chisel3/util/io/if_interface/read/addr/ready().
	 -io/if_interface/read/addr/ready.
	 -io/if_interface/read/addr/ready#
	 -io/if_interface/read/addr/ready().
	 -scala/Predef.io.if_interface.read.addr.ready.
	 -scala/Predef.io.if_interface.read.addr.ready#
	 -scala/Predef.io.if_interface.read.addr.ready().
offset: 561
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
    }
  )
  val pc = Module(new PC(0))
  pc.io.jump := io.jump
  pc.io.next_pc := io.next_pc
  io.if_interface.read.addr.bits := pc.io.pc
  io.if_interface.read.data.ready := !io.stall_out
  io.if_interface.read.addr.valid := !io.stall_out
  io.if_interface.read.addr.@@ready := true.B
  io.stall_out := io.stall_in||io.if_interface.read.data.valid

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 