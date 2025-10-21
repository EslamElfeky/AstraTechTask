plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.atratechproject"
    compileSdk {
        version = release(36)
    }

    buildTypes {
        debug {
            buildConfigField ("boolean", "DEBUG", "true")
            buildConfigField("String", "BASE_URL", "\"http://taskapi.astra-tech.net/api/\"")
            buildConfigField("String","ALL_POSTS_ENDPOINT", "\"blogs\"")
            buildConfigField("String","SHOE_POST_ENDPOINT", "\"blogs/show\"")
            buildConfigField("String","STORE_POST_ENDPOINT", "\"blogs/store\"")
            buildConfigField("String","UPDATE_POST_ENDPOINT", "\"blogs/update\"")
            buildConfigField("String","DELETE_POST_ENDPOINT", "\"blogs/delete\"")
        }
        release {
            buildConfigField ("boolean", "RELEASE", "true")
            buildConfigField("String", "BASE_URL", "\"http://taskapi.astra-tech.net/api/\"")
            buildConfigField("String","ALL_POSTS_ENDPOINT", "\"blogs\"")
            buildConfigField("String","SHOE_POST_ENDPOINT", "\"blogs/show\"")
            buildConfigField("String","STORE_POST_ENDPOINT", "\"blogs/store\"")
            buildConfigField("String","UPDATE_POST_ENDPOINT", "\"blogs/update\"")
            buildConfigField("String","DELETE_POST_ENDPOINT", "\"blogs/delete\"")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    defaultConfig {
        applicationId = "com.example.atratechproject"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11



    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true

    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)



    // --- Navigation Compose ---
    implementation(libs.androidx.navigation.compose)

    // --- Hilt (Dependency Injection) ---
    implementation(libs.hilt.android)
    implementation(libs.androidx.constraintlayout.core)
    ksp(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // --- Retrofit + OkHttp ---
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("com.squareup.okio:okio:3.6.0")

    // --- Coil (Image Loading for Compose) ---
    implementation(libs.coil.compose)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}