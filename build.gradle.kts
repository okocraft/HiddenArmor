plugins {
    alias(libs.plugins.paperNms)
}

group = "me.kteq"
// The version of the jar and of plugin.yml carries the Minecraft version it is built for.
version = "1.1.0-mc${libs.versions.paper.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper.api)
    jarName = "HiddenArmor-${project.version}"
}

tasks.runServer {
    systemProperty("com.mojang.eula.agree", "true")
    systemProperty("paper.disablePluginRemapping", "true")
}
