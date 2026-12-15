error id: file://<WORKSPACE>/SoC/cpu/src/branch.scala:jump_if.
file://<WORKSPACE>/SoC/cpu/src/branch.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1056
uri: file://<WORKSPACE>/SoC/cpu/src/branch.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
object B_type extends ChiselEnum{
    NONE, B, RAS
}
class Branch extends Module {
    val io = IO(new Bundle {
        val pc_if = Input(UInt(32.W)),
        val pc_ex = Input(UInt(32.W)),
        val ras_type = Input(RAS_TYPE()),
        val is_jal = Input(Bool()),
        val is_jalr = Input(Bool()),
        val btb_bht_en = Input(Bool()),
        val jump = Output(Bool()),
        val jump_addr = Output(UInt(32.W)),
        val jump_ex = Input(Bool()),
        val jump_ex_addr = Input(UInt(32.W)),
        val wrong_predict = Output(Bool())
    })
    val btb = Module(new BTB())
    val bht = Module(new BHT())
    val ras = Module(new RAS())
    val enable = Wire(Bool())
    enable := io.btb_bht_en || (((io.ras_type === RAS_TYPE.POP)||(io.ras_type === RAS_TYPE.POP_PUSH))&&(ras.io.empty === true.B))||((io.ras_type === RAS_TYPE.PUSH)&&(ras.io.full === true.B))
    btb.io.enable := enable
    bht.io.enable := enable
    io.jump := Mux(enable&&!btb.io.miss,bht.io.jump_if,false.B)
    io.jump@@_if := Mux(!enable&&(is_jalr||is_jal),true.B,Mux(enable,bht_data(bht_idx_if)>1.U,false.B))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 