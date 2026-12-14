error id: file://<WORKSPACE>/SoC/cpu/src/bht.scala:
file://<WORKSPACE>/SoC/cpu/src/bht.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 270
uri: file://<WORKSPACE>/SoC/cpu/src/bht.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class BHT extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W)),
        val pc_ex = Input(UInt(32.W)),
        val enable = Input(Bool()),
        val jump_ex = Input(Bool()),
        val @@jump_ex = Input(Bool()),
        val miss = Output(Bool())
    })
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 