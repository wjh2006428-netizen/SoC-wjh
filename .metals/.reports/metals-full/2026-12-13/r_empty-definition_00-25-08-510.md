error id: file://<WORKSPACE>/SoC/cpu/src/ID.scala:
file://<WORKSPACE>/SoC/cpu/src/ID.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1641
uri: file://<WORKSPACE>/SoC/cpu/src/ID.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
object INSTR_TYPE extends ChiselEnum{
    val U_TYPE = Value(0.U)
    val J_TYPE = Value(1.U)
    val I_TYPE = Value(2.U)
    val B_TYPE = Value(3.U)
    val S_TYPE = Value(4.U)
    val R_TYPE = Value(5.U)
}
class ID extends Module{
    io = IO(new Bundle{
        val id_interface = new ID_interface
        val stall_i = Input(Bool())
        val inst_i = Input(UInt(32.W))
        val inst_valid = Input(Bool())
        val flush = Input(Bool())
        val alu_op = 
        val op1 = Output(UInt(32.W))
        val op2 = Output(UInt(32.W))
        val addr = Output(UInt(32.W))
    })
    read_instr = WireInit(0.B)
    read_instr := io.inst_valid && !io.stall_i
    instr_type = Wire(INSTR_TYPE())
    instr_type := MuxLookup(io.inst_i(6,0), INSTR_TYPE.U_TYPE)(Seq(
        "b0110111".U -> INSTR_TYPE.U_TYPE,
        "b0010111".U -> INSTR_TYPE.U_TYPE,
        "b1101111".U -> INSTR_TYPE.J_TYPE,
        "b1100111".U -> INSTR_TYPE.I_TYPE,
        "b1100011".U -> INSTR_TYPE.B_TYPE,
        "b0000011".U -> INSTR_TYPE.I_TYPE,
        "b0100011".U -> INSTR_TYPE.S_TYPE,
        "b0010011".U -> INSTR_TYPE.I_TYPE,
        "b0110011".U -> INSTR_TYPE.R_TYPE,
        "b0001111".U -> INSTR_TYPE.I_TYPE,
        "b1110011".U -> INSTR_TYPE.I_TYPE,
    ))
    rd = WireInit(0.U(5.W))
    rd := io.inst_i(11,7)
    rs1 = WireInit(0.U(5.W))
    rs1 := io.inst_i(19,15)
    rs2 = WireInit(0.U(5.W))
    rs2 := io.inst_i(24,20)
    imm = WireInit(0.U(32.W))
    imm := MuxLookup(instr_type, 0.U)(Seq(
        INSTR_TYPE.U_TYPE -> io.inst_i(31,12),
        INSTR_TYPE.J_TYPE -> sign_ext(Cat(Seq(io.i@@nst_i(19,12),io.inst_i(20),io.inst_i[30:21],"b1".U)),32)
    ))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 