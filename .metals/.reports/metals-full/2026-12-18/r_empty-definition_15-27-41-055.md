error id: file://<WORKSPACE>/SoC/cpu/src/MEM.scala:
file://<WORKSPACE>/SoC/cpu/src/MEM.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/MeM#
	 -chisel3/util/MeM#
	 -MeM#
	 -scala/Predef.MeM#
offset: 133
uri: file://<WORKSPACE>/SoC/cpu/src/MEM.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class MEM extends Module {
  val io = IO(new Bundle {
    val mem_interface = new @@MeM
  })
}


```


#### Short summary: 

empty definition using pc, found symbol in pc: 