plugins {
    id("com.android.application")
}

android {
    namespace = "io.github.bestoko.dds.powerguard"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.bestoko.dds.powerguard"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    compileOnly(project(":xposed-stub"))
}
