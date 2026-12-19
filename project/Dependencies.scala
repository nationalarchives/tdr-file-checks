import sbt.*

object Dependencies {

  private val circeVersion = "0.14.17"
  private val nettyVersion = "4.1.142.Final"
  private val bouncyCastleVersion = "1.87"

  lazy val bouncyCastleOverride: Seq[ModuleID] = Seq(
    "org.bouncycastle" % "bcprov-jdk15to18" % bouncyCastleVersion
  )

  lazy val nettyOverrides: Seq[ModuleID] = Seq(
    "netty-buffer",
    "netty-codec",
    "netty-codec-http",
    "netty-codec-http2",
    "netty-codec-socks",
    "netty-common",
    "netty-handler",
    "netty-handler-proxy",
    "netty-resolver",
    "netty-transport",
    "netty-transport-classes-epoll",
    "netty-transport-native-unix-common"
  ).map("io.netty" % _ % nettyVersion)

  lazy val scalaTest = "org.scalatest" %% "scalatest" % "3.2.20"
  lazy val generatedGraphql = "uk.gov.nationalarchives" %% "tdr-generated-graphql" % "0.0.502"
  lazy val s3Utils = "uk.gov.nationalarchives" %% "s3-utils" % "0.1.338"
  lazy val typesafe = "com.typesafe" % "config" % "1.4.10"
  lazy val circeCore = "io.circe" %% "circe-core" % circeVersion
  lazy val circeGeneric = "io.circe" %% "circe-generic" % circeVersion
  lazy val circeParser = "io.circe" %% "circe-parser" % circeVersion
  lazy val scalaLogging = "com.typesafe.scala-logging" %% "scala-logging" % "4.0.0"
  lazy val logback = "ch.qos.logback" % "logback-classic" % "1.6.10"
  lazy val logstashLogbackEncoder = "net.logstash.logback" % "logstash-logback-encoder" % "9.0"
  lazy val mockito = "org.mockito" %% "mockito-scala" % "2.1.0"
  lazy val wiremock = "com.github.tomakehurst" % "wiremock" % "3.0.1"
  lazy val droidApi = "uk.gov.nationalarchives" % "droid-api" % "6.9.15"
  lazy val catsEffect = "org.typelevel" %% "cats-effect" % "3.6.1"
  lazy val awsGuardDuty = "software.amazon.awssdk" % "guardduty" % "2.20.121"
}
