error id: file://<WORKSPACE>/SoC/cpu/src/Reg.scala:
file://<WORKSPACE>/SoC/cpu/src/Reg.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Decoupled.
	 -chisel3/Decoupled#
	 -chisel3/Decoupled().
	 -chisel3/util/Decoupled.
	 -chisel3/util/Decoupled#
	 -chisel3/util/Decoupled().
	 -Decoupled.
	 -Decoupled#
	 -Decoupled().
	 -scala/Predef.Decoupled.
	 -scala/Predef.Decoupled#
	 -scala/Predef.Decoupled().
offset: 176
uri: file://<WORKSPACE>/SoC/cpu/src/Reg.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

class Reg extends Module {
  val io = IO(new Bundle {
    val in = Flipped(Decoupled(UInt(32.W)))
    val out = Decoupled(De@@coupled(UInt(32.W)))
  })

  io.sum := io.a + io.b
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 