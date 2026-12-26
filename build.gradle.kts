
plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

val modVersion = providers.gradleProperty("modVersion").getOrElse("1.0.0")

tasks.named<Jar>("jar") {
    archiveClassifier.set("dev")
}

tasks.named("reobfJar") {
    (this as AbstractArchiveTask).archiveFileName.set("AM2-1.7.10-$modVersion-minted.jar")
}
