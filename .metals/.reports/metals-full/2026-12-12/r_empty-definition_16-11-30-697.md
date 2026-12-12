error id: file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala:
file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/verilatorSettings.
	 -chisel3/verilatorSettings#
	 -chisel3/verilatorSettings().
	 -org/scalatest/matchers/should/Matchers.verilatorSettings.
	 -org/scalatest/matchers/should/Matchers.verilatorSettings#
	 -org/scalatest/matchers/should/Matchers.verilatorSettings().
	 -verilatorSettings.
	 -verilatorSettings#
	 -verilatorSettings().
	 -scala/Predef.verilatorSettings.
	 -scala/Predef.verilatorSettings#
	 -scala/Predef.verilatorSettings().
offset: 357
uri: file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala
text:
```scala
package cpu

import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import chisel3.simulator.HasSimulator
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers._

class IFTest extends AnyFlatSpec with Matchers with ChiselSim {

  implicit val sim: HasSimulator = HasSimulator.simulators.verilator(
    verilatorSetti@@ngs = svsim.verilator.Backend.CompilationSettings(
      traceStyle = Some(
        svsim.verilator.Backend.CompilationSettings.TraceStyle(
          kind = svsim.verilator.Backend.CompilationSettings.TraceKind.Vcd
        )
      )
    )
  )
  "IF" should "取指测试" in {
    simulate(new IF){dut =>
    def poke_jump(jump: Boolean, next_pc: Int): Unit = {
      dut.io.jump.poke(jump.B)
      dut.io.next_pc.poke(next_pc.U(32.W))
    }
    def poke_stall(stall_in: Boolean): Unit = {
      dut.io.stall_in.poke(stall_in.B)
    }
    def I_Cache_answer_addr(addr_ready: Boolean): Unit = {
      dut.io.if_interface.read.addr.ready.poke(addr_ready.B)
    }
    def I_Cache_answer_data(data: Int, valid: Boolean): Unit = {
      dut.io.if_interface.read.data.bits.poke(data.U(32.W))
      dut.io.if_interface.read.data.valid.poke(valid.B)
    }
    poke_jump(false, 0x1000)
    poke_stall(false)
    I_Cache_answer_addr(true)
    I_Cache_answer_data(0x1000, true)
    dut.clock.step(1)
    dut.io.inst_out.expect(0x1000.U(32.W))
    dut.io.next_pc.expect(0x0001.U(32.W))
    dut.io.stall_out.expect(false.B)
    dut.io.inst_valid_o.expect(true.B)
    }
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 