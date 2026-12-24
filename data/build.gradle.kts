import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.dagger.hilt)
    alias(libs.plugins.realm)
}

android {
    namespace = "com.tyom.model"
    compileSdk = 37
    compileSdkMinor = 2
    packagingOptions {
        resources {
            excludes += setOf("META-INF/gradle/incremental.annotation.processors")
        }
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }
    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        // Realm's Gradle plugin hardcodes the Kotlin compiler's jvmTarget to 1.8
        // (https://github.com/realm/realm-kotlin/issues/887), so Java target here
        // must match or compileDebugKotlin/compileDebugJavaWithJavac disagree.
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
        }
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":core_utils"))
    implementation(project(":core_ui"))
    implementation(libs.realm)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    testImplementation(libs.mockk)
    androidTestImplementation(libs.android.mockk)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui.graphics)

    implementation(libs.com.google.code.gson)
    implementation(libs.dagger.hilt)
    implementation(libs.dagger.hilt.compiler)
}