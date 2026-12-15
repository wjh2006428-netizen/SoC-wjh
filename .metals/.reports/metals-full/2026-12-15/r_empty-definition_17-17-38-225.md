error id: file://<WORKSPACE>/SoC/cpu/src/branch.scala:ras_type.
file://<WORKSPACE>/SoC/cpu/src/branch.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2286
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
    val wrong = WireInit(0.B)
    val jump = WireInit(0.B)
    val jump_addr = WireInit(0.U(32.W))
    val jump_if = WireInit(0.B)
    val jump_addr_if = WireInit(0.U(32.W))
    val history_jump = RegInit(0.B)
    val history_jump_addr = RegInit(0.U(32.W))
    val history_jump_type = RegInit(B_type.NONE)
    val history_jump1 = RegNext(history_jump)
    val history_jump_addr1 = RegNext(history_jump_addr)
    val history_jump_type1 = RegNext(history_jump_type)
    val history_jump2 = RegNext(history_jump1)
    val history_jump_type2 = RegNext(history_jump_type1)
    val history_jump_addr2 = RegNext(history_jump_addr1)
    jump := Mux(!enable&&(is_jalr||is_jal),true.B,Mux(enable&&!btb.io.miss,bht.io.jump_if,false.B))
    jump_addr := Mux(!enable&&(is_jalr||is_jal),ras.io.taget_if,Mux(enable&&!btb.io.miss,btb.io.target_if,pc_if+4.U))
    wrong := (history_jump2!=io.jump_ex)||(history_jump_addr2!=io.jump_ex_addr)
    jump_if := Mux(wrong,true.B,jump)
    jump_addr_if := Mux(wrong,io.jump_ex_addr,jump_addr)
    history_jump := jump_if
    history_jump_addr := jump_addr_if
    history_jump_type := Mux(wrong,B_type.NONE,Mux(enable,B_type.B,B_type.RAS))
    when(!wrong){
        when(enable){
            btb.io.pc_if := io.pc_if
            btb.io.pc_ex := io.pc_ex
            btb.io.ras_type@@ := io.ras_type
            btb.io.btb_bht_en := io.btb_bht_en
            btb.io.jump_ex := io.jump_ex
            btb.io.jump_ex_addr := io.jump_ex_addr
        }
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 