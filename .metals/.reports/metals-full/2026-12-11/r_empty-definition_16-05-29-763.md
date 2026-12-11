error id: file://<WORKSPACE>/SoC/cpu/src/PC.scala:
file://<WORKSPACE>/SoC/cpu/src/PC.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Bundle#
	 -chisel3/util/Bundle#
	 -Bundle#
	 -scala/Predef.Bundle#
offset: 103
uri: file://<WORKSPACE>/SoC/cpu/src/PC.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

class Reg extends Module {
  val io = IO(new Bundle@@ {
    val wr_data = Flipped(Decoupled(UInt(32.W)))
    val rd_data = Decoupled(UInt(32.W))
    val wr_addr = Flipped(Decoupled(UInt(5.W)))
    val rd_addr = Decoupled(UInt(5.W))
    val stall = Input(Bool())
  })
    val reg = RegInit(VecInit(Seq.fill(32)(0.U(32.W))))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 