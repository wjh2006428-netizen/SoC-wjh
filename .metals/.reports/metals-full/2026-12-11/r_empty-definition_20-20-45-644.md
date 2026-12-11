error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:inst_valid.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/io/inst_valid.
	 -chisel3/io/inst_valid#
	 -chisel3/io/inst_valid().
	 -chisel3/util/io/inst_valid.
	 -chisel3/util/io/inst_valid#
	 -chisel3/util/io/inst_valid().
	 -io/inst_valid.
	 -io/inst_valid#
	 -io/inst_valid().
	 -scala/Predef.io.inst_valid.
	 -scala/Predef.io.inst_valid#
	 -scala/Predef.io.inst_valid().
offset: 1227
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
      val inst_valid = Output(Bool())
    }
  )
  val pc = Module(new PC(0))
  val inst = RegInit(0.U(32.W))
  val inst_valid = RegInit(false.B)
  val valid = RegInit(false.B)
  pc.io.stall := io.stall_out
  pc.io.jump := io.jump
  pc.io.next_pc := io.next_pc
  io.if_interface.read.addr.bits := pc.io.pc
  io.stall_out := io.stall_in||(!(!jump&&io.if_interface.read.addr.fire&&io.if_interface.read.data.fire))
  when(valid){
    when(jump){
        valid := true.B
    }.elsewhen(io.if_interface.read.addr.fire&&!io.if_interface.read.data.fire){
        valid := false.B
    }.otherwise{
        valid := true.B
    }
  }.otherwise{
    when(jump){
        valid := true.B
    }.elsewhen(io.if_interface.read.data.fire){
        valid := true.B
    }.otherwise{
        valid := false.B
    }
  }
  io.if_interface.read.addr.
  when(io.if_interface.read.data.fire){
    when(jump){
        io.@@inst_valid := false.B
    }.otherwise{
        io.inst_valid := true.B
    }
  }//数据握手时读取指令
  when(io.if_interface.read.data.fire){
    inst := io.if_interface.read.data.bits
  }
  io.inst_out := inst

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 