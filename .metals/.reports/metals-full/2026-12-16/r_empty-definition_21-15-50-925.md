error id: file://<WORKSPACE>/SoC/cpu/src/ID.scala:when.
file://<WORKSPACE>/SoC/cpu/src/ID.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/when.
	 -chisel3/when#
	 -chisel3/when().
	 -chisel3/util/when.
	 -chisel3/util/when#
	 -chisel3/util/when().
	 -when.
	 -when#
	 -when().
	 -scala/Predef.when.
	 -scala/Predef.when#
	 -scala/Predef.when().
offset: 13534
uri: file://<WORKSPACE>/SoC/cpu/src/ID.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

// 指令的功能分类：按格式粗分，具体操作由 alu_op 等信号区分
object INSTR_TYPE extends ChiselEnum{
    val U_TYPE, J_TYPE, I_TYPE, B_TYPE, S_TYPE, R_TYPE, NOP = Value
}
// ALU 操作码
object ALU_OP extends ChiselEnum{
    val ADD,SUB,AND,OR,LSL,LSR,ASR,XOR,EQ,SLT,SLTU,PASS = Value
}
// 访存宽度
object LS_OP extends ChiselEnum{
    val WORD,HW,BYTE = Value
}
// CSR 读改写方式
object CSR_OP extends ChiselEnum{
    val CSRRW,CSRRS,CSRRC,CSRRWI,CSRRSI,CSRRCI = Value
}
object CSR_TYPE extends ChiselEnum{
    val R,W,RW = Value
}
class ID extends Module{
    val io = IO(new Bundle{
        // 架构寄存器读端口
        val id_interface = new ID_interface
        // IF 送来的指令与握手
        val stall_i = Input(Bool())
        val inst_i = Input(UInt(32.W))
        val inst_valid = Input(Bool())
        val flush = Input(Bool())
        // 当前指令 PC：AUIPC / JAL 用
        val pc_i = Input(UInt(32.W))
        // 送给 EX 的译码结果
        val alu_op = Output(ALU_OP())
        val op1 = Output(UInt(32.W))
        val op2 = Output(UInt(32.W))
        // [新改] addr 改为 rd：写回架构寄存器的地址（5 位）
        val rd = Output(UInt(5.W))
        // [新改] 以下控制输出为新增
        val rd_wen = Output(Bool())
        val imm = Output(UInt(32.W))
        val store_data = Output(UInt(32.W))
        val b_type = Output(Bool())//是否反转比大小结果
        val is_branch = Output(Bool())
        val is_jal = Output(Bool())
        val is_jalr = Output(Bool())
        val is_ecall = Output(Bool())
        val is_ebreak = Output(Bool())
        val is_mret = Output(Bool())
        val is_csr = Output(Bool())
        val csr_addr = Output(UInt(12.W))
        val csr_op = Output(CSR_OP())
        val csr_wdata = Output(UInt(32.W))
        val csr_type = Output(CSR_TYPE())//新增csr读写
        val load = Output(Bool())
        val load_type = Output(LS_OP())
        val store = Output(Bool())
        val store_type = Output(LS_OP())
        val ls_ext = Output(Bool())//load/store按何种方式扩展
        // [新改] 指令 PC 直通给 EX（JAL/JALR 的 pc+4、分支目标、mepc 都要用）
        val pc = Output(UInt(32.W))
    })

    // ===== [新改] 所有内部信号统一先在这里声明，后面再驱动（避免“先用后定义”）=====
    val inst         = Wire(UInt(32.W))            // 本拍参与译码的指令
    val opcode       = WireInit(0.U(7.W))
    val op_help      = WireInit(0.U(3.W))
    val rd_idx       = WireInit(0.U(5.W))
    val rs1          = WireInit(0.U(5.W))
    val rs2          = WireInit(0.U(5.W))
    val read_instr   = WireInit(false.B)
    val decode_en    = WireInit(false.B)
    val instr_type   = Wire(INSTR_TYPE())
    val imm          = WireInit(0.U(32.W))
    val alu_op       = WireInit(ALU_OP.PASS)
    val b_type       = WireInit(true.B)
    val load         = WireInit(0.B)
    val load_type    = WireInit(LS_OP.WORD)
    val store        = WireInit(0.B)
    val store_type   = WireInit(LS_OP.WORD)
    val ls_ext       = WireInit(0.B)
    val is_csr       = WireInit(0.B)
    val is_ecall     = WireInit(0.B)
    val is_ebreak    = WireInit(0.B)
    val is_mret      = WireInit(0.B)
    val csr_op       = WireInit(CSR_OP.CSRRW)
    val csr_addr     = WireInit(0.U(12.W))
    val csr_uimm     = WireInit(0.U(32.W))
    val sys_000      = WireInit(false.B)
    val is_jal       = WireInit(0.B)
    val is_jalr      = WireInit(0.B)
    val is_branch    = WireInit(0.B)
    val ren_1        = WireInit(0.B)
    val ren_2        = WireInit(0.B)
    val rs1_data     = WireInit(0.U(32.W))
    val rs2_data     = WireInit(0.U(32.W))
    val use_pc       = WireInit(false.B)
    val use_imm      = WireInit(false.B)
    val csr_wdata    = WireInit(0.U(32.W))
    val rd_wen       = WireInit(0.B)
    val csr_type     = WireInit(CSR_TYPE.RW)
    // ===== [新改] 指令字段与读指令握手（MUX -> Mux）=====
    read_instr := io.inst_valid && !io.stall_i
    inst := Mux(read_instr, io.inst_i, 0.U(32.W))
    opcode := inst(6,0)
    op_help := inst(14,12)
    rd_idx := inst(11,7)
    rs1 := inst(19,15)
    rs2 := inst(24,20)

    // 译码使能：指令有效且没被冲刷；否则所有控制按 NOP 处理
    decode_en := io.inst_valid && !io.flush

    // opcode -> 指令类型；未识别或冲刷时按 NOP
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

    // 立即数：U/J/B/S 拼接后符号扩展；
    // I 型里只有 OP-IMM 的移位用 5 位 shamt（零扩展），其余 I 型（ADDI/LW/LHU/JALR…）符号扩展
    imm := MuxCase(0.U, Seq(
        (instr_type === INSTR_TYPE.U_TYPE) -> Cat(inst(31,12), 0.U(12.W)),
        (instr_type === INSTR_TYPE.J_TYPE) -> sign_ext(
            Cat(inst(31),inst(19,12),inst(20),inst(30,21),0.U(1.W)),32),
        (instr_type === INSTR_TYPE.I_TYPE) -> Mux(
            // [新改] 加 opcode 限制：只有 OP-IMM 的 funct3=001/101 才是移位；
            //        LHU(funct3=101)、CSRRWI 等不再被误当成移位
            (opcode === "b0010011".U) && (op_help === "b001".U || op_help === "b101".U),
            zero_ext(inst(24,20),32),
            sign_ext(inst(31,20),32)),
        (instr_type === INSTR_TYPE.B_TYPE) -> sign_ext(
            Cat(inst(31),inst(7),inst(30,25),inst(11,8),0.U(1.W)),32),
        (instr_type === INSTR_TYPE.S_TYPE) -> sign_ext(
            Cat(inst(31,25),inst(11,7)),32)
    ))

    // ALU 操作：按类型分类，再按 opcode/funct3 细分
    when(instr_type === INSTR_TYPE.U_TYPE){
        // [新改] LUI 与 AUIPC 都用 ADD：LUI 是 0+imm，AUIPC 是 pc+imm，不再依赖 PASS
        alu_op := ALU_OP.ADD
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
                (op_help === "b101".U) -> Mux(inst(30) === 1.U, ALU_OP.ASR, ALU_OP.LSR)))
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
        when(inst(30) === 1.U){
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

    // 分支取反位：funct3[0]=0 不取反(1)，=1 取反(0)；非分支默认“不取反”
    when(instr_type === INSTR_TYPE.B_TYPE){
        b_type := inst(12) === 0.U
    }.otherwise{
        b_type := true.B
    }

    // 访存控制：是否 load/store、宽度、扩展方式
    load := decode_en && (opcode === "b0000011".U)
    load_type := Mux(load, MuxCase(LS_OP.WORD, Seq(
        (op_help === "b000".U) -> LS_OP.BYTE,
        (op_help === "b001".U) -> LS_OP.HW,
        (op_help === "b010".U) -> LS_OP.WORD,
        (op_help === "b100".U) -> LS_OP.BYTE,
        (op_help === "b101".U) -> LS_OP.HW)), LS_OP.WORD)
    store := decode_en && (opcode === "b0100011".U)
    store_type := Mux(store, MuxCase(LS_OP.WORD, Seq(
        (op_help === "b000".U) -> LS_OP.BYTE,
        (op_help === "b001".U) -> LS_OP.HW,
        (op_help === "b010".U) -> LS_OP.WORD)), LS_OP.WORD)
    when(load && (op_help === "b100".U || op_help === "b101".U)){
        ls_ext := 1.B
    }.otherwise{
        ls_ext := 0.B
    }

    // SYSTEM：CSR 读改写 + ecall/ebreak/mret
    // [新改] funct3=000 的三条特殊指令：funct3/rs1/rd 必须为 0，再用 imm 区分，保证互斥
    sys_000 := (op_help === 0.U) && (inst(19,15) === 0.U) && (inst(11,7) === 0.U)
    when(decode_en && opcode === "b1110011".U){
        is_ecall  := sys_000 && (inst(31,20) === "b000000000000".U)
        is_ebreak := sys_000 && (inst(31,20) === "b000000000001".U)
        is_mret   := sys_000 && (inst(31,20) === "b001100000010".U)
        // 真正的 CSR 读改写只有这六种 funct3
        is_csr    := (op_help === "b001".U) || (op_help === "b010".U) || (op_help === "b011".U) ||
                     (op_help === "b101".U) || (op_help === "b110".U) || (op_help === "b111".U)
        csr_op := MuxCase(CSR_OP.CSRRW, Seq(
            (op_help === "b001".U) -> CSR_OP.CSRRW,
            (op_help === "b010".U) -> CSR_OP.CSRRS,
            (op_help === "b011".U) -> CSR_OP.CSRRC,
            (op_help === "b101".U) -> CSR_OP.CSRRWI,
            (op_help === "b110".U) -> CSR_OP.CSRRSI,
            (op_help === "b111".U) -> CSR_OP.CSRRCI))
        csr_addr := inst(31,20)
        // 只有立即数型（101/110/111）用 rs1 字段当 zimm
        csr_uimm := Mux(op_help(2) === 1.U, zero_ext(inst(19,15),32), 0.U)
    }.otherwise{
        is_csr := 0.B
        is_ecall := 0.B
        is_ebreak := 0.B
        is_mret := 0.B
        csr_op := CSR_OP.CSRRW
        csr_addr := 0.U
        csr_uimm := 0.U
    }

    // 跳转/分支类型（无条件跳转与条件分支分开，便于分支预测）
    is_jal := decode_en && (opcode === "b1101111".U)
    is_jalr := decode_en && (opcode === "b1100111".U)
    is_branch := decode_en && (opcode === "b1100011".U)

    // 读寄存器使能：哪些指令读 rs1 / rs2
    ren_1 := decode_en && (
        (opcode === "b1100111".U) || (opcode === "b0000011".U) || (opcode === "b0010011".U) ||
        (instr_type === INSTR_TYPE.B_TYPE) || (instr_type === INSTR_TYPE.S_TYPE) ||
        (instr_type === INSTR_TYPE.R_TYPE) ||
        (is_csr && (op_help(2) === 0.U)))          // [新改] 0.B -> 0.U
    ren_2 := decode_en && (
        (instr_type === INSTR_TYPE.B_TYPE) || (instr_type === INSTR_TYPE.S_TYPE) ||
        (instr_type === INSTR_TYPE.R_TYPE))

    // 架构寄存器组合读：地址通道发 rs1/rs2，数据通道恒 ready
    io.id_interface.read_1.addr.valid := ren_1
    io.id_interface.read_2.addr.valid := ren_2
    io.id_interface.read_1.addr.bits := rs1
    io.id_interface.read_2.addr.bits := rs2
    io.id_interface.read_1.data.ready := true.B     // [新改]
    io.id_interface.read_2.data.ready := true.B     // [新改]

    when(ren_1 && io.id_interface.read_1.data.fire){
        rs1_data := io.id_interface.read_1.data.bits
    }.otherwise{
        rs1_data := 0.U(32.W)
    }
    when(ren_2 && io.id_interface.read_2.data.fire){
        rs2_data := io.id_interface.read_2.data.bits
    }.otherwise{
        rs2_data := 0.U(32.W)
    }

    // [新改] 操作数选择：
    //   A 口：JAL/AUIPC 用 pc，其余用 rs1（LUI 不读 rs1，rs1_data 自然为 0）
    //   B 口：I/J/U/S 用立即数，R/B 用 rs2（S 的立即数用来算地址，rs2 另作 store_data）
    use_pc := (instr_type === INSTR_TYPE.J_TYPE) ||
              ((instr_type === INSTR_TYPE.U_TYPE) && (opcode === "b0010111".U))
    use_imm := ((instr_type === INSTR_TYPE.I_TYPE) && (opcode =/= "b1110011".U)) ||
               (instr_type === INSTR_TYPE.J_TYPE) ||
               (instr_type === INSTR_TYPE.U_TYPE) ||
               (instr_type === INSTR_TYPE.S_TYPE)
    io.op1 := Mux(use_pc, io.pc_i, rs1_data)
    io.op2 := Mux(use_imm, imm, rs2_data)

    // [新改] store 的数据单独送出；地址由 op1(rs1)+op2(imm) 在 EX 算
    io.store_data := rs2_data

    // [新改] CSR 写操作数：寄存器型取 rs1，立即数型取 zimm（0.U 补成 32 位）
    csr_wdata := Mux(is_csr, Mux(ren_1, rs1_data, csr_uimm), 0.U(32.W))

    // 写回 rd 使能：哪些指令会写架构寄存器（CSR 的写回值由 CSR 模块给）
    rd_wen := decode_en && (
        opcode === "b0110011".U || opcode === "b0010011".U || opcode === "b0000011".U ||
        opcode === "b0110111".U || opcode === "b0010111".U ||
        opcode === "b1101111".U || opcode === "b1100111".U ||
        is_csr)

    // 输出
    io.alu_op := alu_op
    io.rd := rd_idx
    io.rd_wen := rd_wen
    io.imm := imm
    io.b_type := b_type
    io.is_branch := is_branch
    io.is_jal := is_jal
    io.is_jalr := is_jalr
    io.is_ecall := is_ecall
    io.is_ebreak := is_ebreak
    io.is_mret := is_mret
    io.is_csr := is_csr
    io.csr_addr := csr_addr
    io.csr_op := csr_op
    io.csr_wdata := csr_wdata
    io.load := load
    io.load_type := load_type
    io.store := store
    io.store_type := store_type
    io.ls_ext := ls_ext
    // [新改] 指令 PC 直通
    io.pc := io.pc_i
    // [新改] CSR 读改写特殊情况
    @@when(is_csr){
        when(csr_op === CSR_OP.CSRRW||csr_op === CSR_OP.CSRRWI){
            csr_type := Mux(rd_idx === 0.U, CSR_TYPE.W, CSR_TYPE.RW)
        }.elsewhen(csr_op === CSR_OP.CSRRS||csr_op === CSR_OP.CSRRSI){
            csr_type := Mux(csr_wdata === 0.U, CSR_TYPE.R, CSR_TYPE.RW)
        }.elsewhen(csr_op === CSR_OP.CSRRC||csr_op === CSR_OP.CSRRCI){
            csr_type := Mux(csr_wdata === 0.U, CSR_TYPE.R, CSR_TYPE.RW)
        }
    }.otherwise{
        csr_type := CSR_TYPE.R
    }
    io.csr_type := csr_type
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 