error id: file://<WORKSPACE>/SoC/build.mill:moduleDeps.
file://<WORKSPACE>/SoC/build.mill
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -mill.
	 -mill#
	 -mill().
	 -scalalib.
	 -scalalib#
	 -scalalib().
	 -scala/Predef.
	 -scala/Predef#
	 -scala/Predef().
offset: 853
uri: file://<WORKSPACE>/SoC/build.mill
text:
```scala
//| mill-version: 1.0.4
package build
import mill._, scalalib._
trait ChiselBase extends ScalaModule {
  def scalaVersion = "2.13.18"
  def chiselVersion = "7.9.0"
  override def mvnDeps = super.mvnDeps() ++ Seq(
    mvn"org.chipsalliance::chisel:$chiselVersion",
    mvn"com.lihaoyi::mainargs:0.5.0"
  )
  override def scalacPluginMvnDeps = super.scalacPluginMvnDeps() ++ Seq(
    mvn"org.chipsalliance:::chisel-plugin:$chiselVersion"
  )
  override def scalacOptions = super.scalacOptions() ++ Seq(
    "-language:reflectiveCalls",
    "-deprecation",
    "-feature",
    "-Xcheckinit",
    "-Ymacro-annotations"
  )
}
object dependencies extends ChiselBase {
  override def sources = Task.sources { 
    Seq(PathRef(millSourcePath / "dependencies" / "src")) 
  }
}
object soc extends SbtModule with ChiselBase {
  override def moduleDeps = super.modu@@leDeps ++ Seq(dependencies)
  object test extends SbtTests with TestModule.ScalaTest {
    override def mvnDeps = super.mvnDeps() ++ Seq(
      mvn"org.scalatest::scalatest:3.2.19",
      mvn"edu.berkeley.cs::chiseltest:7.0.0" 
    )
    def testFramework = "org.scalatest.tools.Framework"
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 