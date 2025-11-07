import sbt.Keys.libraryDependencies

ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.16"

lazy val root = (project in file("."))
  .settings(
    name := "caliban-practice-1",
    libraryDependencies ++= Seq(
      "com.github.ghostdogpr" %% "caliban" % "2.11.0",
      "com.github.ghostdogpr" %% "caliban-quick"  % "2.11.0"
    )
  )


