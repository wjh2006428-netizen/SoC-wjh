package cpu
import chisel3._
import chisel3.util._
// ===== 暂时注释：ID 是半成品（op1/op2/addr 未驱动，无法 elaborate），先做 IF 的 FENCE.I 验证 =====
package cpu
import chisel3._
import chisel3.util._
// 改：Value 不带参数（编码按声明顺序）；新增 NOP 作为未知指令的默认类型
object INSTR_TYPE extends ChiselEnum{
    val U_TYPE, J_TYPE, I_TYPE, B_TYPE, S_TYPE, R_TYPE, NOP = Value
}
object ALU_OP extends ChiselEnum{
    val ADD,SUB,AND,OR,LSL,LSR,ASR,XOR,EQ,SLT,SLTU,PASS = Value
}
object LS_OP extends ChiselEnum{
    val WORD,HW,BYTE = Value
}
object CSR_OP extends ChiselEnum{
    val CSRRW,CSRRS,CSRRC,CSRRWI,CSRRSI,CSRRCI = Value
}
class ID extends Module{
    // 改：补 val；改：新增 pc_i 预留
    val io = IO(new Bundle{
        val id_interface = new ID_interface
        val stall_i = Input(Bool())
        val inst_i = Input(UInt(32.W))
        val inst_valid = Input(Bool())
        val flush = Input(Bool())
        val pc_i = Input(UInt(32.W))
        val alu_op = Output(ALU_OP())
        val op1 = Output(UInt(32.W))
        val op2 = Output(UInt(32.W))
        val addr = Output(UInt(32.W))
    })
    // ===== 改：新增 opcode，替掉文件里所有 io.inst_i(6,0) 的重复切片 =====
    val opcode = WireInit(0.U(7.W))
    opcode := io.inst_i(6,0)

    // 改：op_help 提前到所有使用者之前，并补 val
    val op_help = WireInit(0.U(3.W))
    op_help := io.inst_i(14,12)

    // ===== 改：decode_en 去掉 stall_i（stall 由 IF/EX 的流水线寄存器保持）=====
    val decode_en = WireInit(false.B)
    decode_en := io.inst_valid && !io.flush

    // 改：补 val
    val read_instr = WireInit(0.B)
    read_instr := io.inst_valid && !io.stall_i

    // 改：补 val；改：默认值 U_TYPE -> NOP
    val instr_type = Wire(INSTR_TYPE())

    // 改：decode_en 无效时压成 NOP
    when(!decode_en){
        instr_type := INSTR_TYPE.NOP
    }.otherwise{
        instr_type := MuxLookup(opcode, INSTR_TYPE.NOP)(Seq(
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
        "b1110011".U -> INSTR_TYPE.I_TYPE
    ))
    }

    // 改：补 val
    val rd = WireInit(0.U(5.W))
    rd := io.inst_i(11,7)
    val rs1 = WireInit(0.U(5.W))
    rs1 := io.inst_i(19,15)
    val rs2 = WireInit(0.U(5.W))
    rs2 := io.inst_i(24,20)

    // 改：补 val；改：MuxLookup -> MuxCase（选择器是枚举）；改：Cat 写法、U 型位宽、I 型扩展方向
    val imm = WireInit(0.U(32.W))
    imm := MuxCase(0.U, Seq(
        (instr_type === INSTR_TYPE.U_TYPE) -> Cat(io.inst_i(31,12), 0.U(12.W)),
        (instr_type === INSTR_TYPE.J_TYPE) -> sign_ext(
            Cat(io.inst_i(31),io.inst_i(19,12),io.inst_i(20),io.inst_i(30,21),0.U(1.W)),32),
        (instr_type === INSTR_TYPE.I_TYPE) -> Mux(
            op_help === "b001".U || op_help === "b101".U,
            zero_ext(io.inst_i(24,20),32),
            sign_ext(io.inst_i(31,20),32)),
        (instr_type === INSTR_TYPE.B_TYPE) -> sign_ext(
            Cat(io.inst_i(31),io.inst_i(7),io.inst_i(30,25),io.inst_i(11,8),0.U(1.W)),32),
        (instr_type === INSTR_TYPE.S_TYPE) -> sign_ext(
            Cat(io.inst_i(31,25),io.inst_i(11,7)),32)
    ))

    // 改：补 val（原来写的是 use_imm := WireInit(...)）
    val use_imm = WireInit(0.B)
    use_imm := instr_type === INSTR_TYPE.I_TYPE || instr_type === INSTR_TYPE.S_TYPE || instr_type === INSTR_TYPE.B_TYPE || instr_type === INSTR_TYPE.J_TYPE || instr_type === INSTR_TYPE.U_TYPE

    // 改：补 val；改：MuxLookup -> MuxCase；改：三目 -> Mux
    val alu_op = WireInit(ALU_OP.PASS)//指令在alu中的操作
    when(instr_type === INSTR_TYPE.U_TYPE){
        alu_op := MuxCase(ALU_OP.PASS, Seq(
            (opcode === "b0110111".U) -> ALU_OP.PASS,
            (opcode === "b0010111".U) -> ALU_OP.ADD))
    }.elsewhen(instr_type === INSTR_TYPE.J_TYPE){
        alu_op := ALU_OP.ADD
    }.elsewhen(instr_type === INSTR_TYPE.I_TYPE){
        when(opcode === "b1100111".U){
            alu_op := ALU_OP.ADD
        }.elsewhen(opcode === "b0000011".U){
            alu_op := ALU_OP.ADD
        }.elsewhen(opcode === "b0010011".U){
            alu_op := MuxCase(ALU_OP.PASS, Seq(
                (op_help === "b000".U) -> ALU_OP.ADD,
                (op_help === "b010".U) -> ALU_OP.SLT,
                (op_help === "b011".U) -> ALU_OP.SLTU,
                (op_help === "b100".U) -> ALU_OP.XOR,
                (op_help === "b110".U) -> ALU_OP.OR,
                (op_help === "b111".U) -> ALU_OP.AND,
                (op_help === "b001".U) -> ALU_OP.LSL,
                (op_help === "b101".U) -> Mux(io.inst_i(30) === 1.U, ALU_OP.ASR, ALU_OP.LSR)))
        }.elsewhen(opcode === "b0001111".U){
            alu_op := ALU_OP.PASS
        }.elsewhen(opcode === "b1110011".U){
            alu_op := ALU_OP.PASS
        }.otherwise{
            alu_op := ALU_OP.PASS
        }
    }.elsewhen(instr_type === INSTR_TYPE.B_TYPE){
        alu_op := MuxCase(ALU_OP.PASS, Seq(
            (op_help === "b000".U) -> ALU_OP.EQ,
            (op_help === "b001".U) -> ALU_OP.EQ,
            (op_help === "b100".U) -> ALU_OP.SLT,
            (op_help === "b101".U) -> ALU_OP.SLT,
            (op_help === "b110".U) -> ALU_OP.SLTU,
            (op_help === "b111".U) -> ALU_OP.SLTU))
    }.elsewhen(instr_type === INSTR_TYPE.S_TYPE){
        alu_op := ALU_OP.ADD
    }.elsewhen(instr_type === INSTR_TYPE.R_TYPE){
        when(io.inst_i(30) === 1.U){
            alu_op := MuxCase(ALU_OP.PASS, Seq(
                (op_help === "b000".U) -> ALU_OP.SUB,
                (op_help === "b101".U) -> ALU_OP.ASR))
        }.otherwise{
            alu_op := MuxCase(ALU_OP.PASS, Seq(
                (op_help === "b000".U) -> ALU_OP.ADD,
                (op_help === "b001".U) -> ALU_OP.LSL,
                (op_help === "b010".U) -> ALU_OP.SLT,
                (op_help === "b011".U) -> ALU_OP.SLTU,
                (op_help === "b100".U) -> ALU_OP.XOR,
                (op_help === "b101".U) -> ALU_OP.LSR,
                (op_help === "b110".U) -> ALU_OP.OR,
                (op_help === "b111".U) -> ALU_OP.AND))
        }
    }.otherwise{
        alu_op := ALU_OP.PASS
    }

    // 改：新增 b_type，1=不取反，0=取反（funct3[0] 为 0 时不取反）
    val b_type = WireInit(true.B)
    when(instr_type === INSTR_TYPE.B_TYPE){
        b_type := io.inst_i(12) === 0.U
    }.otherwise{
        b_type := true.B
    }

    // 改：补 val；改：inst_i -> io.inst_i；改：MuxLookup -> MuxCase；改：decode_en 门控
    val load = WireInit(0.B)//是否读取内存
    val load_type = WireInit(LS_OP.WORD)//读取内存的类型
    load := decode_en && (opcode === "b0000011".U)
    // ===== 改：非 load 时 load_type 归位 WORD，避免输出垃圾值 =====
    load_type := Mux(load, MuxCase(LS_OP.WORD, Seq(
        (op_help === "b000".U) -> LS_OP.BYTE,
        (op_help === "b001".U) -> LS_OP.HW,
        (op_help === "b010".U) -> LS_OP.WORD,
        (op_help === "b100".U) -> LS_OP.BYTE,
        (op_help === "b101".U) -> LS_OP.HW)), LS_OP.WORD)
    // 改：补 val；改：inst_i -> io.inst_i；改：MuxLookup -> MuxCase；改：decode_en 门控
    val store = WireInit(0.B)//是否写入内存
    val store_type = WireInit(LS_OP.WORD)//写入内存的类型
    store := decode_en && (opcode === "b0100011".U)
    // ===== 改：非 store 时 store_type 归位 WORD =====
    store_type := Mux(store, MuxCase(LS_OP.WORD, Seq(
        (op_help === "b000".U) -> LS_OP.BYTE,
        (op_help === "b001".U) -> LS_OP.HW,
        (op_help === "b010".U) -> LS_OP.WORD)), LS_OP.WORD)
    // 改：补 val
    val ls_ext = WireInit(0.B)//对取出的数做什么扩展
    when(load&&(op_help === "b100".U || op_help === "b101".U)){
        ls_ext := 1.B
    }.otherwise{
        ls_ext := 0.B
    }

    // 改：补 val 和默认值；改：inst_i -> io.inst_i；改：decode_en 门控
    // ===== 改：补齐 otherwise；按 inst(31,20) 精确区分 ecall/ebreak/mret；
    //            is_csr 只表示真正的 CSR 读改写（funct3∈{001,010,011,101,110,111}）=====
    val is_csr = WireInit(0.B)
    val is_ecall = WireInit(0.B)
    val is_ebreak = WireInit(0.B)
    val is_mret = WireInit(0.B)
    val csr_op = WireInit(CSR_OP.CSRRW)
    // ===== 改：新增 csr_addr / csr_uimm =====
    // 注：机器模式下 csr[11:8] 应为 0011（M 模式），这里的合法性检查留给 CSR 模块，
    //     ID 只负责把编号和立即数译出来（你说的“直接不在 ID 阶段处理也可”）
    val csr_addr = WireInit(0.U(12.W))
    val csr_uimm = WireInit(0.U(32.W))
    when(decode_en && opcode === "b1110011".U){
        // funct3=000 的三条特殊指令，用 imm[11:0] 唯一区分
        is_ecall  := io.inst_i(31,20) === "b000000000000".U
        is_ebreak := io.inst_i(31,20) === "b000000000001".U
        is_mret   := io.inst_i(31,20) === "b001100000010".U
        // 真正的 CSR 读改写：funct3 只能是 001/010/011/101/110/111（100 非法，不置位）
        is_csr    := (op_help === "b001".U) || (op_help === "b010".U) || (op_help === "b011".U) ||
                     (op_help === "b101".U) || (op_help === "b110".U) || (op_help === "b111".U)
        csr_op := MuxCase(CSR_OP.CSRRW, Seq(
            (op_help === "b001".U) -> CSR_OP.CSRRW,
            (op_help === "b010".U) -> CSR_OP.CSRRS,
            (op_help === "b011".U) -> CSR_OP.CSRRC,
            (op_help === "b101".U) -> CSR_OP.CSRRWI,
            (op_help === "b110".U) -> CSR_OP.CSRRSI,
            (op_help === "b111".U) -> CSR_OP.CSRRCI))
        // CSR 编号
        csr_addr := io.inst_i(31,20)
        // 只有立即数型（101/110/111）用 rs1 字段当 zimm，其余给 0
        csr_uimm := Mux(op_help(2) === 1.U, zero_ext(io.inst_i(19,15),32), 0.U)
    }.otherwise{
        is_csr := 0.B
        is_ecall := 0.B
        is_ebreak := 0.B
        is_mret := 0.B
        csr_op := CSR_OP.CSRRW
        csr_addr := 0.U
        csr_uimm := 0.U
    }

    // ===== 改：新增 rd_wen；CSR 读改写也写 rd，写回源用 is_csr 区分（普通/CSR）=====
    val rd_wen = WireInit(0.B)
    rd_wen := decode_en && (
        opcode === "b0110011".U ||   // OP
        opcode === "b0010011".U ||   // OP-IMM
        opcode === "b0000011".U ||   // LOAD
        opcode === "b0110111".U ||   // LUI
        opcode === "b0010111".U ||   // AUIPC
        opcode === "b1101111".U ||   // JAL
        opcode === "b1100111".U ||   // JALR
        is_csr)                      // CSRRW/S/C/I...（读旧 CSR 写 rd）

    // ===== 改：原 jump_decode 拆成 is_jal / is_jalr / is_branch 三个信号 =====
    //（原注释：是否是跳转指令）
    val is_jal = WireInit(0.B)
    is_jal := decode_en && (opcode === "b1101111".U)
    val is_jalr = WireInit(0.B)
    is_jalr := decode_en && (opcode === "b1100111".U)
    val is_branch = WireInit(0.B)
    is_branch := decode_en && (opcode === "b1100011".U)

    // ===== 改：fence_i 加 decode_en 门控，改用 funct3 判定；
    //            FENCE 在本 CPU 中当空指令（严格顺序），所以不再单独出 is_fence =====
    val fence_i = WireInit(0.B)
    fence_i := decode_en && (opcode === "b0001111".U) && (op_help === "b001".U)

}
*/
