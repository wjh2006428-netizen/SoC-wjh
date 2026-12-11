package cpu

import chisel3._
import chisel3.util._

class IF extends Module {
  val io = IO(
    new Bundle {
      val if_interface = new IF_interface
      val stall_in = Input(Bool())
      val stall_out = Output(Bool())
      val next_pc = Input(UInt(32.W))
      val jump = Input(Bool())
      val inst_out = Output(UInt(32.W))
      val inst_valid_o = Output(Bool())
    }
  )

  val req  = io.if_interface.read.addr
  val resp = io.if_interface.read.data

  val pc        = Module(new PC(0))
  val can_issue = RegInit(true.B)
  val kill      = RegInit(false.B)
  val kill_addr = RegInit(0.U(32.W))
  val buf_valid = RegInit(false.B)
  val buf_inst  = RegInit(0.U(32.W))

  req.valid  := can_issue && !buf_valid
  req.bits   := Mux(kill, kill_addr, pc.io.pc)
  resp.ready := !buf_valid

  val inst_available = buf_valid || (resp.fire && !kill)
  val inst_valid     = inst_available && !io.jump

  io.inst_out     := Mux(buf_valid, buf_inst, resp.bits)
  io.inst_valid_o := inst_valid
  io.stall_out    := !inst_valid

  val inst_take = inst_valid && !io.stall_in

  pc.io.jump    := io.jump
  pc.io.next_pc := io.next_pc
  pc.io.stall   := !inst_take

  when (resp.fire) {
    can_issue := true.B
    kill      := false.B
  } .otherwise {
    when (req.fire) {
      can_issue := false.B
    }
    when (io.jump && !buf_valid) {
      when (req.valid && !req.fire && !kill) {
        kill_addr := pc.io.pc
      }
      kill := true.B
    }
  }

  when (io.jump || inst_take) {
    buf_valid := false.B
  } .elsewhen (resp.fire && !kill) {
    buf_inst  := resp.bits
    buf_valid := true.B
  }
}