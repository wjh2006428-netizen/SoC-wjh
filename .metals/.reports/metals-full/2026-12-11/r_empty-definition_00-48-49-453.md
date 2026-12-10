error id: file://<WORKSPACE>/SoC/src/test/scala/Addertest.scala:
file://<WORKSPACE>/SoC/src/test/scala/Addertest.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Depend#
	 -chiseltest/Depend#
	 -Depend#
	 -scala/Predef.Depend#
offset: 453
uri: file://<WORKSPACE>/SoC/src/test/scala/Addertest.scala
text:
```scala
package maincode
import chisel3._
import chiseltest._ 
import org.scalatest.flatspec.AnyFlatSpec
class AdderTest extends AnyFlatSpec with ChiselScalatestTester {
  "Adder" should "正确执行 3 + 5 = 8" in {
    test(new Adder()) { dut =>
      dut.io.a.poke(3.U)
      dut.io.b.poke(5.U)
      dut.clock.step(1) 
      dut.io.sum.expect(8.U)    
      println("Adder passed")
    }
  }
  "Depend" should "正确执行 10 + 20 = 30" in {
    test(new dependencies.Depe@@nd()) { dut => 
      dut.io.a.poke(10.U)
      dut.io.b.poke(20.U)
      dut.clock.step(1)
      dut.io.sum.expect(30.U)
    }
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 