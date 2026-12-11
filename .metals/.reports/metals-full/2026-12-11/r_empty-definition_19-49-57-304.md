error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:otherwise.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3.
	 -chisel3#
	 -chisel3().
	 -chisel3/util.
	 -chisel3/util#
	 -chisel3/util().
	 -scala/Predef.
	 -scala/Predef#
	 -scala/Predef().
offset: 707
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
  pc.io.stall := io.stall_out
  pc.io.jump := io.jump
  pc.io.next_pc := io.next_pc
  io.if_interface.read.addr.bits := pc.io.pc
  when(io.if_interface.read.addr.valid){
    when(jump){
        
    }.elsewhen(io.if_interface.read.addr.fire){
        io.if_interface.read.addr.valid := false.B
    }.oth@@erwise{
        io.if_interface.read.addr.valid := true.B
    }
  }.otherwise{
    when(io.if_interface.read.data.fire){
        inst := io.if_interface.read.data.bits
        io.if_interface.read.addr.valid := true.B
    }.otherwise{
        io.if_interface.read.addr.valid := false.B
    }
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 