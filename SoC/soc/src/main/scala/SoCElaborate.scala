package maincode
import circt.stage.ChiselStage 
import chisel3.stage.ChiselGeneratorAnnotation


object SoCElaborate extends App {
  (new ChiselStage).execute(
    args,
    Seq(
      ChiselGeneratorAnnotation(() => new SoC())
    )
  )
}