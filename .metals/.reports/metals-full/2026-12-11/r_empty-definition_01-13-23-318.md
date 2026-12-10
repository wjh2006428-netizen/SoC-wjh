error id: file://<WORKSPACE>/SoC/dependencies/src/Depend.scala:
file://<WORKSPACE>/SoC/dependencies/src/Depend.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/chisel3.
	 -chisel3/util/chisel3.
	 -chisel3.
	 -scala/Predef.chisel3.
offset: 32
uri: file://<WORKSPACE>/SoC/dependencies/src/Depend.scala
text:
```scala
package dependencies
import chis@@el3._
import chisel3.util._

class Depend extends Module {
  val io = IO(new Bundle {
    val a = Input(UInt(8.W))
    val b = Input(UInt(8.W))
    val sum = Output(UInt(8.W))
  })

  io.sum := io.a + io.b
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 