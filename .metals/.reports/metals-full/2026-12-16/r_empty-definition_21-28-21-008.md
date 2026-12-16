error id: file://<WORKSPACE>/SoC/cpu/src/CSR.scala:otherwise.
file://<WORKSPACE>/SoC/cpu/src/CSR.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1300
uri: file://<WORKSPACE>/SoC/cpu/src/CSR.scala
text:
```scala
package cpu
import chisel3._
import chisel3.util._
class CSR extends Module {
    val io = IO(new Bundle {
        val addr = Input(UInt(12.W)),
        val csr_wdata = Input(UInt(32.W)),
        val is_csr = Input(Bool()),
        val csr_op = Input(CSR_OP()),
        val csr_type = Input(CSR_TYPE()),
        val csr_rdata = Output(UInt(32.W)),
        val csr_rdata_valid = Output(Bool())
    })
    val csr_data = RegInit(VecInit(Seq.fill(4096)(0.U(32.W))))
    when(io.is_csr){
        when(io.csr_op === CSR_OP.CSRRW||io.csr_op === CSR_OP.CSRRWI){
            csr_data(io.addr) := io.csr_wdata
            when(io.csr_type === CSR_TYPE.W){
                io.csr_rdata := 0.U(32.W)
            }.otherwise{
                io.csr_rdata := csr_data(io.addr)
            }
        }.elsewhen(io.csr_op === CSR_OP.CSRRS||io.csr_op === CSR_OP.CSRRSI){
            when(io.csr_type === CSR_TYPE.R){
                io.csr_rdata := csr_data(io.addr)
            }.otherwise{
                io.csr_rdata := 0.U(32.W)
            }
            csr_data(io.addr) := io.csr_wdata | csr_data(io.addr)
        }.elsewhen(io.csr_op === CSR_OP.CSRRC||io.csr_op === CSR_OP.CSRRCI){
            
            when(io.csr_type === CSR_TYPE.R){
                io.csr_rdata := csr_data(io.addr)
            }.ot@@herwise{
                io.csr_rdata := 0.U(32.W)
            }
        }
    }.otherwise{
        csr_data(io.addr) := 0.U(32.W)
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 