pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://maven.pedropathing.com") }
        maven { url = uri("https://mymaven.bylazar.com/releases") }
    }
}
rootProject.name = "FTC-RobotController"
include(":FtcRobotController", ":TeamCode")
