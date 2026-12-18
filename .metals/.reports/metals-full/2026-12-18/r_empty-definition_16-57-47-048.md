error id: file://<WORKSPACE>/SoC/cpu/src/MEM.scala:when.
file://<WORKSPACE>/SoC/cpu/src/MEM.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 3013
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
    val wen = Output(Bool())
    val wen_reg = Output(Bool())
    val stall = Output(Bool())
    val load_type_o = Output((LS_OP()))
    val store_type_o = Output((LS_OP()))
  })
  val ls_sig =WireInit(false.B)
  ls_sig := io.store | io.load
  val ls_addr = WireInit(0.U(32.W))
  ls_addr := Mux(is_sig,rd_data,0.U)
  val mem_r = mem_interface.read_out
  val mem_w = mem_interface.write_out
  val reg_w = mem_interface.write_reg
  def handshake_and_stall_r (interface:read_interface(), addr:UInt(32.W),en:=Bool(),buffer:UInt(32.W)):Bool = {
    val addr_taken = interface.addr.fire
    val data_taken = interface.data.fire
    val stall = WireInit(fause.B)
    val status = WireInit(false.B)
    when(en){
      interface.data.ready :=true.B
      when(addr_taken && data_taken){
        buffer := interface.data.bits
        stall := fause.B
      }.otherwise{
        when(status){
          when(data_taken){
            buffer := interface.data.bits
            stall := false.B
            status := false.B
          }.otherwise{
            stall := true.B
            status := true.B
          }
        }.otherwise{
          when(addr_taken){
            interface.addr.valid := false.B
            stall := true.B
            status := true.B
          }.otherwise{
            stall := true.B
            status := false.B
          }
        }
      }
    }.otherwise{
      stall := false.B
      status := false.B
    }
  stall
  }
def handshake_and_stall_w (interface:write_interface(), addr:UInt(32.W),en:=Bool(),data:UInt(32.W),wen:=Bool()):Bool = {
  val addr_taken = interface.addr.fire
  val data_taken = interface.data.fire
  val stall = WireInit(fause.B)
  when(en){
    when(wen){
      when(addr_taken && data_taken){
        wen := false.B
        stall := fause.B
        interface.addr.valid := false.B
        interface.data.valid := false.B
      }.elsewhen(addr_taken){
        wen := false.B
        stall := true.B
        interface.addr.valid := false.B
        interface.data.valid := true.B
      }.otherwise{
        wen := true.B
        stall := true.B
        interface.addr.valid := true.B
        interface.data.valid := true.B
      }
    }.otherwise{
      when(data_taken){
        wen := false.B
        stall := fause.B
        interface.addr.valid := false.B
        interface.data.valid := false.B
      }.otherwise{
        stall := true.B
        interface.addr.valid := false.B
        interface.data.valid := true.B
      }
    }
  }
  stall
}
val stall_m = WireInit(false.B)
val rd_data = WireInit(0.U(32.W))
w@@hen(ls_sig){
  when(io.store){
    mem_w.addr.valid := true.B
    mem_w.data.valid := true.B
    stall_m := handshake_and_stall_w(mem_w, ls_addr, io.store, io.store_data, io.wen)
  }.elsewhen(io.load){
    mem_r.addr.valid := true.B
    stall_m := handshake_and_stall_r(mem_r, ls_addr, io.load, rd_data)
  }
}
val stall_r = WireInit(false.B)
io.rd_data := Mux(store,rd_data,io.rd_data)
when(rd_wen){
  mem_w.addr.valid := true.B
  mem_w.data.valid := true.B
  stall_r := handshake_and_stall_w(reg_w, rd_addr, io.rd_wen, io.rd_data, io.wen_reg)
}
io.stall := stall_r | stall_m


```


#### Short summary: 

empty definition using pc, found symbol in pc: 