name := "webscraper"
organization := "objektwerks"
version := "0.1-SNAPSHOT"
scalaVersion := "3.10.1"
libraryDependencies ++= {
  Seq(
    "org.jsoup" % "jsoup" % "1.23.2"
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)
