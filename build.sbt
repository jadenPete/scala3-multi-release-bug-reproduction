lazy val root = project
  .in(file("."))
  .settings(
    name := "scala3-multi-release-bug-reproduction",
    libraryDependencies += "org.bouncycastle" % "bc-fips" % "2.0.1",
    scalacOptions += "-release:21",
    scalaVersion := "3.8.3",
  )
