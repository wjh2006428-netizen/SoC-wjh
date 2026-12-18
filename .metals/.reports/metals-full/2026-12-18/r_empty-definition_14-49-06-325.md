error id: file://<WORKSPACE>/SoC/cpu/src/ALU.scala:WireInit.
file://<WORKSPACE>/SoC/cpu/src/ALU.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/WireInit.
	 -chisel3/WireInit#
	 -chisel3/WireInit().
	 -chisel3/util/WireInit.
	 -chisel3/util/WireInit#
	 -chisel3/util/WireInit().
	 -WireInit.
	 -WireInit#
	 -WireInit().
	 -scala/Predef.WireInit.
	 -scala/Predef.WireInit#
	 -scala/Predef.WireInit().
offset: 1324
uri: file://<WORKSPACE>/SoC/cpu/src/ALU.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class ALU extends Module{
    val io = IO(new Bundle{
        val op1 = Input(UInt(32.W))
        val op2 = Input(UInt(32.W))
        val alu_op = Input(ALU_OP())
        val rd_data = Output(UInt(32.W))//仅非比较
        val b_type = Input(Bool())
        val is_branch = Input(Bool())
        val is_jal = Input(Bool())
        val is_jalr = Input(Bool())
        val flush = Output(Bool())
        val is_jump = Output(Bool())
        val pc_i = Input(UInt(32.W))
        val jump_addr = Output(UInt(32.W))
    })
    val result = WireDefault(0.U(32.W))
    result := MuxLookup(alu_op,0.U(32.W))(Seq(
        ALU_OP.ADD -> io.op1+io.op2,
        ALU_OP.SUB -> io.op1-io.op2,
        ALU_OP.AND -> io.op1 & io.op2,
        ALU_OP.OR -> io.op1 | io.op2,
        ALU_OP.XOR -> io.op1 ^ io.op2,
        ALU_OP.LSL -> io.op1 << io.op2,
        ALU_OP.LSR -> io.op1 >> io.op2,
        ALU_OP.ASR -> (io.op1.asSInt >> io.op2).asUInt,
        ALU_OP.EQ -> io.op1 === io.op2,
        ALU_OP.SLT -> (io.op1.asSInt < io.op2.asSInt).asUInt,
        ALU_OP.SLTU -> (io.op1.asUInt < io.op2.asUInt).asUInt,
        ALU_OP.PASS -> io.op1
    ))
    val is_jump = WireInit(false.B)
    is_jump := Mux(is_branch,b_type ^ result(0), Mux(is_jal | is_jalr, true.B, false.B))
    val jump_addr = @@WireInit(0.U(32.W))
    jump_addr := Mux(is_jal, io.pc_i + 4.U, Mux(is_jalr, io.op1 + io.op2, 0.U))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 