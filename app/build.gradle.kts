import org.jetbrains.kotlin.gradle.dsl.JvmTarget

import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.jetbrains.kotlin.compose.compiler)
    alias(libs.plugins.dagger.hilt)
    alias(libs.plugins.jetbrains.kotlin.kapt)
    alias(libs.plugins.realm)
}
val debug = "debug"
val release = "release"

val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
val hasReleaseKeystore = keystorePropertiesFile.exists()
if (hasReleaseKeystore) {
    keystorePropertiesFile.inputStream().use { keystoreProperties.load(it) }
}

android {

    namespace = "com.tyom.notestudio"
    compileSdk = 37
    compileSdkMinor = 2

    signingConfigs {
        if (hasReleaseKeystore) {
            register("for_release") {
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
            }
        }
    }

    defaultConfig {
        applicationId = "com.tyom.notestudio"
        minSdk = 24
        targetSdk = 37
        versionCode = 2
        versionName = "1.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
            useSupportLibrary = true
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    buildTypes {
        release {
            isMinifyEnabled = true
//            postprocessing.isRemoveUnusedCode = false
//            postprocessing.isRemoveUnusedResources = false
//            postprocessing.isOptimizeCode = true
            proguardFiles("proguard-rules.pro")
            buildConfigField("String", "TYPE", "\"${release}\"")
            if (hasReleaseKeystore) {
                signingConfig = signingConfigs.getByName("for_release")
            }
        }
        debug {

            isMinifyEnabled = false
            isShrinkResources = false
            isJniDebuggable = true
            isDebuggable = true
            proguardFiles("proguard-rules.pro")
            buildConfigField("String", "TYPE", "\"${debug}\"")
        }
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
    packaging {
        resources {
            excludes += setOf(
                "/META-INF/{AL2.0,LGPL2.1}",
                "META-INF/gradle/incremental.annotation.processors"
            )
        }
    }

    applicationVariants.all {
        val variant = this
        when (variant.baseName) {
            "$debug" -> variant.resValue("string", "app_name", "debug $versionName")
        }
    }
}

kapt {
    correctErrorTypes = true
}

dependencies {
    implementation(project(":core_utils"))
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":feature_main"))

    implementation(libs.firebase.common.ktx)
    implementation(libs.play.services.measurement.api)

    kapt(libs.dagger.hilt.compiler)
    implementation(libs.dagger.hilt)
    implementation(libs.dagger.hilt.compose)

    implementation(libs.realm)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.lifecycle.runtime.compose.android)
    implementation(libs.androidx.appcompat)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.ui.test.junit4)
}