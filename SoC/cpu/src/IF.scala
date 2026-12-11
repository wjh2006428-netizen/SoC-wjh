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
  val pc = Module(new PC(0))
  val inst = RegInit(0.U(32.W))
  val inst_valid = RegInit(false.B)
  val valid = RegInit(true.B)
  val discard = RegInit(false.B)
  val held_addr = RegInit(0.U(32.W))
  io.if_interface.read.addr.bits := Mux(discard, held_addr, pc.io.pc)
  io.if_interface.read.addr.valid := valid && !inst_valid
  io.if_interface.read.data.ready := !inst_valid
  val inst_available = inst_valid ||
    (io.if_interface.read.data.fire && !discard)
  val inst_fire = inst_available && !io.stall_in && !io.jump
  io.stall_out := io.stall_in || !inst_available
  io.inst_out := Mux(inst_valid, inst, io.if_interface.read.data.bits)
  io.inst_valid_o := inst_available && !io.jump
  pc.io.stall := !inst_fire
  pc.io.jump := io.jump
  pc.io.next_pc := io.next_pc
  when(io.if_interface.read.data.fire) {
    valid := true.B
    discard := false.B
  }.otherwise {
    when(io.if_interface.read.addr.fire) {
      valid := false.B
    }
    when(io.jump && !inst_valid) {
      when(io.if_interface.read.addr.valid &&
           !io.if_interface.read.addr.fire && !discard) {
        held_addr := pc.io.pc
      }
      discard := true.B
    }
  }
  when(io.jump || inst_fire) {
    inst_valid := false.B
  }.elsewhen(io.if_interface.read.data.fire && !discard) {
    inst := io.if_interface.read.data.bits
    inst_valid := true.B
  }
}