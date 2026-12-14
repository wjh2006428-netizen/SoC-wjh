error id: file://<WORKSPACE>/SoC/cpu/src/ras.scala:UInt#
file://<WORKSPACE>/SoC/cpu/src/ras.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 541
uri: file://<WORKSPACE>/SoC/cpu/src/ras.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class RAS (val depth: Int) extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W)),
        val pc_ex = Input(UInt(32.W)),
        val ras_type = Input(RAS_TYPE()),
        val target_ex = Input(UInt(32.W)),
        val taget_if = Output(UInt(32.W)),
        val empty = Output(Bool())
        val full = Output(Bool())
    })
    val ras_data = RegInit(VecInit(Seq.fill(depth)(0.U(32.W))))
    val ptr = RegInit(0.U(log2Ceil(depth).W))
    def push(target: UInt@@): Unit = {
        when(ptr < depth.U){
            ras_data(ptr) := target
            ptr := ptr + 1.U
        }
    }
    def pop(): Unit = {
        when(ptr > 0.U){
            ptr := ptr - 1.U
        }
    }
    def pop_push(): Unit = {
        when(ptr > 0.U){
            ras_data(ptr-1.U) := target
        }
    }
    def push_pop(): Unit = {
        when(ptr < depth.U){
            ras_data(ptr) := target
            ptr := ptr + 1.U
        }
    }
    val history = RegInit(VecInit(Seq.fill(4)(0.U(32.W))))


}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 