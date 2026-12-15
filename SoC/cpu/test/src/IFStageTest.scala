
package cpu

import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import chisel3.simulator.HasSimulator
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import scala.collection.mutable.ArrayBuffer

class IFStageTest extends AnyFlatSpec with Matchers with ChiselSim {

  implicit val sim: HasSimulator = HasSimulator.simulators.verilator(
    verilatorSettings = svsim.verilator.Backend.CompilationSettings(
      traceStyle = Some(
        svsim.verilator.Backend.CompilationSettings.TraceStyle(
          kind = svsim.verilator.Backend.CompilationSettings.TraceKind.Vcd
        )
      )
    )
  )

  private var dut: IFStage = _

  // ---------- 指令编码 ----------
  private def encI(op: Int, rd: Int, f3: Int, rs1: Int, imm: Int): Int =
    ((imm & 0xFFF) << 20) | (rs1 << 15) | (f3 << 12) | (rd << 7) | op
  private def encR(op: Int, rd: Int, f3: Int, rs1: Int, rs2: Int, f7: Int): Int =
    (f7 << 25) | (rs2 << 20) | (rs1 << 15) | (f3 << 12) | (rd << 7) | op
  private def encS(f3: Int, rs1: Int, rs2: Int, imm: Int): Int =
    (((imm >> 5) & 0x7F) << 25) | (rs2 << 20) | (rs1 << 15) | (f3 << 12) | ((imm & 0x1F) << 7) | 0x23
  private def encB(f3: Int, rs1: Int, rs2: Int, imm: Int): Int =
    (((imm >> 12) & 1) << 31) | (((imm >> 5) & 0x3F) << 25) | (rs2 << 20) | (rs1 << 15) | (f3 << 12) |
      (((imm >> 1) & 0xF) << 8) | (((imm >> 11) & 1) << 7) | 0x63
  private def encJ(rd: Int, imm: Int): Int =
    (((imm >> 20) & 1) << 31) | (((imm >> 1) & 0x3FF) << 21) | (((imm >> 11) & 1) << 20) |
      (((imm >> 12) & 0xFF) << 12) | (rd << 7) | 0x6F

  private def addi(rd: Int, rs1: Int, imm: Int): Int = encI(0x13, rd, 0, rs1, imm)
  private def slli(rd: Int, rs1: Int, sh: Int): Int = encI(0x13, rd, 1, rs1, sh)
  private def lw(rd: Int, rs1: Int, imm: Int): Int = encI(0x03, rd, 2, rs1, imm)
  private def sw(rs2: Int, rs1: Int, imm: Int): Int = encS(2, rs1, rs2, imm)
  private def add(rd: Int, rs1: Int, rs2: Int): Int = encR(0x33, rd, 0, rs1, rs2, 0)
  private def sub(rd: Int, rs1: Int, rs2: Int): Int = encR(0x33, rd, 0, rs1, rs2, 0x20)
  private def jalr(rd: Int, rs1: Int, imm: Int): Int = encI(0x67, rd, 0, rs1, imm)

  // ---------- 流水线小模型：1 个 ID 槽 + 1 个 EX 槽（IF→ID→EX 两级）----------
  private case class Slot(pc: Int, predTaken: Boolean, predNext: Int, isB: Boolean, valid: Boolean)
  private val EmptySlot = Slot(0, false, 0, false, false)

  private def zeroEx(): Unit = {
    dut.io.pc_ex.poke(0.U(32.W))
    dut.io.jump_ex.poke(false.B)
    dut.io.jump_ex_addr.poke(0.U(32.W))
    dut.io.pred_taken_ex.poke(false.B)
    dut.io.pred_next_pc_ex.poke(0.U(32.W))
    dut.io.is_b_ex.poke(false.B)
  }

  private def setup(waves: Boolean = true)(body: => Unit): Unit = {
    simulate(new IFStage) { d =>
      dut = d
      if (waves) enableWaves()
      dut.io.stall_in.poke(false.B)
      dut.io.if_interface.read.addr.ready.poke(true.B)
      dut.io.if_interface.read.data.valid.poke(false.B)
      dut.io.if_interface.read.data.bits.poke(0.U(32.W))
      dut.io.pipe_drained.poke(false.B)
      dut.io.icache_invalidate_done.poke(false.B)
      zeroEx()
      dut.reset.poke(true)
      dut.clock.step(4)
      dut.reset.poke(false)
      body
    }
  }

  // 组合取指存储：这一拍 addr.valid=1 就同拍返回该地址的指令
  private def combFetch(mem: Map[Int, Int]): Unit = {
    val av = dut.io.if_interface.read.addr.valid.peekBoolean()
    val ab = dut.io.if_interface.read.addr.bits.peek().litValue.toInt
    dut.io.if_interface.read.addr.ready.poke(true.B)
    dut.io.if_interface.read.data.valid.poke(av.B)
    dut.io.if_interface.read.data.bits.poke((mem.getOrElse(ab, 0).toLong & 0xFFFFFFFFL).U(32.W))
  }

  // ============================================================
  // 用例 1：全是跳转，覆盖 B 型 / JAL / JALR 的各种形式（RAS_TYPE 的每一种），
  //         随机顺序，且每一条跳转都（被测试台强制）预测错误。
  // ============================================================
  "IFStage" should "jump storm: all RAS_TYPE forms, every jump mispredicted" in setup() {
    val base = 0
    val prog = ArrayBuffer[Int]()
    // 6 种 B 型
    for (f3 <- Seq(0, 1, 4, 5, 6, 7)) prog += encB(f3, 1, 2, 8)
    // JAL：rd=1/5 → PUSH，rd=0/2 → NONE
    prog ++= Seq(encJ(1, 16), encJ(5, 12), encJ(0, 8), encJ(2, 4))
    // JALR：覆盖 PUSH / POP / POP_PUSH / NONE（rd 或 rs1 是 x1/x5 的链接约定）
    val jalrPairs = Seq((1,2),(5,3),(2,1),(2,5),(1,5),(5,1),(1,1),(5,5),(2,3),(0,1),(0,2),(3,4))
    for ((rd, rs1) <- jalrPairs) prog += jalr(rd, rs1, 4)

    val mem   = prog.indices.map(i => (base + 4 * i) -> prog(i)).toMap
    val addrs = prog.indices.map(i => base + 4 * i).toArray

    var ex = EmptySlot
    var id = EmptySlot
    var seed = 0x12345
    def rnd(): Int = { seed = (seed * 1103515245 + 12345) & 0x7fffffff; seed }

    var wrongCnt = 0
    var exCnt = 0
    var takeCnt = 0

    for (_ <- 0 until 1500) {
      if (ex.valid) {
        exCnt += 1
        // 强制每条都预测错：实际 taken，目标随机取池内地址且 ≠ 预测的下一条 PC
        var t = addrs(rnd() % addrs.length)
        while (t == ex.predNext) t = addrs(rnd() % addrs.length)
        dut.io.pc_ex.poke(ex.pc.U(32.W))
        dut.io.jump_ex.poke(true.B)
        dut.io.jump_ex_addr.poke(t.U(32.W))
        dut.io.pred_taken_ex.poke(ex.predTaken.B)
        dut.io.pred_next_pc_ex.poke(ex.predNext.U(32.W))
        dut.io.is_b_ex.poke(ex.isB.B)
      } else zeroEx()
      combFetch(mem)
      val ipc = dut.io.inst_pc.peek().litValue.toInt
      val pt  = dut.io.pred_taken_o.peekBoolean()
      val pn  = dut.io.pred_next_pc_o.peek().litValue.toInt
      val ib  = dut.io.is_b_o.peekBoolean()
      val wr  = dut.io.wrong.peekBoolean()
      val tk  = dut.io.inst_take.peekBoolean()
      if (wr) wrongCnt += 1
      if (tk) takeCnt += 1
      dut.clock.step(1)
      if (wr) { ex = EmptySlot; id = EmptySlot }
      else if (tk) { ex = id; id = Slot(ipc, pt, pn, ib, true) }
    }
    println(s"[IFStage storm] ex=$exCnt take=$takeCnt wrong=$wrongCnt")
    exCnt should be > 100
    wrongCnt shouldEqual exCnt
  }

  // ============================================================
  // 用例 2：冒泡排序程序。只有跳转是 DUT 在做；其他指令由测试台的 ISS 语义执行。
  // ============================================================
  private class ISS {
    val regs = Array.fill(32)(0)
    val dmem = Array.fill(64)(0)
    private def sext(v: Int, bits: Int): Int = (v << (32 - bits)) >> (32 - bits)
    def step(pc: Int, ins: Int): (Boolean, Int) = {
      val op = ins & 0x7f
      val rd = (ins >> 7) & 0x1f
      val f3 = (ins >> 12) & 7
      val rs1 = (ins >> 15) & 0x1f
      val rs2 = (ins >> 20) & 0x1f
      val f7 = (ins >>> 25) & 0x7f
      val immI = sext(ins >>> 20, 12)
      val immS = sext(((ins >>> 25) << 5) | ((ins >>> 7) & 0x1f), 12)
      val immB = sext(((ins >>> 31) << 12) | (((ins >>> 7) & 1) << 11) | (((ins >>> 25) & 0x3f) << 5) | (((ins >>> 8) & 0xf) << 1), 13)
      val immJ = sext(((ins >>> 31) << 20) | (((ins >>> 12) & 0xff) << 12) | (((ins >>> 20) & 1) << 11) | (((ins >>> 21) & 0x3ff) << 1), 21)
      if (op == 0x13) {
        val a = regs(rs1)
        val r = f3 match {
          case 0 => a + immI
          case 1 => a << (immI & 0x1f)
          case 4 => a ^ immI
          case 6 => a | immI
          case 7 => a & immI
          case _ => 0
        }
        if (rd != 0) regs(rd) = r
        (false, pc + 4)
      } else if (op == 0x33) {
        val a = regs(rs1); val b = regs(rs2)
        val r = if (f7 == 0x20) a - b else a + b
        if (rd != 0) regs(rd) = r
        (false, pc + 4)
      } else if (op == 0x03) {
        val a = regs(rs1) + immI
        if (rd != 0) regs(rd) = dmem(((a - 0x200) >>> 2) & 63)
        (false, pc + 4)
      } else if (op == 0x23) {
        val a = regs(rs1) + immS
        dmem(((a - 0x200) >>> 2) & 63) = regs(rs2)
        (false, pc + 4)
      } else if (op == 0x63) {
        val a = regs(rs1); val b = regs(rs2)
        val ua = a.toLong & 0xffffffffL; val ub = b.toLong & 0xffffffffL
        val taken = f3 match {
          case 0 => a == b
          case 1 => a != b
          case 4 => a < b
          case 5 => a >= b
          case 6 => ua < ub
          case 7 => ua >= ub
          case _ => false
        }
        if (taken) (true, pc + immB) else (false, pc + 4)
      } else if (op == 0x6f) {
        if (rd != 0) regs(rd) = pc + 4
        (true, pc + immJ)
      } else if (op == 0x67) {
        val t = (regs(rs1) + immI) & ~1
        if (rd != 0) regs(rd) = pc + 4
        (true, t)
      } else if (op == 0x37) {
        if (rd != 0) regs(rd) = ins & 0xFFFFF000
        (false, pc + 4)
      } else (false, pc + 4)
    }
  }

  "IFStage" should "bubble sort program: jump prediction must not corrupt the flow" in setup() {
    val prog = Array(
      addi(5, 0, 0x200),          // 0: x5 = 数组基址 0x200
      addi(6, 0, 8),              // 1: x6 = n = 8
      addi(7, 0, 0),              // 2: x7 = i = 0
      addi(8, 0, 0),              // 3: outer: x8 = j = 0
      sub(9, 6, 7),               // 4
      addi(9, 9, -1),             // 5: x9 = n - i - 1
      encB(5, 8, 9, 44),          // 6: bge x8, x9, outer_end
      slli(10, 8, 2),             // 7
      add(10, 10, 5),             // 8: x10 = &a[j]
      lw(11, 10, 0),              // 9: x11 = a[j]
      lw(12, 10, 4),              // 10: x12 = a[j+1]
      encB(4, 12, 11, 8),         // 11: blt x12, x11, do_swap
      encJ(0, 12),                // 12: jal x0, next
      sw(12, 10, 0),              // 13: do_swap: a[j] = x12
      sw(11, 10, 4),              // 14: a[j+1] = x11
      addi(8, 8, 1),              // 15: next: j++
      encJ(0, -40),               // 16: jal x0, inner
      addi(7, 7, 1),              // 17: outer_end: i++
      encB(4, 7, 6, -60),         // 18: blt x7, x6, outer
      encJ(0, 0)                  // 19: done: jal x0, done
    )
    val imem = prog.indices.map(i => (4 * i) -> prog(i)).toMap
    val initData = Array(5, 2, 9, 1, 7, 3, 8, 4)

    // 先用 ISS 跑一遍，得到黄金 trace
    val ref = new ISS
    for (i <- initData.indices) ref.dmem(i) = initData(i)
    val expected = ArrayBuffer[Int]()
    var pcRef = 0
    var guard = 0
    while (guard < 100000 && !(expected.nonEmpty && pcRef == 76)) {
      expected += pcRef
      val res = ref.step(pcRef, prog(pcRef / 4))
      pcRef = res._2
      guard += 1
    }
    println(s"[bubble] expected trace = ${expected.length}, sorted = ${ref.dmem.take(8).mkString(",")}")
    ref.dmem.take(8).toSeq shouldEqual Seq(1, 2, 3, 4, 5, 7, 8, 9)

    // 再跑 DUT
    val iss = new ISS
    for (i <- initData.indices) iss.dmem(i) = initData(i)
    val trace = ArrayBuffer[Int]()
    var ex = EmptySlot
    var id = EmptySlot
    var wrongCnt = 0
    var cyc = 0
    while (cyc < 200000 && trace.length < expected.length) {
      if (ex.valid) {
        val ins = imem.getOrElse(ex.pc, 0)
        val res = iss.step(ex.pc, ins)
        trace += ex.pc
        dut.io.pc_ex.poke(ex.pc.U(32.W))
        dut.io.jump_ex.poke(res._1.B)
        dut.io.jump_ex_addr.poke(res._2.U(32.W))
        dut.io.pred_taken_ex.poke(ex.predTaken.B)
        dut.io.pred_next_pc_ex.poke(ex.predNext.U(32.W))
        dut.io.is_b_ex.poke(ex.isB.B)
      } else zeroEx()
      combFetch(imem)
      val ipc = dut.io.inst_pc.peek().litValue.toInt
      val pt  = dut.io.pred_taken_o.peekBoolean()
      val pn  = dut.io.pred_next_pc_o.peek().litValue.toInt
      val ib  = dut.io.is_b_o.peekBoolean()
      val wr  = dut.io.wrong.peekBoolean()
      val tk  = dut.io.inst_take.peekBoolean()
      if (wr) wrongCnt += 1
      dut.clock.step(1)
      if (wr) { ex = EmptySlot; id = EmptySlot }
      else if (tk) { ex = id; id = Slot(ipc, pt, pn, ib, true) }
      cyc += 1
    }
    println(s"[bubble] cycles=$cyc ex=${trace.length} wrong=$wrongCnt final=${iss.dmem.take(8).mkString(",")}")
    trace.toSeq shouldEqual expected.toSeq
    iss.dmem.take(8).toSeq shouldEqual Seq(1, 2, 3, 4, 5, 7, 8, 9)
  }
}