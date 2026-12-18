package cpu

import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import chisel3.simulator.HasSimulator
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

// ============ ALU ============
class ALUTest extends AnyFlatSpec with Matchers with ChiselSim {
  implicit val sim: HasSimulator = HasSimulator.simulators.verilator()

  "ALU" should "compute arithmetic/logic/compare results and branch/jump outputs" in {
    simulate(new ALU) { d =>
      d.io.flush.poke(false.B)
      d.io.is_branch.poke(false.B)
      d.io.is_jal.poke(false.B)
      d.io.is_jalr.poke(false.B)
      d.io.b_type.poke(false.B)
      d.io.imm.poke(0.U(32.W))
      d.io.pc_i.poke(0x1000.U(32.W))
      d.io.op1.poke(0.U(32.W))
      d.io.op2.poke(0.U(32.W))
      d.io.alu_op.poke(ALU_OP.ADD)

      // --- 算术/逻辑 ---
      d.io.alu_op.poke(ALU_OP.ADD); d.io.op1.poke(5.U(32.W)); d.io.op2.poke(7.U(32.W))
      d.io.rd_data.expect(12.U(32.W))
      d.io.alu_op.poke(ALU_OP.SUB); d.io.op1.poke(5.U(32.W)); d.io.op2.poke(7.U(32.W))
      d.io.rd_data.expect("hFFFFFFFE".U(32.W))
      d.io.alu_op.poke(ALU_OP.AND); d.io.op1.poke(0xF0F0.U(32.W)); d.io.op2.poke(0x0FF0.U(32.W))
      d.io.rd_data.expect(0x00F0.U(32.W))
      d.io.alu_op.poke(ALU_OP.OR); d.io.op1.poke(0xF0F0.U(32.W)); d.io.op2.poke(0x0FF0.U(32.W))
      d.io.rd_data.expect(0xFFF0.U(32.W))
      d.io.alu_op.poke(ALU_OP.XOR); d.io.op1.poke(0xF0F0.U(32.W)); d.io.op2.poke(0x0FF0.U(32.W))
      d.io.rd_data.expect(0xFF00.U(32.W))

      // --- 移位：移位量只取低 5 位 ---
      d.io.alu_op.poke(ALU_OP.LSL); d.io.op1.poke(1.U(32.W)); d.io.op2.poke("hFFFFFFE3".U(32.W))
      d.io.rd_data.expect(8.U(32.W))
      d.io.alu_op.poke(ALU_OP.LSR); d.io.op1.poke("h80000000".U(32.W)); d.io.op2.poke(35.U(32.W))
      d.io.rd_data.expect(0x10000000.U(32.W))
      d.io.alu_op.poke(ALU_OP.ASR); d.io.op1.poke("h80000000".U(32.W)); d.io.op2.poke(35.U(32.W))
      d.io.rd_data.expect("hF0000000".U(32.W))

      // --- 比较：0/1 的 32 位结果 ---
      d.io.alu_op.poke(ALU_OP.EQ); d.io.op1.poke(5.U(32.W)); d.io.op2.poke(5.U(32.W))
      d.io.rd_data.expect(1.U(32.W))
      d.io.op2.poke(6.U(32.W))
      d.io.rd_data.expect(0.U(32.W))
      d.io.alu_op.poke(ALU_OP.SLT); d.io.op1.poke("hFFFFFFFF".U(32.W)); d.io.op2.poke(0.U(32.W))
      d.io.rd_data.expect(1.U(32.W))
      d.io.op1.poke(0.U(32.W)); d.io.op2.poke("hFFFFFFFF".U(32.W))
      d.io.rd_data.expect(0.U(32.W))
      d.io.alu_op.poke(ALU_OP.SLTU); d.io.op1.poke("hFFFFFFFF".U(32.W)); d.io.op2.poke(1.U(32.W))
      d.io.rd_data.expect(0.U(32.W))
      d.io.op1.poke(1.U(32.W)); d.io.op2.poke("hFFFFFFFF".U(32.W))
      d.io.rd_data.expect(1.U(32.W))
      d.io.alu_op.poke(ALU_OP.PASS); d.io.op1.poke(0x1234.U(32.W))
      d.io.rd_data.expect(0x1234.U(32.W))

      // --- 条件分支：b_type=取反位（funct3[0]） ---
      d.io.is_branch.poke(true.B)
      d.io.imm.poke(0x20.U(32.W))
      d.io.b_type.poke(false.B)
      d.io.alu_op.poke(ALU_OP.EQ); d.io.op1.poke(5.U(32.W)); d.io.op2.poke(5.U(32.W))
      d.io.is_jump.expect(true.B)
      d.io.jump_addr.expect(0x1020.U(32.W))
      d.io.rd_data.expect(0.U(32.W))
      d.io.b_type.poke(true.B)
      d.io.is_jump.expect(false.B)
      d.io.jump_addr.expect(0x1004.U(32.W))
      d.io.b_type.poke(false.B)
      d.io.alu_op.poke(ALU_OP.SLT); d.io.op1.poke("hFFFFFFFF".U(32.W)); d.io.op2.poke(0.U(32.W))
      d.io.is_jump.expect(true.B)
      d.io.jump_addr.expect(0x1020.U(32.W))
      d.io.b_type.poke(true.B)
      d.io.is_jump.expect(false.B)
      d.io.jump_addr.expect(0x1004.U(32.W))
      d.io.b_type.poke(false.B)
      d.io.alu_op.poke(ALU_OP.SLTU); d.io.op1.poke("hFFFFFFFF".U(32.W)); d.io.op2.poke(1.U(32.W))
      d.io.is_jump.expect(false.B)
      d.io.jump_addr.expect(0x1004.U(32.W))
      d.io.is_branch.poke(false.B)

      // --- JAL / JALR ---
      d.io.is_jal.poke(true.B)
      d.io.alu_op.poke(ALU_OP.ADD); d.io.op1.poke(0x1000.U(32.W)); d.io.op2.poke(0x40.U(32.W))
      d.io.imm.poke(0x40.U(32.W))     // jump_addr = pc + imm，JAL 的 imm 必须和 op2 一致
      d.io.is_jump.expect(true.B)
      d.io.jump_addr.expect(0x1040.U(32.W))
      d.io.rd_data.expect(0x1004.U(32.W))
      d.io.is_jal.poke(false.B)

      d.io.is_jalr.poke(true.B)
      d.io.op1.poke(0x2001.U(32.W)); d.io.op2.poke(0x10.U(32.W))
      d.io.is_jump.expect(true.B)
      d.io.jump_addr.expect(0x2010.U(32.W))
      d.io.rd_data.expect(0x1004.U(32.W))
      d.io.is_jalr.poke(false.B)

      // --- 普通指令 ---
      d.io.alu_op.poke(ALU_OP.ADD); d.io.op1.poke(1.U(32.W)); d.io.op2.poke(2.U(32.W))
      d.io.is_jump.expect(false.B)
      d.io.jump_addr.expect(0x1004.U(32.W))
      d.io.rd_data.expect(3.U(32.W))

      // --- flush：rd_data 清 0 ---
      d.io.flush.poke(true.B)
      d.io.rd_data.expect(0.U(32.W))
      d.io.flush.poke(false.B)
      d.io.rd_data.expect(3.U(32.W))
    }
  }
}

// ============ forward ============
class ForwardTest extends AnyFlatSpec with Matchers with ChiselSim {
  implicit val sim: HasSimulator = HasSimulator.simulators.verilator()

  "forward" should "select EX, MEM, or regfile data and never forward x0" in {
    simulate(new forward) { d =>
      d.io.id_interface.read_1.addr.valid.poke(true.B)
      d.io.id_interface.read_2.addr.valid.poke(true.B)
      d.io.id_interface.read_1.addr.bits.poke(5.U(5.W))
      d.io.id_interface.read_2.addr.bits.poke(6.U(5.W))
      d.io.reg_interface.read_1.addr.ready.poke(true.B)
      d.io.reg_interface.read_2.addr.ready.poke(true.B)
      d.io.reg_interface.read_1.data.valid.poke(true.B)
      d.io.reg_interface.read_2.data.valid.poke(true.B)
      d.io.reg_interface.read_1.data.bits.poke("hAAAA0001".U(32.W))
      d.io.reg_interface.read_2.data.bits.poke("hAAAA0002".U(32.W))
      d.io.rd_ex.poke(7.U(5.W))
      d.io.rd_mem.poke(8.U(5.W))
      d.io.rd_data_ex.poke("hDEAD0001".U(32.W))
      d.io.rd_data_mem.poke("hDEAD0002".U(32.W))

      // 无命中 → regfile 数据
      d.io.id_interface.read_1.data.bits.expect("hAAAA0001".U(32.W))
      d.io.id_interface.read_2.data.bits.expect("hAAAA0002".U(32.W))
      d.io.reg_interface.read_1.addr.valid.expect(true.B)
      d.io.reg_interface.read_1.addr.bits.expect(5.U(5.W))
      d.io.id_interface.read_1.data.valid.expect(true.B)

      // EX 命中（rs1=5 == rd_ex）
      d.io.rd_ex.poke(5.U(5.W))
      d.io.id_interface.read_1.data.bits.expect("hDEAD0001".U(32.W))
      d.io.id_interface.read_2.data.bits.expect("hAAAA0002".U(32.W))
      d.io.reg_interface.read_1.addr.valid.expect(false.B)
      d.io.reg_interface.read_1.data.ready.expect(false.B)

      // MEM 命中（rs2=6 == rd_mem）
      d.io.rd_ex.poke(7.U(5.W))
      d.io.rd_mem.poke(6.U(5.W))
      d.io.id_interface.read_2.data.bits.expect("hDEAD0002".U(32.W))
      d.io.id_interface.read_1.data.bits.expect("hAAAA0001".U(32.W))

      // EX 优先于 MEM
      d.io.rd_ex.poke(5.U(5.W))
      d.io.rd_mem.poke(5.U(5.W))
      d.io.id_interface.read_1.data.bits.expect("hDEAD0001".U(32.W))

      // x0：rs=0 不转发（即使 rd_ex=0）
      d.io.id_interface.read_1.addr.bits.poke(0.U(5.W))
      d.io.rd_ex.poke(0.U(5.W))
      d.io.rd_mem.poke(0.U(5.W))
      d.io.id_interface.read_1.data.bits.expect("hAAAA0001".U(32.W))
      d.io.reg_interface.read_1.addr.valid.expect(true.B)

      // addr.valid=0 → 不命中
      d.io.id_interface.read_1.addr.bits.poke(5.U(5.W))
      d.io.rd_ex.poke(5.U(5.W))
      d.io.id_interface.read_1.addr.valid.poke(false.B)
      d.io.id_interface.read_1.data.bits.expect("hAAAA0001".U(32.W))
      d.io.id_interface.read_1.addr.valid.poke(true.B)
    }
  }
}

// ============ MEM ============
class MEMTest extends AnyFlatSpec with Matchers with ChiselSim {
  implicit val sim: HasSimulator = HasSimulator.simulators.verilator()

  "MEM" should "do load(extension)/store/rd writeback handshakes" in {
    simulate(new MEM) { d =>
      // 默认全 0
      d.io.store.poke(false.B)
      d.io.load.poke(false.B)
      d.io.store_data.poke(0.U(32.W))
      d.io.rd_wen.poke(false.B)
      d.io.rd_addr.poke(0.U(5.W))
      d.io.rd_data.poke(0.U(32.W))
      d.io.ls_ext.poke(false.B)
      d.io.load_type.poke(LS_OP.WORD)
      d.io.store_type.poke(LS_OP.WORD)
      d.io.mem_interface.read_out.addr.ready.poke(false.B)
      d.io.mem_interface.read_out.data.valid.poke(false.B)
      d.io.mem_interface.read_out.data.bits.poke(0.U(32.W))
      d.io.mem_interface.write_out.addr.ready.poke(false.B)
      d.io.mem_interface.write_out.data.ready.poke(false.B)
      d.io.mem_interface.write_reg.addr.ready.poke(false.B)
      d.io.mem_interface.write_reg.data.ready.poke(false.B)

      d.reset.poke(true.B); d.clock.step(4); d.reset.poke(false.B)

      // idle
      d.io.stall.expect(false.B)

      // ---------- load: LB（有符号） ----------
      d.io.load.poke(true.B)
      d.io.rd_wen.poke(true.B)
      d.io.rd_addr.poke(5.U(5.W))
      d.io.rd_data.poke(0x100.U(32.W))      // 地址
      d.io.load_type.poke(LS_OP.BYTE)
      d.io.ls_ext.poke(false.B)

      d.io.mem_interface.read_out.addr.valid.expect(true.B)
      d.io.mem_interface.read_out.addr.bits.expect(0x100.U(32.W))
      d.io.mem_interface.read_out.data.ready.expect(false.B)
      d.io.stall.expect(true.B)

      // addr.ready → addr fire
      d.io.mem_interface.read_out.addr.ready.poke(true.B)
      d.clock.step(1)
      d.io.mem_interface.read_out.addr.valid.expect(false.B)
      d.io.mem_interface.read_out.data.ready.expect(true.B)
      d.io.stall.expect(true.B)

      // data 回来：0x80
      d.io.mem_interface.read_out.data.valid.poke(true.B)
      d.io.mem_interface.read_out.data.bits.poke(0x80.U(32.W))
      d.clock.step(1)
      d.io.mem_interface.read_out.data.valid.poke(false.B)

      d.io.mem_interface.write_reg.addr.valid.expect(true.B)
      d.io.mem_interface.write_reg.data.valid.expect(true.B)
      d.io.mem_interface.write_reg.addr.bits.expect(5.U(5.W))
      d.io.mem_interface.write_reg.data.bits.expect("hFFFFFF80".U(32.W))
      d.io.rd_data_o.expect("hFFFFFF80".U(32.W))
      d.io.stall.expect(true.B)

      // ls_ext=1 → LBU 零扩展
      d.io.ls_ext.poke(true.B)
      d.io.rd_data_o.expect(0x80.U(32.W))
      d.io.mem_interface.write_reg.data.bits.expect(0x80.U(32.W))

      // rd 写回握手
      d.io.mem_interface.write_reg.addr.ready.poke(true.B)
      d.io.mem_interface.write_reg.data.ready.poke(true.B)
      d.io.stall.expect(false.B)
      d.clock.step(1)

      // 收尾
      d.io.load.poke(false.B)
      d.io.rd_wen.poke(false.B)
      d.io.mem_interface.write_reg.addr.ready.poke(false.B)
      d.io.mem_interface.write_reg.data.ready.poke(false.B)
      d.io.mem_interface.read_out.addr.ready.poke(false.B)
      d.io.stall.expect(false.B)

      // ---------- store: SW ----------
      d.io.store.poke(true.B)
      d.io.store_data.poke("hA5A5A5A5".U(32.W))
      d.io.rd_data.poke(0x200.U(32.W))
      d.io.store_type.poke(LS_OP.WORD)
      d.io.rd_wen.poke(false.B)
      d.io.load.poke(false.B)

      d.io.mem_interface.write_out.addr.valid.expect(true.B)
      d.io.mem_interface.write_out.addr.bits.expect(0x200.U(32.W))
      d.io.mem_interface.write_out.data.valid.expect(true.B)
      d.io.mem_interface.write_out.data.bits.expect("hA5A5A5A5".U(32.W))
      d.io.stall.expect(true.B)

      d.io.mem_interface.write_out.addr.ready.poke(true.B)
      d.clock.step(1)
      d.io.mem_interface.write_out.addr.valid.expect(false.B)
      d.io.mem_interface.write_out.data.valid.expect(true.B)
      d.io.stall.expect(true.B)

      d.io.mem_interface.write_out.data.ready.poke(true.B)
      d.io.stall.expect(false.B)        // 本拍 data fire → wr_done
      d.clock.step(1)

      d.io.store.poke(false.B)
      d.io.mem_interface.write_out.addr.ready.poke(false.B)
      d.io.mem_interface.write_out.data.ready.poke(false.B)
      d.io.stall.expect(false.B)

      // ---------- 普通 rd 写回（ALU 结果） ----------
      d.io.rd_wen.poke(true.B)
      d.io.rd_addr.poke(3.U(5.W))
      d.io.rd_data.poke(0x77.U(32.W))
      d.io.mem_interface.write_reg.addr.valid.expect(true.B)
      d.io.mem_interface.write_reg.addr.bits.expect(3.U(5.W))
      d.io.mem_interface.write_reg.data.bits.expect(0x77.U(32.W))
      d.io.stall.expect(true.B)

      d.io.mem_interface.write_reg.addr.ready.poke(true.B)
      d.io.mem_interface.write_reg.data.ready.poke(true.B)
      d.io.stall.expect(false.B)
      d.clock.step(1)
      d.io.rd_wen.poke(false.B)
      d.io.mem_interface.write_reg.addr.ready.poke(false.B)
      d.io.mem_interface.write_reg.data.ready.poke(false.B)
      d.io.stall.expect(false.B)
    }
  }
}

// ============ pipeline registers ============
class PipelineRegTest extends AnyFlatSpec with Matchers with ChiselSim {
  implicit val sim: HasSimulator = HasSimulator.simulators.verilator()

  "ID_EX" should "register decode fields with stall/flush" in {
    simulate(new ID_EX) { d =>
      d.io.in.alu_op.poke(ALU_OP.ADD)
      d.io.in.op1.poke(0.U(32.W))
      d.io.in.op2.poke(0.U(32.W))
      d.io.in.rd.poke(0.U(5.W))
      d.io.in.rd_wen.poke(false.B)
      d.io.in.imm.poke(0.U(32.W))
      d.io.in.store_data.poke(0.U(32.W))
      d.io.in.b_type.poke(false.B)
      d.io.in.is_branch.poke(false.B)
      d.io.in.is_jal.poke(false.B)
      d.io.in.is_jalr.poke(false.B)
      d.io.in.is_ecall.poke(false.B)
      d.io.in.is_ebreak.poke(false.B)
      d.io.in.is_mret.poke(false.B)
      d.io.in.is_csr.poke(false.B)
      d.io.in.csr_addr.poke(0.U(12.W))
      d.io.in.csr_op.poke(CSR_OP.CSRRW)
      d.io.in.csr_wdata.poke(0.U(32.W))
      d.io.in.load.poke(false.B)
      d.io.in.load_type.poke(LS_OP.WORD)
      d.io.in.store.poke(false.B)
      d.io.in.store_type.poke(LS_OP.WORD)
      d.io.in.ls_ext.poke(false.B)
      d.io.in.pc.poke(0.U(32.W))
      d.io.in.pred_taken.poke(false.B)
      d.io.in.pred_next_pc.poke(0.U(32.W))
      d.io.in.is_b.poke(false.B)
      d.io.in_valid.poke(false.B)
      d.io.stall.poke(false.B)
      d.io.flush.poke(false.B)
      d.reset.poke(true.B); d.clock.step(2); d.reset.poke(false.B)
      d.io.out_valid.expect(false.B)

      d.io.in.alu_op.poke(ALU_OP.ADD)
      d.io.in.op1.poke(0x11.U(32.W))
      d.io.in.op2.poke(0x22.U(32.W))
      d.io.in.rd.poke(3.U(5.W))
      d.io.in.rd_wen.poke(true.B)
      d.io.in.imm.poke(0x44.U(32.W))
      d.io.in.store_data.poke(0x55.U(32.W))
      d.io.in.is_jal.poke(true.B)
      d.io.in.pc.poke(0x1000.U(32.W))
      d.io.in.pred_next_pc.poke(0x1004.U(32.W))
      d.io.in_valid.poke(true.B)
      d.clock.step(1)
      d.io.out_valid.expect(true.B)
      d.io.out.op1.expect(0x11.U(32.W))
      d.io.out.op2.expect(0x22.U(32.W))
      d.io.out.rd.expect(3.U(5.W))
      d.io.out.rd_wen.expect(true.B)
      d.io.out.imm.expect(0x44.U(32.W))
      d.io.out.store_data.expect(0x55.U(32.W))
      d.io.out.is_jal.expect(true.B)
      d.io.out.pc.expect(0x1000.U(32.W))
      d.io.out.pred_next_pc.expect(0x1004.U(32.W))
      d.io.out.alu_op.peek().litValue should be (ALU_OP.ADD.litValue)

      // stall 保持
      d.io.in.pc.poke(0x9000.U(32.W))
      d.io.in_valid.poke(false.B)
      d.io.stall.poke(true.B)
      d.clock.step(1)
      d.io.out_valid.expect(true.B)
      d.io.out.pc.expect(0x1000.U(32.W))
      // flush 清 valid
      d.io.flush.poke(true.B)
      d.clock.step(1)
      d.io.out_valid.expect(false.B)
    }
  }

  "EX_MEM" should "register EX results with stall/flush" in {
    simulate(new EX_MEM) { d =>
      d.io.in.rd_data.poke(0.U(32.W))
      d.io.in.rd.poke(0.U(5.W))
      d.io.in.rd_wen.poke(false.B)
      d.io.in.store_data.poke(0.U(32.W))
      d.io.in.load.poke(false.B)
      d.io.in.load_type.poke(LS_OP.WORD)
      d.io.in.store.poke(false.B)
      d.io.in.store_type.poke(LS_OP.WORD)
      d.io.in.ls_ext.poke(false.B)
      d.io.in.pc.poke(0.U(32.W))
      d.io.in_valid.poke(false.B)
      d.io.stall.poke(false.B)
      d.io.flush.poke(false.B)
      d.reset.poke(true.B); d.clock.step(2); d.reset.poke(false.B)
      d.io.out_valid.expect(false.B)

      d.io.in.rd_data.poke(0x1234.U(32.W))
      d.io.in.rd.poke(4.U(5.W))
      d.io.in.rd_wen.poke(true.B)
      d.io.in.store_data.poke(0x5678.U(32.W))
      d.io.in.load.poke(true.B)
      d.io.in.load_type.poke(LS_OP.HW)
      d.io.in.ls_ext.poke(true.B)
      d.io.in.pc.poke(0x2000.U(32.W))
      d.io.in_valid.poke(true.B)
      d.clock.step(1)
      d.io.out_valid.expect(true.B)
      d.io.out.rd_data.expect(0x1234.U(32.W))
      d.io.out.rd.expect(4.U(5.W))
      d.io.out.rd_wen.expect(true.B)
      d.io.out.store_data.expect(0x5678.U(32.W))
      d.io.out.load.expect(true.B)
      d.io.out.ls_ext.expect(true.B)
      d.io.out.pc.expect(0x2000.U(32.W))

      d.io.stall.poke(true.B)
      d.io.in.rd_data.poke(0x9999.U(32.W))
      d.clock.step(1)
      d.io.out.rd_data.expect(0x1234.U(32.W))
      d.io.out_valid.expect(true.B)
      d.io.flush.poke(true.B)
      d.clock.step(1)
      d.io.out_valid.expect(false.B)
    }
  }
}