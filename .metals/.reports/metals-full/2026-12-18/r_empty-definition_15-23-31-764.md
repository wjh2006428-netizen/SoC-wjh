error id: file://<WORKSPACE>/SoC/cpu/src/forward.scala:Mux.
file://<WORKSPACE>/SoC/cpu/src/forward.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/Mux.
	 -chisel3/Mux#
	 -chisel3/Mux().
	 -chisel3/util/Mux.
	 -chisel3/util/Mux#
	 -chisel3/util/Mux().
	 -Mux.
	 -Mux#
	 -Mux().
	 -scala/Predef.Mux.
	 -scala/Predef.Mux#
	 -scala/Predef.Mux().
offset: 1280
uri: file://<WORKSPACE>/SoC/cpu/src/forward.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class forward extends Module{
    val io = IO(new Bundle{
        val id_interface = new Flipped(ID_interface)
        val rd_ex = Input(UInt(5.W))
        val rd_mem = Input(UInt(5.W))
        val rd_data_ex = Input(UInt(32.W))
        val rd_data_mem = Input(UInt(32.W))
        val reg_interface = new ID_interface
    })
    val hit1_ex = WireInit(false.B)
    val hit2_ex = WireInit(false.B)
    io.id_interface.read_1.addr.ready := true.B
    io.id_interface.read_2.addr.ready := true.B
    io.reg_interface.read_1.addr.valid := !(hit1_ex | hit1_mem)
    io.reg_interface.read_1.data.ready := !(hit1_ex | hit1_mem)
    io.reg_interface.read_2.addr.valid := !(hit2_ex | hit2_mem)
    io.reg_interface.read_2.data.ready := !(hit2_ex | hit2_mem)
    io.id_interface.read_1.data.valid := true.B
    io.id_interface.read_2.data.valid := true.B
    hit1_ex := io.id_interface.read_1.addr.bits === io.rd_ex
    hit2_ex := io.id_interface.read_2.addr.bits === io.rd_ex
    val hit1_mem = WireInit(false.B)
    val hit2_mem = WireInit(false.B)
    hit1_mem := io.id_interface.read_1.addr.bits === io.rd_mem
    hit2_mem := io.id_interface.read_2.addr.bits === io.rd_mem
    val data1 = WireInit
    val data2 = WireInit
    data1 = @@Mux(io.reg_interface.read_1.data.fire,io.reg_interface.read_1.data.bits,0.U(32.W))
    io.id_interface.read_1.data.bits := Mux(hit1_ex,io.rd_data_ex,Mux(hit1_mem,io.rd_data_mem,io.reg_interface.read_1.data.bits))
    io.id_interface.read_2.data.bits := Mux(hit2_ex,io.rd_data_ex,Mux(hit2_mem,io.rd_data_mem,io.reg_interface.read_2.data.bits))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 