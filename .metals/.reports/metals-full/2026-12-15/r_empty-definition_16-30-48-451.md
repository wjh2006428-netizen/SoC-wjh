error id: file://<WORKSPACE>/SoC/cpu/src/bht.scala:when.
file://<WORKSPACE>/SoC/cpu/src/bht.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 504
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
        val jump_if = Output(Bool())
    })
    val bht_idx_if := io.pc_if(9,2)
    val bht_idx_ex := io.pc_ex(9,2)
    val bht_data = RegInit(VecInit(Seq.fill(256)(0.U(2.W))))
    io.jump_if := Mux(enable,bht_data(bht_idx_if)>1.U,false.B)
    wh@@en(jump_ex){
        bht_data(bht_idx_ex) := Mux(bht_data(bht_idx_ex)===3.U,3.U,bht_data(bht_idx_ex)+1.U)
    }.otherwise{
        bht_data(bht_idx_ex) := bht_data(bht_idx_ex)
    }

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 