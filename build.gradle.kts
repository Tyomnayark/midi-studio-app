// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.jetbrains.kotlin.android) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.dagger.hilt) apply false
    alias(libs.plugins.jetbrains.kotlin.kapt) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
}

// Hilt 2.61's kapt annotation processor bundles kotlin-metadata-jvm 2.3.21, which can
// only read metadata up to format version 2.4.0. Kotlin 2.5.0 emits 2.5.0 metadata, so
// without this force, Hilt's kapt step fails on any @HiltViewModel/@AndroidEntryPoint
// class. See https://github.com/google/dagger/issues/5415.
subprojects {
    configurations.all {
        resolutionStrategy {
            force("org.jetbrains.kotlin:kotlin-metadata-jvm:${libs.versions.kotlin.get()}")
        }
    }
}
