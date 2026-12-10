package maincode
import circt.stage.ChiselStage 
import chisel3.stage.ChiselGeneratorAnnotation


object Elaborate extends App {
  (new ChiselStage).execute(
    args,
    Seq(
      ChiselGeneratorAnnotation(() => new Adder())
    )
  )
}