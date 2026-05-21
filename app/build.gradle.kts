plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.clevertaplogindemo"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.clevertaplogindemo"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        multiDexEnabled = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.multidex:multidex:2.0.1")

    // CleverTap Android SDK
    implementation("com.clevertap.android:clevertap-android-sdk:7.0.2")
    implementation("androidx.work:work-runtime:2.9.1") // Required for CleverTap push templates / scheduling
    implementation("com.github.bumptech.glide:glide:4.16.0")   // Required for CleverTap rich push / in-app images
    implementation("androidx.viewpager:viewpager:1.0.0")       // Required for CleverTap in-app

    // Firebase Cloud Messaging (push notifications)
    implementation(platform("com.google.firebase:firebase-bom:33.1.2"))
    implementation("com.google.firebase:firebase-messaging")

    // AndroidX install referrer (recommended by CleverTap)
    implementation("com.android.installreferrer:installreferrer:2.2")
}
