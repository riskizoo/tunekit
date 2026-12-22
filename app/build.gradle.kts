plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "dev.tunekit.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "dev.tunekit.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 2
        versionName = "0.1.1"
    }

    buildFeatures {
        aidl = true
    }

    packaging {
        resources {
            pickFirsts += "META-INF/*"
        }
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
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")
    // JNA wajib @aar di Android agar libjnidispatch.so per-ABI masuk APK
    // (versi jar bikin UnsatisfiedLinkError: com/sun/jna/android-x86-64/libjnidispatch.so).
    implementation("net.java.dev.jna:jna:5.14.0@aar")
    implementation("net.java.dev.jna:jna-platform:5.14.0@jar")
}
