error id: file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala:Decoupled.
file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Decoupled.
	 -chisel3/Decoupled#
	 -chisel3/Decoupled().
	 -chisel3/util/Decoupled.
	 -chisel3/util/Decoupled#
	 -chisel3/util/Decoupled().
	 -Decoupled.
	 -Decoupled#
	 -Decoupled().
	 -scala/Predef.Decoupled.
	 -scala/Predef.Decoupled#
	 -scala/Predef.Decoupled().
offset: 375
uri: file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._

class read_interface(var data_width: Int, var addr_width: Int) extends Bundle {
  val data = Flipped(Decoupled(UInt(data_width.W)))
  val addr = Decoupled(UInt(addr_width.W))
}
class write_interface(var data_width: Int, var addr_width: Int) extends Bundle {
  val data = Decoupled(UInt(data_width.W))
  val addr = Decoupled@@(UInt(addr_width.W))
}
class IF_interface extends Bundle {
  val read = new read_interface(32, 32)
}
class ID_interface extends Bundle {
  val read_1 = new read_interface(32, 5)
  val read_2 = new read_interface(32, 5)
}
class MEM_interface extends Bundle {
  val read_out = new read_interface(32, 32)
  val read_reg = new read_interface(32, 5)
  val write_out = new write_interface(32, 32)
  val write_reg = new write_interface(32, 5)
}
class REG_interface extends Bundle {
  val id = new ID_interface
  val mem = new MEM_interface
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 