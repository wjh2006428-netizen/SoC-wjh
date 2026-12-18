error id: file://<WORKSPACE>/SoC/cpu/src/MEM.scala:elsewhen.
file://<WORKSPACE>/SoC/cpu/src/MEM.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2763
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
  })
  val ls_sig =WireInit(false.B)
  ls_sig := io.store | io.load
  val is_addr = WireInit(0.U(32.W))
  ls_addr := Mux(is_sig,rd_data,0.U)
  val mem_data_r = mem_interface.read_out.data
  val mem_data_w = mem_interface.write_out.data
  val mem_addr_r = mem_interface.read_out.addr
  val mem_addr_w = mem_interface.write_out.addr
  val reg_data_r = mem_interface.read_reg.data
  val reg_addr_r = mem_interface.read_reg.addr
  val reg_data_w = mem_interface.write_reg.data
  val reg_addr_w = mem_interface.write_reg.addr
  val data_r_taken = mem_data_r.fire
  val data_w_taken = mem_data_w.fire
  val addr_r_taken = mem_addr_r.fire
  val addr_w_taken = mem_addr_w.fire
  val reg_data_r_taken = reg_data_r.fire
  val reg_data_w_taken = reg_data_w.fire
  val reg_addr_r_taken = reg_addr_r.fire
  val reg_addr_w_taken = reg_addr_w.fire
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
      }.e@@lsewhen(addr_taken){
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
      }.otherwise{
        stall := true.B
      }
    }
  }
  stall


```


#### Short summary: 

empty definition using pc, found symbol in pc: 