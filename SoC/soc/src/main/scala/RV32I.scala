package maincode

import chisel3._
import chisel3.util._

/** RV32I 指令编码库。
  *
  * 集中定义 RV32I 基本整数指令集的 opcode/funct3/funct7 常量、六种指令
  * 格式的字段拼接方法、每条指令的编码方法，以及一张与
  * docs/RV32I指令集.md 中的编码表一一对应的指令信息表。
  *
  * 所有成员只产生 Scala 常量或组合逻辑，可以直接在译码器、控制器和
  * 测试平台中引用：
  * {{{
  *   val inst  = RV32I.ADDI(1.U, 0.U, 5)          // addi x1, x0, 5
  *   val isAdd = RV32I.Field.opcode(inst) === RV32I.Opcode.OP &&
  *               RV32I.Field.funct3(inst) === RV32I.Funct3.ADD &&
  *               RV32I.Field.funct7(inst) === RV32I.Funct7.BASE
  * }}}
  */
object RV32I {

  /** 指令字位宽。 */
  val InstWidth = 32

  // ------------------------------------------------------------------ 格式

  /** RV32I 的六种基本指令格式。 */
  sealed trait Format

  /** 指令格式单例。 */
  object Format {
    case object R extends Format
    case object I extends Format
    case object S extends Format
    case object B extends Format
    case object U extends Format
    case object J extends Format
  }

  // ---------------------------------------------------------------- 操作码

  /** opcode[6:0]：指令主操作码。 */
  object Opcode {
    val LOAD     = "b0000011".U(7.W) // 加载
    val MISC_MEM = "b0001111".U(7.W) // FENCE / FENCE.I
    val OP_IMM   = "b0010011".U(7.W) // 立即数运算
    val AUIPC    = "b0010111".U(7.W) // 高位立即数加 PC
    val STORE    = "b0100011".U(7.W) // 存储
    val OP       = "b0110011".U(7.W) // 寄存器运算
    val LUI      = "b0110111".U(7.W) // 高位立即数
    val BRANCH   = "b1100011".U(7.W) // 分支
    val JALR     = "b1100111".U(7.W) // 间接跳转
    val JAL      = "b1101111".U(7.W) // 直接跳转
    val SYSTEM   = "b1110011".U(7.W) // ECALL / EBREAK
  }

  /** funct3[14:12]：3 位功能码，按指令类别分组。 */
  object Funct3 {
    // OP / OP-IMM
    val ADD  = "b000".U(3.W)
    val SLL  = "b001".U(3.W)
    val SLT  = "b010".U(3.W)
    val SLTU = "b011".U(3.W)
    val XOR  = "b100".U(3.W)
    val SRL  = "b101".U(3.W) // SRA / SRAI 也是 101，由 funct7 区分
    val OR   = "b110".U(3.W)
    val AND  = "b111".U(3.W)

    // LOAD
    val LB  = "b000".U(3.W)
    val LH  = "b001".U(3.W)
    val LW  = "b010".U(3.W)
    val LBU = "b100".U(3.W)
    val LHU = "b101".U(3.W)

    // STORE
    val SB = "b000".U(3.W)
    val SH = "b001".U(3.W)
    val SW = "b010".U(3.W)

    // BRANCH
    val BEQ  = "b000".U(3.W)
    val BNE  = "b001".U(3.W)
    val BLT  = "b100".U(3.W)
    val BGE  = "b101".U(3.W)
    val BLTU = "b110".U(3.W)
    val BGEU = "b111".U(3.W)

    // JALR / SYSTEM / MISC-MEM
    val JALR    = "b000".U(3.W)
    val SYSTEM  = "b000".U(3.W)
    val FENCE   = "b000".U(3.W)
    val FENCE_I = "b001".U(3.W)
  }

  /** funct7[31:25]：7 位功能码，仅部分指令使用。 */
  object Funct7 {
    val BASE = "b0000000".U(7.W) // ADD、SLL、SLT、SLTU、XOR、SRL、OR、AND、SLLI、SRLI
    val ALT  = "b0100000".U(7.W) // SUB、SRA、SRAI
  }

  /** 从 32 位指令字中提取各字段。 */
  object Field {
    def opcode(inst: UInt): UInt = inst(6, 0)
    def rd(inst: UInt): UInt     = inst(11, 7)
    def funct3(inst: UInt): UInt = inst(14, 12)
    def rs1(inst: UInt): UInt    = inst(19, 15)
    def rs2(inst: UInt): UInt    = inst(24, 20)
    def funct7(inst: UInt): UInt = inst(31, 25)

    /** I 型立即数 imm[11:0]，未符号扩展。 */
    def immI(inst: UInt): UInt = inst(31, 20)

    /** S 型立即数 imm[11:0]，未符号扩展。 */
    def immS(inst: UInt): UInt = Cat(inst(31, 25), inst(11, 7))

    /** B 型立即数 imm[12:0]，未符号扩展，最低位为 0。 */
    def immB(inst: UInt): UInt =
      Cat(inst(31), inst(7), inst(30, 25), inst(11, 8), 0.U(1.W))

    /** U 型立即数 imm[31:12] 左移 12 位后的值。 */
    def immU(inst: UInt): UInt = Cat(inst(31, 12), 0.U(12.W))

    /** J 型立即数 imm[20:0]，未符号扩展，最低位为 0。 */
    def immJ(inst: UInt): UInt =
      Cat(inst(31), inst(19, 12), inst(20), inst(30, 21), 0.U(1.W))
  }

  // -------------------------------------------------------------- 通用编码

  /** 取 value 的低 width 位，保证字段宽度固定。 */
  private def lowBits(value: UInt, width: Int): UInt =
    value.pad(width)(width - 1, 0)

  /** 把 Scala 整数转换为 width 位二进制补码。 */
  private def sext(value: Int, width: Int): UInt =
    (value & ((1 << width) - 1)).U(width.W)

  /** R 型：funct7 | rs2 | rs1 | funct3 | rd | opcode。 */
  def rType(opcode: UInt, rd: UInt, funct3: UInt, rs1: UInt, rs2: UInt, funct7: UInt): UInt =
    Cat(lowBits(funct7, 7), lowBits(rs2, 5), lowBits(rs1, 5),
        lowBits(funct3, 3), lowBits(rd, 5), lowBits(opcode, 7))

  /** I 型：imm[11:0] | rs1 | funct3 | rd | opcode。 */
  def iType(opcode: UInt, rd: UInt, funct3: UInt, rs1: UInt, imm: UInt): UInt =
    Cat(lowBits(imm, 12), lowBits(rs1, 5), lowBits(funct3, 3),
        lowBits(rd, 5), lowBits(opcode, 7))

  /** S 型：imm[11:5] | rs2 | rs1 | funct3 | imm[4:0] | opcode。 */
  def sType(opcode: UInt, funct3: UInt, rs1: UInt, rs2: UInt, imm: UInt): UInt = {
    val off = lowBits(imm, 12)
    Cat(off(11, 5), lowBits(rs2, 5), lowBits(rs1, 5), lowBits(funct3, 3),
        off(4, 0), lowBits(opcode, 7))
  }

  /** B 型：imm[12] | imm[10:5] | rs2 | rs1 | funct3 | imm[4:1] | imm[11] | opcode。 */
  def bType(opcode: UInt, funct3: UInt, rs1: UInt, rs2: UInt, imm: UInt): UInt = {
    val off = lowBits(imm, 13)
    Cat(off(12), off(10, 5), lowBits(rs2, 5), lowBits(rs1, 5),
        lowBits(funct3, 3), off(4, 1), off(11), lowBits(opcode, 7))
  }

  /** U 型：imm[31:12] | rd | opcode。 */
  def uType(opcode: UInt, rd: UInt, imm: UInt): UInt =
    Cat(lowBits(imm, 20), lowBits(rd, 5), lowBits(opcode, 7))

  /** J 型：imm[20] | imm[10:1] | imm[11] | imm[19:12] | rd | opcode。 */
  def jType(opcode: UInt, rd: UInt, imm: UInt): UInt = {
    val off = lowBits(imm, 21)
    Cat(off(20), off(10, 1), off(11), off(19, 12),
        lowBits(rd, 5), lowBits(opcode, 7))
  }

  // -------------------------------------------------------------- R 型指令
  def ADD(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.ADD, rs1, rs2, Funct7.BASE)
  def SUB(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.ADD, rs1, rs2, Funct7.ALT)
  def SLL(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.SLL, rs1, rs2, Funct7.BASE)
  def SLT(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.SLT, rs1, rs2, Funct7.BASE)
  def SLTU(rd: UInt, rs1: UInt, rs2: UInt): UInt = rType(Opcode.OP, rd, Funct3.SLTU, rs1, rs2, Funct7.BASE)
  def XOR(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.XOR, rs1, rs2, Funct7.BASE)
  def SRL(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.SRL, rs1, rs2, Funct7.BASE)
  def SRA(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.SRL, rs1, rs2, Funct7.ALT)
  def OR(rd: UInt, rs1: UInt, rs2: UInt): UInt   = rType(Opcode.OP, rd, Funct3.OR, rs1, rs2, Funct7.BASE)
  def AND(rd: UInt, rs1: UInt, rs2: UInt): UInt  = rType(Opcode.OP, rd, Funct3.AND, rs1, rs2, Funct7.BASE)

  // -------------------------------------------------------------- I 型运算
  def ADDI(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.OP_IMM, rd, Funct3.ADD, rs1, imm)
  def ADDI(rd: UInt, rs1: UInt, imm: Int): UInt   = ADDI(rd, rs1, sext(imm, 12))
  def SLTI(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.OP_IMM, rd, Funct3.SLT, rs1, imm)
  def SLTI(rd: UInt, rs1: UInt, imm: Int): UInt   = SLTI(rd, rs1, sext(imm, 12))
  def SLTIU(rd: UInt, rs1: UInt, imm: UInt): UInt = iType(Opcode.OP_IMM, rd, Funct3.SLTU, rs1, imm)
  def SLTIU(rd: UInt, rs1: UInt, imm: Int): UInt  = SLTIU(rd, rs1, sext(imm, 12))
  def XORI(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.OP_IMM, rd, Funct3.XOR, rs1, imm)
  def XORI(rd: UInt, rs1: UInt, imm: Int): UInt   = XORI(rd, rs1, sext(imm, 12))
  def ORI(rd: UInt, rs1: UInt, imm: UInt): UInt   = iType(Opcode.OP_IMM, rd, Funct3.OR, rs1, imm)
  def ORI(rd: UInt, rs1: UInt, imm: Int): UInt    = ORI(rd, rs1, sext(imm, 12))
  def ANDI(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.OP_IMM, rd, Funct3.AND, rs1, imm)
  def ANDI(rd: UInt, rs1: UInt, imm: Int): UInt   = ANDI(rd, rs1, sext(imm, 12))

  /** SLLI：shamt 为 5 位移位量。 */
  def SLLI(rd: UInt, rs1: UInt, shamt: UInt): UInt =
    iType(Opcode.OP_IMM, rd, Funct3.SLL, rs1, Cat(Funct7.BASE, lowBits(shamt, 5)))
  def SLLI(rd: UInt, rs1: UInt, shamt: Int): UInt = SLLI(rd, rs1, sext(shamt, 5))

  /** SRLI：shamt 为 5 位移位量。 */
  def SRLI(rd: UInt, rs1: UInt, shamt: UInt): UInt =
    iType(Opcode.OP_IMM, rd, Funct3.SRL, rs1, Cat(Funct7.BASE, lowBits(shamt, 5)))
  def SRLI(rd: UInt, rs1: UInt, shamt: Int): UInt = SRLI(rd, rs1, sext(shamt, 5))

  /** SRAI：shamt 为 5 位移位量。 */
  def SRAI(rd: UInt, rs1: UInt, shamt: UInt): UInt =
    iType(Opcode.OP_IMM, rd, Funct3.SRL, rs1, Cat(Funct7.ALT, lowBits(shamt, 5)))
  def SRAI(rd: UInt, rs1: UInt, shamt: Int): UInt = SRAI(rd, rs1, sext(shamt, 5))

  // ---------------------------------------------------------------- 加载
  def LB(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.LOAD, rd, Funct3.LB, rs1, imm)
  def LB(rd: UInt, rs1: UInt, imm: Int): UInt   = LB(rd, rs1, sext(imm, 12))
  def LH(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.LOAD, rd, Funct3.LH, rs1, imm)
  def LH(rd: UInt, rs1: UInt, imm: Int): UInt   = LH(rd, rs1, sext(imm, 12))
  def LW(rd: UInt, rs1: UInt, imm: UInt): UInt  = iType(Opcode.LOAD, rd, Funct3.LW, rs1, imm)
  def LW(rd: UInt, rs1: UInt, imm: Int): UInt   = LW(rd, rs1, sext(imm, 12))
  def LBU(rd: UInt, rs1: UInt, imm: UInt): UInt = iType(Opcode.LOAD, rd, Funct3.LBU, rs1, imm)
  def LBU(rd: UInt, rs1: UInt, imm: Int): UInt  = LBU(rd, rs1, sext(imm, 12))
  def LHU(rd: UInt, rs1: UInt, imm: UInt): UInt = iType(Opcode.LOAD, rd, Funct3.LHU, rs1, imm)
  def LHU(rd: UInt, rs1: UInt, imm: Int): UInt  = LHU(rd, rs1, sext(imm, 12))

  // ---------------------------------------------------------------- 存储
  def SB(rs2: UInt, rs1: UInt, imm: UInt): UInt = sType(Opcode.STORE, Funct3.SB, rs1, rs2, imm)
  def SB(rs2: UInt, rs1: UInt, imm: Int): UInt  = SB(rs2, rs1, sext(imm, 12))
  def SH(rs2: UInt, rs1: UInt, imm: UInt): UInt = sType(Opcode.STORE, Funct3.SH, rs1, rs2, imm)
  def SH(rs2: UInt, rs1: UInt, imm: Int): UInt  = SH(rs2, rs1, sext(imm, 12))
  def SW(rs2: UInt, rs1: UInt, imm: UInt): UInt = sType(Opcode.STORE, Funct3.SW, rs1, rs2, imm)
  def SW(rs2: UInt, rs1: UInt, imm: Int): UInt  = SW(rs2, rs1, sext(imm, 12))

  // ---------------------------------------------------------------- 分支
  def BEQ(rs1: UInt, rs2: UInt, imm: UInt): UInt  = bType(Opcode.BRANCH, Funct3.BEQ, rs1, rs2, imm)
  def BEQ(rs1: UInt, rs2: UInt, imm: Int): UInt   = BEQ(rs1, rs2, sext(imm, 13))
  def BNE(rs1: UInt, rs2: UInt, imm: UInt): UInt  = bType(Opcode.BRANCH, Funct3.BNE, rs1, rs2, imm)
  def BNE(rs1: UInt, rs2: UInt, imm: Int): UInt   = BNE(rs1, rs2, sext(imm, 13))
  def BLT(rs1: UInt, rs2: UInt, imm: UInt): UInt  = bType(Opcode.BRANCH, Funct3.BLT, rs1, rs2, imm)
  def BLT(rs1: UInt, rs2: UInt, imm: Int): UInt   = BLT(rs1, rs2, sext(imm, 13))
  def BGE(rs1: UInt, rs2: UInt, imm: UInt): UInt  = bType(Opcode.BRANCH, Funct3.BGE, rs1, rs2, imm)
  def BGE(rs1: UInt, rs2: UInt, imm: Int): UInt   = BGE(rs1, rs2, sext(imm, 13))
  def BLTU(rs1: UInt, rs2: UInt, imm: UInt): UInt = bType(Opcode.BRANCH, Funct3.BLTU, rs1, rs2, imm)
  def BLTU(rs1: UInt, rs2: UInt, imm: Int): UInt  = BLTU(rs1, rs2, sext(imm, 13))
  def BGEU(rs1: UInt, rs2: UInt, imm: UInt): UInt = bType(Opcode.BRANCH, Funct3.BGEU, rs1, rs2, imm)
  def BGEU(rs1: UInt, rs2: UInt, imm: Int): UInt  = BGEU(rs1, rs2, sext(imm, 13))

  // ---------------------------------------------------------------- 跳转
  def JAL(rd: UInt, imm: UInt): UInt = jType(Opcode.JAL, rd, imm)
  def JAL(rd: UInt, imm: Int): UInt  = JAL(rd, sext(imm, 21))
  def JALR(rd: UInt, rs1: UInt, imm: UInt): UInt = iType(Opcode.JALR, rd, Funct3.JALR, rs1, imm)
  def JALR(rd: UInt, rs1: UInt, imm: Int): UInt  = JALR(rd, rs1, sext(imm, 12))

  // ------------------------------------------------------------ 高位立即数
  /** LUI：imm 为 20 位立即数字段 imm[31:12]，即 rd = imm << 12。 */
  def LUI(rd: UInt, imm: UInt): UInt = uType(Opcode.LUI, rd, imm)
  def LUI(rd: UInt, imm: Int): UInt  = LUI(rd, sext(imm, 20))

  /** AUIPC：imm 为 20 位立即数字段 imm[31:12]，即 rd = pc + (imm << 12)。 */
  def AUIPC(rd: UInt, imm: UInt): UInt = uType(Opcode.AUIPC, rd, imm)
  def AUIPC(rd: UInt, imm: Int): UInt  = AUIPC(rd, sext(imm, 20))

  // ---------------------------------------------------------- 系统与内存序
  /** FENCE：fm | pred | succ | rs1 | 000 | rd | 0001111。 */
  def FENCE(rd: UInt, rs1: UInt, fm: UInt, pred: UInt, succ: UInt): UInt =
    iType(Opcode.MISC_MEM, rd, Funct3.FENCE, rs1,
      Cat(lowBits(fm, 4), lowBits(pred, 4), lowBits(succ, 4)))

  /** 全屏障 fence iorw, iorw，机器码 0x0FF0000F。 */
  def FENCE(): UInt = FENCE(0.U, 0.U, 0.U, 15.U, 15.U)

  /** FENCE.I：指令流同步，rs1、rd 通常为 0。 */
  def FENCE_I(rd: UInt, rs1: UInt): UInt =
    iType(Opcode.MISC_MEM, rd, Funct3.FENCE_I, rs1, 0.U)

  /** fence.i，机器码 0x0000100F。 */
  def FENCE_I(): UInt = FENCE_I(0.U, 0.U)

  /** ECALL，机器码 0x00000073。 */
  def ECALL(): UInt = iType(Opcode.SYSTEM, 0.U, Funct3.SYSTEM, 0.U, 0.U)

  /** EBREAK，机器码 0x00100073。 */
  def EBREAK(): UInt = iType(Opcode.SYSTEM, 0.U, Funct3.SYSTEM, 0.U, 1.U)

  // ---------------------------------------------------------------- 指令表

  /** 一条 RV32I 指令的静态编码信息。
    *
    * @param name   汇编助记符
    * @param format 指令格式
    * @param opcode opcode[6:0]
    * @param funct3 funct3[14:12]；None 表示该格式没有 funct3 字段
    * @param funct7 funct7[31:25]；None 表示该格式没有 funct7 字段
    */
  case class Instr(name: String, format: Format, opcode: Int, funct3: Option[Int], funct7: Option[Int]) {

    /** 判断 inst 的 opcode/funct3/funct7 是否与本指令匹配。
      *
      * 注意：ECALL 与 EBREAK 的 opcode/funct3 完全相同，还需比较 imm 字段。
      */
    def matches(inst: UInt): Bool = {
      val f3Ok = funct3 match {
        case Some(f3) => Field.funct3(inst) === f3.U(3.W)
        case None     => true.B
      }
      val f7Ok = funct7 match {
        case Some(f7) => Field.funct7(inst) === f7.U(7.W)
        case None     => true.B
      }
      Field.opcode(inst) === opcode.U(7.W) && f3Ok && f7Ok
    }
  }

  /** 全部 41 条 RV32I 指令的编码表，与 docs/RV32I指令集.md 中的表格一一对应。 */
  val all: Seq[Instr] = Seq(
    Instr("ADD", Format.R, 0x33, Some(0x0), Some(0x00)),
    Instr("SUB", Format.R, 0x33, Some(0x0), Some(0x20)),
    Instr("SLL", Format.R, 0x33, Some(0x1), Some(0x00)),
    Instr("SLT", Format.R, 0x33, Some(0x2), Some(0x00)),
    Instr("SLTU", Format.R, 0x33, Some(0x3), Some(0x00)),
    Instr("XOR", Format.R, 0x33, Some(0x4), Some(0x00)),
    Instr("SRL", Format.R, 0x33, Some(0x5), Some(0x00)),
    Instr("SRA", Format.R, 0x33, Some(0x5), Some(0x20)),
    Instr("OR", Format.R, 0x33, Some(0x6), Some(0x00)),
    Instr("AND", Format.R, 0x33, Some(0x7), Some(0x00)),
    Instr("ADDI", Format.I, 0x13, Some(0x0), None),
    Instr("SLTI", Format.I, 0x13, Some(0x2), None),
    Instr("SLTIU", Format.I, 0x13, Some(0x3), None),
    Instr("XORI", Format.I, 0x13, Some(0x4), None),
    Instr("ORI", Format.I, 0x13, Some(0x6), None),
    Instr("ANDI", Format.I, 0x13, Some(0x7), None),
    Instr("SLLI", Format.I, 0x13, Some(0x1), Some(0x00)),
    Instr("SRLI", Format.I, 0x13, Some(0x5), Some(0x00)),
    Instr("SRAI", Format.I, 0x13, Some(0x5), Some(0x20)),
    Instr("LB", Format.I, 0x03, Some(0x0), None),
    Instr("LH", Format.I, 0x03, Some(0x1), None),
    Instr("LW", Format.I, 0x03, Some(0x2), None),
    Instr("LBU", Format.I, 0x03, Some(0x4), None),
    Instr("LHU", Format.I, 0x03, Some(0x5), None),
    Instr("SB", Format.S, 0x23, Some(0x0), None),
    Instr("SH", Format.S, 0x23, Some(0x1), None),
    Instr("SW", Format.S, 0x23, Some(0x2), None),
    Instr("BEQ", Format.B, 0x63, Some(0x0), None),
    Instr("BNE", Format.B, 0x63, Some(0x1), None),
    Instr("BLT", Format.B, 0x63, Some(0x4), None),
    Instr("BGE", Format.B, 0x63, Some(0x5), None),
    Instr("BLTU", Format.B, 0x63, Some(0x6), None),
    Instr("BGEU", Format.B, 0x63, Some(0x7), None),
    Instr("JAL", Format.J, 0x6F, None, None),
    Instr("JALR", Format.I, 0x67, Some(0x0), None),
    Instr("LUI", Format.U, 0x37, None, None),
    Instr("AUIPC", Format.U, 0x17, None, None),
    Instr("FENCE", Format.I, 0x0F, Some(0x0), None),
    Instr("FENCE.I", Format.I, 0x0F, Some(0x1), None),
    Instr("ECALL", Format.I, 0x73, Some(0x0), None),
    Instr("EBREAK", Format.I, 0x73, Some(0x0), None)
  )

  /** 按助记符索引的指令表。 */
  val byName: Map[String, Instr] = all.map(i => i.name -> i).toMap

  /** 按 opcode 分组的指令表。 */
  val byOpcode: Map[Int, Seq[Instr]] = all.groupBy(_.opcode)
}
