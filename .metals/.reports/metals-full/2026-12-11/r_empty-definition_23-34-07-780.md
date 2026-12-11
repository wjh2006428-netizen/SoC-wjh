error id: file://<WORKSPACE>/SoC/cpu/src/IF.scala:data.
file://<WORKSPACE>/SoC/cpu/src/IF.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 832
uri: file://<WORKSPACE>/SoC/cpu/src/IF.scala
text:
```scala
package cpu

import chisel3._
import chisel3.util._

/** 取指级。
  *
  * 只有 5 个寄存器，全部状态都在这里：
  *   can_issue  没有请求在途，可以发新地址          （原 valid）
  *   kill       在途这条请求已作废，回来的数据要丢  （原 discard）
  *   kill_addr  被作废那条请求的地址                 （原 held_addr）
  *   buf_valid  输出缓冲里有指令，下游还没取走        （原 inst_valid）
  *   buf_inst   缓冲里的那条指令                     （原 inst）
  */
class IF extends Module {
  val io = IO(new Bundle {
    val if_interface = new IF_interface
    val stall_in     = Input(Bool())    // 下游（ID）收不下
    val stall_out    = Output(Bool())   // 本拍没有可交付的指令
    val next_pc      = Input(UInt(32.W))
    val jump         = Input(Bool())    // 重定向，必须是单拍脉冲
    val inst_out     = Output(UInt(32.W))
    val inst_valid_o = Output(Bool())
  })

  val req  = io.if_interface.read.addr   // 发出取指地址
  val resp = io.if_interface.read.data@@   // 接收指令
  val pc        = Module(new PC(0))
  val can_issue = RegInit(true.B)
  val kill      = RegInit(false.B)
  val kill_addr = RegInit(0.U(32.W))
  val buf_valid = RegInit(false.B)
  val buf_inst  = RegInit(0.U(32.W))
  req.valid := can_issue && !buf_valid
  req.bits  := Mux(kill, kill_addr, pc.io.pc)
  resp.ready := !buf_valid
  val inst_available = buf_valid || (resp.fire && !kill)
  io.inst_out     := Mux(buf_valid, buf_inst, resp.bits)
  io.inst_valid_o := inst_available && !io.jump
  io.stall_out    := io.stall_in || !io.inst_valid_o
  val inst_take = io.inst_valid_o && !io.stall_in
  pc.io.jump    := io.jump
  pc.io.next_pc := io.next_pc
  pc.io.stall   := !inst_take
  when (resp.fire) {
    can_issue := true.B         
    kill      := false.B
  } .otherwise {
    when (req.fire) { can_issue := false.B }
    when (io.jump && !buf_valid) { 
      when (req.valid && !req.fire && !kill) { kill_addr := pc.io.pc }
      kill := true.B
    }
  }
  when (io.jump || inst_take) {
    buf_valid := false.B 、
  } .elsewhen (resp.fire && !kill) {
    buf_inst  := resp.bits
    buf_valid := true.B
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 