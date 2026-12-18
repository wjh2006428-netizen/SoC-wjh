package cpu
import chisel3._
import chisel3.util._

// EX 阶段的 ALU：
//   result   = 运算结果（比较类给出 32 位的 0/1）；
//   is_jump / jump_addr = 实际是否跳转 / 实际下一条 PC，供 Branch 与预测 token 比对；
//   rd_data  = 写回值：JAL/JALR 写 pc+4，分支不写回，其余为 result。
class ALU extends Module{
    val io = IO(new Bundle{
        val op1 = Input(UInt(32.W))
        val op2 = Input(UInt(32.W))
        val alu_op = Input(ALU_OP())
        val rd_data = Output(UInt(32.W))
        val b_type = Input(Bool())       // 1 = 比较结果取反（bne/bge/bgeu）
        val is_branch = Input(Bool())
        val is_jal = Input(Bool())
        val is_jalr = Input(Bool())
        val flush = Input(Bool())
        val is_jump = Output(Bool())
        val pc_i = Input(UInt(32.W))
        val jump_addr = Output(UInt(32.W))
        val imm = Input(UInt(32.W))
    })

    // flush 时 result 清 0（被冲刷的指令不应产生写回值）
    val result = WireDefault(0.U(32.W))
    result := Mux(io.flush, 0.U(32.W), MuxLookup(io.alu_op, 0.U(32.W))(Seq(
        ALU_OP.ADD -> (io.op1 + io.op2),
        ALU_OP.SUB -> (io.op1 - io.op2),
        ALU_OP.AND -> (io.op1 & io.op2),
        ALU_OP.OR  -> (io.op1 | io.op2),
        ALU_OP.XOR -> (io.op1 ^ io.op2),
        // RV32 移位量只取 rs2 的低 5 位；左移结果截回 32 位（避免位宽随移位量增长）
        ALU_OP.LSL -> (io.op1 << io.op2(4,0))(31,0),
        ALU_OP.LSR -> (io.op1 >> io.op2(4,0)),
        ALU_OP.ASR -> (io.op1.asSInt >> io.op2(4,0)).asUInt,
        // 比较结果零扩展成 32 位的 0/1（SLT/SLTI/SLTU/SLTIU 写回 rd 用）
        ALU_OP.EQ  -> (io.op1 === io.op2).asUInt,
        ALU_OP.SLT -> (io.op1.asSInt < io.op2.asSInt).asUInt,
        ALU_OP.SLTU -> (io.op1.asUInt < io.op2.asUInt).asUInt,
        ALU_OP.PASS -> io.op1
    )))

    // 分支取反：b_type 来自 ID 的 funct3[0]（1=取反），taken = 比较结果 XOR b_type
    val is_jump = WireInit(false.B)
    is_jump := Mux(io.is_branch, io.b_type ^ result(0), io.is_jal | io.is_jalr)
    io.is_jump := is_jump

    // jump_addr 统一为“实际下一条 PC”：
    //   分支 taken→pc+imm，not-taken→pc+4；JAL→pc+imm；JALR→(rs1+imm)&~1；其它→pc+4
    val jump_addr = WireInit(0.U(32.W))
    jump_addr := Mux(io.is_branch,
                   Mux(is_jump, io.pc_i + io.imm, io.pc_i + 4.U),
                 Mux(io.is_jal, io.pc_i + io.imm,
                   Mux(io.is_jalr, result & "hFFFFFFFE".U, io.pc_i + 4.U)))
    io.jump_addr := jump_addr

    // rd_data：JAL/JALR 写 pc+4；分支不写回（rd_wen=0）给 0；其余给 result
    val rd_data = WireInit(0.U(32.W))
    rd_data := Mux(io.flush, 0.U(32.W),
              Mux(io.is_jal | io.is_jalr, io.pc_i + 4.U,
              Mux(io.is_branch, 0.U(32.W), result)))
    io.rd_data := rd_data
}
