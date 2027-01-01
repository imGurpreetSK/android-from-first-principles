plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "io.github.imgurpreetsk.afp.launchapp"
    compileSdk = libs.versions.compileSdk.get().toInt()
    // By default, AGP 9 adds the Kotlin compile task and the Kotlin standard library. The app is in Java, so this setting removes them. Thus the app has no dependencies.
    enableKotlin = false

    defaultConfig {
        applicationId = "io.github.imgurpreetsk.afp.launchapp"
        // Chapters show the differences back to Android 10 (API level 29).
        minSdk = 29
    }

    // Device prompts run the release build, so the cold start has no JDWP or CheckJNI. The debug key lets the reader install it.
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    // launchPath is the app of all Section 1 chapters. Each other flavor is the app of one chapter.
    flavorDimensions += "chapter"
    productFlavors {
        // After Section 1 ships, do not change src/main, defaultConfig, the release build type or this flavor. All of them build the Section 1 app.
        create("launchPath") {
            dimension = "chapter"
            isDefault = true
            // The captured Section 1 output depends on targetSdk. Do not change it.
            targetSdk = 37
        }
        // The app of the config-changes chapter. Its device prompts run this flavor.
        create("configChanges") {
            dimension = "chapter"
            // A separate application ID, so that this app installs next to launchPath.
            applicationIdSuffix = ".configChanges"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the process-death chapter. Its device prompts run installProcessDeathRelease.
        create("processDeath") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".processDeath"
            // The API level of the Android 17 baseline of the chapter.
            targetSdk = 37
        }
        // The app of the dependency-injection chapter. Its manifest replaces the AppComponentFactory of the app.
        create("dependencyInjection") {
            dimension = "chapter"
            applicationIdSuffix = ".dependencyInjection"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the threads-and-anr chapter. Its device prompts run installThreadsAndAnrRelease.
        create("threadsAndAnr") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".threadsAndAnr"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the coroutines chapter. Its device prompts run installCoroutinesRelease.
        create("coroutines") {
            dimension = "chapter"
            applicationIdSuffix = ".coroutines"
            // The API level of the Android 17 baseline of the chapter.
            targetSdk = 37
        }
        // The app of the views chapter. Its device prompts run installViewsRelease.
        create("views") {
            dimension = "chapter"
            applicationIdSuffix = ".views"
            // The API level of the Android 17 baseline of the chapter.
            targetSdk = 37
        }
        // The app of the rendering-pipeline chapter. Its device prompts run installRenderingPipelineRelease.
        create("renderingPipeline") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".renderingPipeline"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the touch-dispatch chapter. Its device prompts run installTouchDispatchRelease.
        create("touchDispatch") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".touchDispatch"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the sqlite-and-room chapter. Its device prompts run installSqliteAndRoomRelease.
        create("sqliteAndRoom") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".sqliteAndRoom"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the networking chapter. Its device prompts run installNetworkingRelease.
        create("networking") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".networking"
            // The cleartext default of the platform depends on targetSdk. The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the background-work chapter. Its device prompts run installBackgroundWorkRelease.
        create("backgroundWork") {
            dimension = "chapter"
            applicationIdSuffix = ".backgroundWork"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the files-and-datastore chapter. Its device prompts run installFilesAndDatastoreRelease.
        create("filesAndDatastore") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".filesAndDatastore"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the images-and-memory chapter. Its device prompts run installImagesAndMemoryRelease.
        create("imagesAndMemory") {
            dimension = "chapter"
            applicationIdSuffix = ".imagesAndMemory"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the security-permissions chapter. Its device prompts run installSecurityPermissionsRelease.
        create("securityPermissions") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".securityPermissions"
            // The baseline of the chapter is Android 17 (API level 37). At 37, the split from INTERNET to ACCESS_LOCAL_NETWORK does not apply.
            targetSdk = 37
        }
        // The app of the observability chapter. Its device prompts run installObservabilityRelease.
        create("observability") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".observability"
            // ApplicationExitInfo, setProcessStateSummary and getHistoricalProcessExitReasons need API level 30.
            minSdk = 30
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the tracing chapter. Its device prompts run installTracingRelease.
        create("tracing") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".tracing"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the memory-leaks chapter. Its device prompts run installMemoryLeaksRelease.
        create("memoryLeaks") {
            dimension = "chapter"
            applicationIdSuffix = ".memoryLeaks"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the startup-performance chapter. Its device prompts run installStartupPerformanceRelease. Its Baseline Profile rules are in src/startupPerformance/baselineProfiles/.
        create("startupPerformance") {
            dimension = "chapter"
            applicationIdSuffix = ".startupPerformance"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the toolchain-versions chapter. Its device prompts run installToolchainVersionsRelease.
        create("toolchainVersions") {
            dimension = "chapter"
            // A separate package, so that the am compat overrides of the chapter never change launchPath.
            applicationIdSuffix = ".toolchainVersions"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the testing chapter. Its device prompts run installInstrumentedTestingRelease.
        // AGP rejects a flavor name that starts with "test", so the name is not the chapter slug.
        create("instrumentedTesting") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath.
            applicationIdSuffix = ".instrumentedTesting"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
        // The app of the ci-cd chapter. Its device prompts sign the release APK of this flavor again with other keys.
        create("ciCd") {
            dimension = "chapter"
            // The suffix lets the flavor install next to launchPath, so the key changes do not touch launchPath.
            applicationIdSuffix = ".ciCd"
            // The baseline of the chapter is Android 17 (API level 37).
            targetSdk = 37
        }
    }
}

dependencies {
    // The versions of the checked stamp of the config-changes chapter.
    "configChangesImplementation"("androidx.activity:activity:1.13.0")
    "configChangesImplementation"("androidx.lifecycle:lifecycle-viewmodel:2.11.0")
    // The versions of the checked stamp of the coroutines chapter. kotlinx-coroutines 1.11.0 asks for kotlin-stdlib 2.2.20, so the second line sets 2.4.21.
    "coroutinesImplementation"("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    "coroutinesImplementation"("org.jetbrains.kotlin:kotlin-stdlib:2.4.21")
    // The version of the checked stamp of the networking chapter.
    "networkingImplementation"("com.squareup.okhttp3:okhttp:5.5.1")
    // The version of the checked stamp of the background-work chapter.
    "backgroundWorkImplementation"("androidx.work:work-runtime:2.12.0")
    // The version of the checked stamp of the files-and-datastore chapter. datastore-preferences 1.3.0 asks for kotlin-stdlib 2.2.20, so the second line sets 2.4.21, the Kotlin version of samples/.
    "filesAndDatastoreImplementation"("androidx.datastore:datastore-preferences:1.3.0")
    "filesAndDatastoreImplementation"("org.jetbrains.kotlin:kotlin-stdlib:2.4.21")
    // The version of the checked stamp of the startup-performance chapter.
    "startupPerformanceImplementation"("androidx.profileinstaller:profileinstaller:1.4.1")
}
