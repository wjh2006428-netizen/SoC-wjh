error id: file://<WORKSPACE>/SoC/src/main/scala/Adder.scala:
file://<WORKSPACE>/SoC/src/main/scala/Adder.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 177
uri: file://<WORKSPACE>/SoC/src/main/scala/Adder.scala
text:
```scala
import chisel3._
import chisel3.util._
import package dependencies
class Adder extends Module {
  val io = IO(new Bundle {
    val a = Input(UInt(8.W))
    val b = Input(UInt(8.@@W))
    val sum = Output(UInt(8.W))
  })
    io.sum := new dependencies.depend(io.a , io.b)
  
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 