error id: file://<WORKSPACE>/SoC/soc/src/main/scala/Elaborate.scala:
file://<WORKSPACE>/SoC/soc/src/main/scala/Elaborate.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -Adder#
	 -scala/Predef.Adder#
offset: 223
uri: file://<WORKSPACE>/SoC/soc/src/main/scala/Elaborate.scala
text:
```scala
package maincode
import circt.stage.ChiselStage 
import chisel3.stage.ChiselGeneratorAnnotation


object Elaborate extends App {
  (new ChiselStage).execute(
    args,
    Seq(
      ChiselGeneratorAnnotation(() => new Adde@@r())
    )
  )
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 