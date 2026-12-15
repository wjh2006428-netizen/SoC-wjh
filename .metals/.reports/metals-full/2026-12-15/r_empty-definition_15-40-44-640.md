error id: file://<WORKSPACE>/SoC/cpu/src/branch.scala:
file://<WORKSPACE>/SoC/cpu/src/branch.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 415
uri: file://<WORKSPACE>/SoC/cpu/src/branch.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class Branch extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W)),
        val pc_ex = Input(UInt(32.W)),
        val enable = Input(Bool()),
        val ras_type = Input(RAS_TYPE()),
        val btb_bht_en = Input(Bool()),
        val pre_jump = Output(Bool()),
        val pre_jump_addr = Output(UInt(32.W)),
        val jump_ex = @@Output(Bool()),
    })
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 