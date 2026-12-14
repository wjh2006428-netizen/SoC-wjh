error id: file://<WORKSPACE>/SoC/cpu/src/ras.scala:target_ex.
file://<WORKSPACE>/SoC/cpu/src/ras.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1636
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
        val target_id = Input(UInt(32.W)),
        val taget_if = Output(UInt(32.W)),
        val wrong = Input(Bool()),
        val wrong_type1 = Input(RAS_TYPE()),
        val wrong_type2 = Input(RAS_TYPE()),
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
    def updateRas(ras_type: RAS_TYPE(), target: UInt): Unit = {
        switch(ras_type) {
            is(RAS_TYPE.PUSH)     { push(target) }
            is(RAS_TYPE.POP)      { pop() }
            is(RAS_TYPE.POP_PUSH) { pop_push(target) }
            is(RAS_TYPE.PUSH_POP) { push_pop(target) }
            is(RAS_TYPE.NONE)     { }
        }
    }
    when(io.wrong){
        updateRas(io.wrong_type1, io.target_ex)
        updateRas(io.wrong_type2, io.target_@@ex)
    }
    io.taget_if := ras_data(ptr-1.U)
    io.empty := (ptr === 0.U)
    io.full := (ptr === depth.U)
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 