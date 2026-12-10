error id: file://<WORKSPACE>/SoC/soc/src/main/scala/Adder.scala:dependencies.
file://<WORKSPACE>/SoC/soc/src/main/scala/Adder.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/dependencies.
	 -chisel3/util/dependencies.
	 -dependencies.
	 -scala/Predef.dependencies.
offset: 63
uri: file://<WORKSPACE>/SoC/soc/src/main/scala/Adder.scala
text:
```scala
package maincode
import chisel3._
import chisel3.util._
import @@dependencies.Depend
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
```


#### Short summary: 

empty definition using pc, found symbol in pc: 