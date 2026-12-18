error id: file://<WORKSPACE>/SoC/cpu/src/MEM.scala:mem_interface.
file://<WORKSPACE>/SoC/cpu/src/MEM.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 609
uri: file://<WORKSPACE>/SoC/cpu/src/MEM.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class MEM extends Module {
  val io = IO(new Bundle {
    val mem_interface = new MEM_interface
    val store = Input(Bool())
    val load = Input(Bool())
    val store_data = Input(UInt(32.W))
    val rd_wen = Input(Bool())
    val rd_addr = Input(UInt(5.W))
    val rd_data = Input(UInt(32.W))
    val ls_ext = Input(Bool())
    val load_type = Input(LS_OP())
    val store_type = Input(LS_OP())
  })
  val ls_sig =WireInit(false.B)
  ls_sig := io.store | io.load
  val is_addr = WireInit(0.U(32.W))
  ls_addr := Mux(is_sig,rd_data,0.U)
  val mem_data_r = @@mem_interface.read_out.data
  val mem_data_w = mem_interface.write_out.data
  val mem_addr_r =


}


```


#### Short summary: 

empty definition using pc, found symbol in pc: 