error id: file://<WORKSPACE>/SoC/cpu/src/ras.scala:RasType.
file://<WORKSPACE>/SoC/cpu/src/ras.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1120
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
        val wrong = Input(Bool()),
        val wrong_type = Input(RAS_TYPE()),
        val empty = Output(Bool()),
        val full = Output(Bool())
    })
    val ras_data = RegInit(VecInit(Seq.fill(depth)(0.U(32.W))))
    val ptr = RegInit(0.U(log2Ceil(depth).W))
    def push(target: UInt): Unit = {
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
    def pop_push(target: UInt): Unit = {
        when(ptr > 0.U){
            ras_data(ptr-1.U) := target
        }
    }
    def push_pop(target: UInt): Unit = {
        when(ptr < depth.U){
            ras_data(ptr-1.U) := target
        }
    }
    def updateRas(ras_type: RasType@@.Type, target: UInt): Unit = {
  switch(ras_type) {
    is(RasType.PUSH)     { push(target) }
    is(RasType.POP)      { pop() }
    is(RasType.POP_PUSH) { pop_push(target) }
    is(RasType.PUSH_POP) { push_pop(target) }
    is(RasType.NONE)     { /* 空操作 */ }
  }
}

    


}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 