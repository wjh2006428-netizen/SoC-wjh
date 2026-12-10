error id: file://<WORKSPACE>/SoC/src/main/scala/Elaborate.scala:ChiselStage.
file://<WORKSPACE>/SoC/src/main/scala/Elaborate.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/stage/ChiselStage.
	 -chisel3/stage/ChiselStage#
	 -chisel3/stage/ChiselStage().
	 -ChiselStage.
	 -ChiselStage#
	 -ChiselStage().
	 -scala/Predef.ChiselStage.
	 -scala/Predef.ChiselStage#
	 -scala/Predef.ChiselStage().
offset: 61
uri: file://<WORKSPACE>/SoC/src/main/scala/Elaborate.scala
text:
```scala
// path: src/main/scala/Elaborate.scala
import chisel3.stage.@@ChiselStage
import chisel3.stage.ChiselGeneratorAnnotation

object Elaborate extends App {
  (new ChiselStage).execute(
    args,
    Seq(
      ChiselGeneratorAnnotation(() => new MyModule())
    )
  )
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 