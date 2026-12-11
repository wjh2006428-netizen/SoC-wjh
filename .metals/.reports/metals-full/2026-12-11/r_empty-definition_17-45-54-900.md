error id: file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala:
file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -Input.
	 -Input#
	 -Input().
	 -scala/Predef.Input.
	 -scala/Predef.Input#
	 -scala/Predef.Input().
offset: 88
uri: file://<WORKSPACE>/SoC/cpu/src/cpuinterface.scala
text:
```scala
trait interface(var data_width: Int, var addr_width: Int) extends Bundle {
  val data = @@Input(UInt(data_width.W))
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 