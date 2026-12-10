error id: file://<WORKSPACE>/SoC/build.mill:mvnDeps.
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
offset: 894
uri: file://<WORKSPACE>/SoC/build.mill
text:
```scala
//| mill-version: 1.0.4
package build
import mill._, scalalib._
object dependencies extends ScalaModule {
  def scalaVersion = "2.13.18"
  override def sources = T.sources { Seq(PathRef(millSourcePath / "dependencies" / "src")) }
}
object soc extends SbtModule {
  def scalaVersion = "2.13.18"
  override def mvnDeps = super.mvnDeps() ++ Seq(
    mvn"org.chipsalliance::chisel:7.9.0",
    mvn"com.lihaoyi::mainargs:0.5.0"
  )
  override def scalacPluginMvnDeps = super.scalacPluginMvnDeps() ++ Seq(
    mvn"org.chipsalliance:::chisel-plugin:7.9.0"
  )
  override def scalacOptions = super.scalacOptions() ++ Seq(
    "-language:reflectiveCalls",
    "-deprecation",
    "-feature",
    "-Xcheckinit",
    "-Ymacro-annotations"
  )
  override def moduleDeps = super.moduleDeps ++ Seq(dependencies)
  object test extends SbtTests with TestModule.ScalaTest {
    override def mvnDeps = super.mvnDe@@ps() ++ Seq(
      mvn"org.scalatest::scalatest:3.2.19"
    )
    def testFramework = "org.scalatest.tools.Framework"
  }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 