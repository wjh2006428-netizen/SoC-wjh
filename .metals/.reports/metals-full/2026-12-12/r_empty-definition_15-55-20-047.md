error id: file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala:simulate.
file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/simulate.
	 -chisel3/simulate#
	 -chisel3/simulate().
	 -simulate.
	 -simulate#
	 -simulate().
	 -scala/Predef.simulate.
	 -scala/Predef.simulate#
	 -scala/Predef.simulate().
offset: 578
uri: file://<WORKSPACE>/SoC/cpu/test/src/IFTest.scala
text:
```scala
import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import chisel3.simulator.HasSimulator
import cpu.IF
class IFTest extends AnyFlatSpec with Matchers with ChiselSim {
  implicit val sim: HasSimulator = HasSimulator.simulators.verilator(
    verilatorSettings = svsim.verilator.Backend.CompilationSettings(
      traceStyle = Some(
        svsim.verilator.Backend.CompilationSettings.TraceStyle.Vcd(
          traceUnderscore = true,
          filename = "if.vcd"
        )
      )
    )
  )
  "IF" should "取指测试" in {
    
  }
}


class IFTest extends AnyFlatSpec {
  @@simulate(new IF){dut =>
    def poke_jump(jump: Boolean, next_pc: Int): UInt = {
      dut.io.jump.poke(jump.B)
      dut.io.next_pc.poke(next_pc.U(32.W))
    }
    def poke_stall(stall_in: Boolean): UInt = {
      dut.io.stall_in.poke(stall_in.B)
    }
    def I_Cache_answer_addr(addr_ready: Boolean): UInt = {
      dut.io.if_interface.read.addr.ready.poke(addr_ready.B)
    }
    def I_Cache_answer_data(data: Int, valid: Boolean): UInt = {
      dut.io.if_interface.read.data.bits.poke(data.U(32.W))
      dut.io.if_interface.read.data.valid.poke(valid.B)
    }
    def wait(signal)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 