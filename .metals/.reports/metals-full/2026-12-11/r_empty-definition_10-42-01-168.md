error id: file://<WORKSPACE>/SoC/soc/src/test/scala/AdderTest.scala:
file://<WORKSPACE>/SoC/soc/src/test/scala/AdderTest.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Adder#
	 -chisel3/simulator/EphemeralSimulator.Adder#
	 -Adder#
	 -scala/Predef.Adder#
offset: 230
uri: file://<WORKSPACE>/SoC/soc/src/test/scala/AdderTest.scala
text:
```scala
package maincode

import chisel3._
import chisel3.simulator.EphemeralSimulator._ 
import org.scalatest.flatspec.AnyFlatSpec
class SoCTest extends AnyFlatSpec {
  "Adder" should "正确执行 3 + 5 = 8" in {
    simulate(new maincode.Adder@@()) { dut =>
      dut.io.a.poke(3.U)
      dut.io.b.poke(5.U)
      dut.io.sum.expect(8.U) 
    }
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 