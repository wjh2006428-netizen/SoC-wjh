package maincode

import chisel3._
import chisel3.simulator.EphemeralSimulator._ 
import org.scalatest.flatspec.AnyFlatSpec
class AdderTest extends AnyFlatSpec {
  "Adder" should "正确执行 3 + 5 = 8" in {
    simulate(new maincode.Adder()) { dut =>
      dut.io.a.poke(3.U)
      dut.io.b.poke(5.U)
      dut.io.sum.expect(8.U) 
    }
  }
}