package cpu

import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import chisel3.simulator.HasSimulator
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class IFTest extends AnyFlatSpec with Matchers with ChiselSim {

  implicit val sim: HasSimulator = HasSimulator.simulators.verilator(
    verilatorSettings = svsim.verilator.Backend.CompilationSettings(
      traceStyle = Some(
        svsim.verilator.Backend.CompilationSettings.TraceStyle(
          kind = svsim.verilator.Backend.CompilationSettings.TraceKind.Vcd
        )
      )
    )
  )

  private val NOP     = 0x00000013
  private val FENCE_I = 0x0000100F

  private var dut: IF = _

  private def poke_jump(jump: Boolean, next_pc: Int): Unit = {
    dut.io.jump.poke(jump.B)
    dut.io.next_pc.poke(next_pc.U(32.W))
  }
  // [新改] flush：EX 的纠正重定向（冲刷 IF 并跳转）
  private def poke_flush(flush: Boolean, next_pc: Int): Unit = {
    dut.io.flush.poke(flush.B)
    dut.io.next_pc.poke(next_pc.U(32.W))
  }
  private def poke_stall(stall_in: Boolean): Unit = {
    dut.io.stall_in.poke(stall_in.B)
  }
  private def I_Cache_answer_addr(addr_ready: Boolean): Unit = {
    dut.io.if_interface.read.addr.ready.poke(addr_ready.B)
  }
  private def I_Cache_answer_data(data: Int, valid: Boolean): Unit = {
    dut.io.if_interface.read.data.bits.poke(data.U(32.W))
    dut.io.if_interface.read.data.valid.poke(valid.B)
  }
  private def I_Cache_answer_comb(addr_ready: Boolean): Unit = {
    val addr_valid = dut.io.if_interface.read.addr.valid.peekBoolean()
    val addr_bits  = dut.io.if_interface.read.addr.bits.peek().litValue.toInt
    I_Cache_answer_data(addr_bits, addr_valid && addr_ready)
    I_Cache_answer_addr(addr_ready)
  }
  // 新增：按地址表返回指令的组合 memory（未定义地址当 NOP）
  private def I_Cache_answer_comb_mem(mem: Map[Int, Int], addr_ready: Boolean): Unit = {
    val addr_valid = dut.io.if_interface.read.addr.valid.peekBoolean()
    val addr_bits  = dut.io.if_interface.read.addr.bits.peek().litValue.toInt
    I_Cache_answer_data(mem.getOrElse(addr_bits, NOP), addr_valid && addr_ready)
    I_Cache_answer_addr(addr_ready)
  }
  // 新增：FENCE.I 握手信号
  private def poke_pipe_drained(v: Boolean): Unit   = { dut.io.pipe_drained.poke(v.B) }
  private def poke_invalidate_done(v: Boolean): Unit = { dut.io.icache_invalidate_done.poke(v.B) }

  private def runIF(waves: Boolean = true)(body: => Unit): Unit = {
    simulate(new IF) { d =>
      dut = d
      if (waves) enableWaves()
      poke_jump(false, 0)
      dut.io.flush.poke(false.B)
      poke_stall(false)
      I_Cache_answer_addr(true)
      I_Cache_answer_data(0, false)
      // 新增：FENCE.I 相关输入的默认值
      poke_pipe_drained(false)
      poke_invalidate_done(false)
      dut.reset.poke(true)
      dut.clock.step(4)
      dut.reset.poke(false)
      body
    }
  }

  "IF" should "取指测试" in runIF() {
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(0.U)
    dut.io.inst_pc.expect(0.U)
    dut.clock.step(1)

    I_Cache_answer_data(0x13, true)
    dut.io.inst_out.expect(0x13.U)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.stall_out.expect(false.B)
    dut.clock.step(1)

    I_Cache_answer_data(0, false)
    dut.io.if_interface.read.addr.bits.expect(4.U)
  }

  "IF" should "same-cycle fire - sequential fetch" in runIF() {
    for (pc <- Seq(0, 4, 8, 12)) {
      I_Cache_answer_comb(addr_ready = true)
      dut.io.if_interface.read.addr.valid.expect(true.B)
      dut.io.if_interface.read.addr.bits.expect(pc.U(32.W))
      dut.io.inst_pc.expect(pc.U(32.W))
      dut.io.inst_valid_o.expect(true.B)
      dut.io.inst_out.expect(pc.U(32.W))
      dut.clock.step(1)
    }
  }

  "IF" should "same-cycle fire - addr.ready low blocks both" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0.U)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)

    I_Cache_answer_comb(false)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)

    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_out.expect(4.U)
    dut.io.inst_valid_o.expect(true.B)
    dut.clock.step(1)

    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(8.U)
    dut.io.inst_out.expect(8.U)
  }

  "IF" should "same-cycle fire - stall buffers the instruction once" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)

    I_Cache_answer_comb(true)
    poke_stall(true)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(4.U)
    dut.clock.step(1)

    poke_stall(false)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.valid.expect(false.B)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(4.U)
    dut.clock.step(1)

    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(8.U)
    dut.io.inst_out.expect(8.U)
  }

  "IF" should "same-cycle fire - flush discards the fetched instruction" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)
    poke_flush(true, 0x100)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)
    poke_flush(false, 0)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(0x100.U)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x104.U)
    dut.io.inst_out.expect(0x104.U)
  }
  "IF" should "same-cycle fire - flush while addr.ready low holds old address" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)
    poke_flush(true, 0x100)
    I_Cache_answer_comb(false)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)
    poke_flush(false, 0)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(0x100.U)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x104.U)
    dut.io.inst_out.expect(0x104.U)
  }
  "IF" should "properly fetch instructions when I-Cache is stalled and when flush is asserted" in runIF() {
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(0.U)
    I_Cache_answer_addr(false)
    dut.clock.step(10)
    I_Cache_answer_data(0x00,true)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(0x00.U)
    dut.io.if_interface.read.addr.bits.expect(0.U)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(0x04.U)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.clock.step(1)
    I_Cache_answer_addr(true)
    I_Cache_answer_data(0x08,false)
    dut.clock.step(1)
    I_Cache_answer_addr(false)
    dut.clock.step(10)
    poke_flush(true, 0x100)
    I_Cache_answer_data(0x08,true)
    I_Cache_answer_addr(true)
    dut.clock.step(1)
    poke_flush(false, 0x100)
    I_Cache_answer_comb(true)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.clock.step(1)
    poke_stall(true)
    dut.clock.step(10)
  }

  // FENCE.I 用例
  "IF" should "fence.i - stops fetch, emits NOP, invalidates after drain" in runIF() {
    val mem = Map(0 -> NOP, 4 -> NOP, 8 -> FENCE_I, 12 -> NOP, 16 -> NOP)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_pc.expect(0.U)
    dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_pc.expect(4.U)
    dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_out.expect(NOP.U(32.W))
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_pc.expect(8.U)
    dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.valid.expect(false.B)
    dut.io.inst_out.expect(NOP.U(32.W))
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_pc.expect(8.U)
    dut.io.icache_invalidate.expect(false.B)
    dut.clock.step(1)
    poke_pipe_drained(true)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.icache_invalidate.expect(false.B)
    dut.clock.step(1)
    dut.io.icache_invalidate.expect(true.B)
    poke_pipe_drained(false)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.valid.expect(false.B)
    dut.io.inst_pc.expect(8.U)
    dut.clock.step(1)
    dut.io.icache_invalidate.expect(true.B)
    poke_invalidate_done(true)
    I_Cache_answer_comb_mem(mem, true)
    dut.clock.step(1)
    poke_invalidate_done(false)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(12.U)
    dut.io.inst_pc.expect(12.U)
    dut.io.inst_out.expect(NOP.U(32.W))
    dut.io.icache_invalidate.expect(false.B)
  }

  "IF" should "fence.i - no invalidate before pipeline drains" in runIF() {
    val mem = Map(0 -> NOP, 4 -> NOP, 8 -> FENCE_I)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    for (_ <- 0 until 5) {
      I_Cache_answer_comb_mem(mem, true)
      dut.io.icache_invalidate.expect(false.B)
      dut.io.inst_valid_o.expect(true.B)
      dut.clock.step(1)
    }
    poke_pipe_drained(true)
    I_Cache_answer_comb_mem(mem, true)
    dut.clock.step(1)
    dut.io.icache_invalidate.expect(true.B)
  }
  "IF" should "fence.i - flush during fence cancels invalidation" in runIF() {
    val mem = Map(0 -> NOP, 4 -> NOP, 8 -> FENCE_I)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true); dut.clock.step(1)
    poke_pipe_drained(true)
    poke_flush(true, 0x100)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_valid_o.expect(false.B)
    dut.io.icache_invalidate.expect(false.B)
    dut.clock.step(1)
    poke_flush(false, 0)
    poke_pipe_drained(false)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)
    dut.io.icache_invalidate.expect(false.B)
    dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.bits.expect(0x104.U)
    dut.io.icache_invalidate.expect(false.B)
  }

  // [新改] jump 现在是“预测跳转”：当前指令仍然有效，只把下一次取指的地址改成 next_pc
  "IF" should "prediction jump keeps the instruction and redirects PC after take" in runIF() {
    val mem = Map(0 -> NOP, 4 -> NOP, 0x100 -> NOP)
    dut.io.jump.poke(true.B)
    dut.io.next_pc.poke(0x100.U)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_valid_o.expect(true.B)      // 没有被杀掉
    dut.io.inst_out.expect(NOP.U(32.W))
    dut.io.inst_pc.expect(0.U)
    dut.clock.step(1)
    dut.io.jump.poke(false.B)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)   // 下一次取指已经去 next_pc
    dut.io.inst_pc.expect(0x100.U)
  }
  // [新改] 停顿时预测跳转不能改 PC（inst_pc 必须还指着当前指令）
  "IF" should "prediction jump waits for inst_take when stalled" in runIF() {
    val mem = Map(0 -> NOP, 4 -> NOP, 0x100 -> NOP)
    poke_stall(true)
    dut.io.jump.poke(true.B)
    dut.io.next_pc.poke(0x100.U)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_pc.expect(0.U)
    dut.clock.step(1)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.valid.expect(false.B)  // 指令被缓冲，还没取走
    dut.io.inst_pc.expect(0.U)                            // PC 没变
    poke_stall(false)
    I_Cache_answer_comb_mem(mem, true)
    dut.clock.step(1)
    dut.io.jump.poke(false.B)
    I_Cache_answer_comb_mem(mem, true)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)    // 取走后才跳
  }
}
