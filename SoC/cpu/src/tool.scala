import chisel3._
import chisel3.util._

// ===== 改：Scala 2 不允许顶层 def；改成 package object，
//        这样 cpu 包内（比如以后恢复 ID）仍然可以不带前缀调用 sign_ext / zero_ext =====
package object cpu {
  def sign_ext(x: UInt, targetWidth: Int): UInt = {
    val ext = Wire(SInt(targetWidth.W))
    ext := x.asSInt
    ext.asUInt
  }
  // 改：原实现 Wire(width.U) 是“值为 width 的字面量”且从未驱动；零扩展直接 pad
  def zero_ext(imm: UInt, width: Int): UInt = {
    imm.pad(width)
  }
}
