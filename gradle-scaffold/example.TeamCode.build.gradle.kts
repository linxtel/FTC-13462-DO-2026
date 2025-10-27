plugins {
    id("com.android.library")
}

android {
    namespace = "org.firstinspires.ftc.teamcode"
    compileSdk = 30
    defaultConfig {
        minSdk = 24
        targetSdk = 30
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

repositories {
    maven { url = uri("https://maven.pedropathing.com") }
    maven { url = uri("https://mymaven.bylazar.com/releases") }
    mavenCentral()
    google()
}

dependencies {
    implementation(project(":FtcRobotController"))
    // Pedro Pathing
    implementation("com.pedropathing:ftc:2.0.0")
    implementation("com.pedropathing:telemetry:0.0.6")
    implementation("com.bylazar:fullpanels:1.0.2") // optional; remove if repo blocked
    // FTC Dashboard
    implementation("com.acmerobotics.dashboard:dashboard:0.5.0")
}
