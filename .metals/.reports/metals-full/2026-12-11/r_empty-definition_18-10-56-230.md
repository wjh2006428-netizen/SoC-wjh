error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 141
uri: file://<WORKSPACE>/SoC/cpu/src/IF.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

class IF extends Module {
  val io = IO(
    new IF_interface
    new Bundle {
      val @@if_interface = new IF_interface
    }
  )

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 