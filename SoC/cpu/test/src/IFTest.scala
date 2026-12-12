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

  private var dut: IF = _

  private def poke_jump(jump: Boolean, next_pc: Int): Unit = {
    dut.io.jump.poke(jump.B)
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

  private def runIF(waves: Boolean = true)(body: => Unit): Unit = {
    simulate(new IF) { d =>
      dut = d
      if (waves) enableWaves()
      poke_jump(false, 0)
      poke_stall(false)
      I_Cache_answer_addr(true)
      I_Cache_answer_data(0, false)
      dut.reset.poke(true)
      dut.clock.step(4)
      dut.reset.poke(false)
      body
    }
  }

  "IF" should "取指测试" in runIF() {
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(0.U)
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

  "IF" should "same-cycle fire - jump discards the fetched instruction" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)
    poke_jump(true, 0x100)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)
    poke_jump(false, 0)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x100.U)
    dut.io.inst_valid_o.expect(true.B)
    dut.io.inst_out.expect(0x100.U)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.io.if_interface.read.addr.bits.expect(0x104.U)
    dut.io.inst_out.expect(0x104.U)
  }
  "IF" should "same-cycle fire - jump while addr.ready low holds old address" in runIF() {
    I_Cache_answer_comb(true)
    dut.io.inst_out.expect(0.U)
    dut.clock.step(1)
    poke_jump(true, 0x100)
    I_Cache_answer_comb(false)
    dut.io.if_interface.read.addr.valid.expect(true.B)
    dut.io.if_interface.read.addr.bits.expect(4.U)
    dut.io.inst_valid_o.expect(false.B)
    dut.clock.step(1)
    poke_jump(false, 0)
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
  "IF" should "properly fetch instructions when I-Cache is stalled and when jump is asserted" in runIF() {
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
    poke_jump(true, 0x100)
    I_Cache_answer_data(0x08,true)
    I_Cache_answer_addr(true)
    dut.clock.step(1)
    poke_jump(false, 0x100)
    I_Cache_answer_comb(true)
    dut.clock.step(1)
    I_Cache_answer_comb(true)
    dut.clock.step(1)
    poke_stall(true)
    dut.clock.step(10)
  }
}
