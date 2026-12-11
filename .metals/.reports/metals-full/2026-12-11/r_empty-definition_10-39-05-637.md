error id: file://<WORKSPACE>/SoC/soc/src/main/scala/SoC.scala:
file://<WORKSPACE>/SoC/soc/src/main/scala/SoC.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Depend#
	 -chisel3/util/Depend#
	 -cpu/Depend#
	 -Depend#
	 -scala/Predef.Depend#
offset: 250
uri: file://<WORKSPACE>/SoC/soc/src/main/scala/SoC.scala
text:
```scala
package maincode
import chisel3._
import chisel3.util._
import cpu._
class SoC extends Module {
  val io = IO(new Bundle {
    val a = Input(UInt(8.W))
    val b = Input(UInt(8.W))
    val sum = Output(UInt(8.W))
  })
  val depend = Module(new Depend@@())
  depend.io.a := io.a
  depend.io.b := io.b
  io.sum := depend.io.sum
  
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 