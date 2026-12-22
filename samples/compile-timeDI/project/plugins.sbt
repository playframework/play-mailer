resolvers += Resolver.sonatypeCentralSnapshots

addSbtPlugin(
  "org.playframework" % "sbt-plugin" % sys.env.getOrElse("PLAY_VERSION", "3.1.0-M10-356a652e-SNAPSHOT")
)
addSbtPlugin("com.github.sbt" % "sbt-dynver" % "5.2.0")
