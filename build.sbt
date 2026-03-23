ThisBuild / version      := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "2.13.18"
ThisBuild / organization := "tmp-org"
ThisBuild / isSnapshot   := true

resolvers += Resolver.mavenLocal

lazy val root: Project = (project in file("."))
  .settings(
    name           := "pureconfig-bincompat-bug",
    publish / skip := true,
  )
  .aggregate(module1, module2)

lazy val module1: Project = (project in file("/module1"))
  .settings(
    name := "module1",

    libraryDependencies += "com.github.pureconfig" %% "pureconfig-magnolia" % "0.17.8",
  )

lazy val module2: Project = (project in file("/module2"))
  .settings(
    name           := "module2",
    publish / skip := true,

    libraryDependencies += "com.github.pureconfig" %% "pureconfig-magnolia" % "0.17.9",
    libraryDependencies += "tmp-org"                   %% "module1"         % "0.1.0-SNAPSHOT"
  )
