package cpu
import chisel3._
import chisel3.util._

// ID 的读端口前置转发（EX 最近，其次 MEM），都不命中才读 regfile。
// 约定：ID 对不写 rd 的指令把 rd 输出 0；命中条件用“rs≠0 且 rs==rd”，
//       rs=0（x0）永远不转发，保证读 x0 恒为 0。
class forward extends Module{
    val io = IO(new Bundle{
        val id_interface = Flipped(new ID_interface)
        val rd_ex = Input(UInt(5.W))
        val rd_mem = Input(UInt(5.W))
        val rd_data_ex = Input(UInt(32.W))
        val rd_data_mem = Input(UInt(32.W))
        val reg_interface = new ID_interface
    })

    // 命中判定：地址有效、读的不是 x0、且 rd 相同
    val hit1_ex = WireInit(false.B)
    val hit2_ex = WireInit(false.B)
    val hit1_mem = WireInit(false.B)
    val hit2_mem = WireInit(false.B)

    hit1_ex := io.id_interface.read_1.addr.valid &&
               (io.id_interface.read_1.addr.bits =/= 0.U(5.W)) &&
               (io.id_interface.read_1.addr.bits === io.rd_ex)
    hit2_ex := io.id_interface.read_2.addr.valid &&
               (io.id_interface.read_2.addr.bits =/= 0.U(5.W)) &&
               (io.id_interface.read_2.addr.bits === io.rd_ex)
    hit1_mem := io.id_interface.read_1.addr.valid &&
                (io.id_interface.read_1.addr.bits =/= 0.U(5.W)) &&
                (io.id_interface.read_1.addr.bits === io.rd_mem)
    hit2_mem := io.id_interface.read_2.addr.valid &&
                (io.id_interface.read_2.addr.bits =/= 0.U(5.W)) &&
                (io.id_interface.read_2.addr.bits === io.rd_mem)

    io.id_interface.read_1.addr.ready := true.B
    io.id_interface.read_2.addr.ready := true.B

    // 命中时不读 regfile；地址照原样送给 regfile
    io.reg_interface.read_1.addr.valid := !(hit1_ex | hit1_mem)
    io.reg_interface.read_1.data.ready := !(hit1_ex | hit1_mem)
    io.reg_interface.read_2.addr.valid := !(hit2_ex | hit2_mem)
    io.reg_interface.read_2.data.ready := !(hit2_ex | hit2_mem)
    io.reg_interface.read_1.addr.bits := io.id_interface.read_1.addr.bits
    io.reg_interface.read_2.addr.bits := io.id_interface.read_2.addr.bits

    io.id_interface.read_1.data.valid := true.B
    io.id_interface.read_2.data.valid := true.B

    val data1 = WireInit(0.U(32.W))
    val data2 = WireInit(0.U(32.W))
    data1 := Mux(io.reg_interface.read_1.data.fire, io.reg_interface.read_1.data.bits, 0.U(32.W))
    data2 := Mux(io.reg_interface.read_2.data.fire, io.reg_interface.read_2.data.bits, 0.U(32.W))

    // 优先级：EX > MEM > regfile
    io.id_interface.read_1.data.bits := Mux(hit1_ex, io.rd_data_ex,
                                        Mux(hit1_mem, io.rd_data_mem, data1))
    io.id_interface.read_2.data.bits := Mux(hit2_ex, io.rd_data_ex,
                                        Mux(hit2_mem, io.rd_data_mem, data2))
}
