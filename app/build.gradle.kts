import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "net.trajectcontrole.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "net.trajectcontrole.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(project(":zone-engine"))
    // OsmAnd's AIDL client: IOsmAndAidlInterface and its parameter classes.
    implementation("net.osmand:android-aidl-lib:master-snapshot@aar")
    implementation("androidx.core:core-ktx:1.16.0")
}
