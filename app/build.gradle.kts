plugins {
    id("com.android.application")
}

android {
    namespace = "com.mbisecad.fdt.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.mbisecad.fdt.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 3
        versionName = "1.0.2"
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":engine"))
}
