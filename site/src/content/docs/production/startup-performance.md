---
title: "Startup & performance (ART, R8, profiles)"
section: Production
sidebar:
  order: 3
checked:
  android: 17
  aosp: android-17.0.0_r1
  libraries: { r8: "9.5.28", profileinstaller: "1.4.1", agp: "9.5.0" }
  emulator: { image: "system-images;android-37.0;google_apis;arm64-v8a", revision: 8 }
sources:
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/runtime/art_method.h
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/runtime/jit/jit.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/runtime/jit/profile_saver.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/runtime/startup_completed_task.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/runtime/runtime_image.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-14.0.0_r1/runtime/startup_completed_task.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libprofile/profile/profile_compilation_info.h
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/profman/profile_assistant.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartbase/base/compiler_filter.h
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/ReasonMapping.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/Dexopter.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/utils/Utils.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/PrimaryDexUtils.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/artd/artd.cc
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/DexMetadataHelper.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/BackgroundDexoptJob.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/ArtShellCommand.java
  - https://android.googlesource.com/platform/art/+/refs/tags/android-17.0.0_r1/libartservice/service/java/com/android/server/art/DumpHelper.java
  - https://android.googlesource.com/platform/build/+/refs/tags/android-17.0.0_r1/target/product/runtime_libart.mk
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/DexOptHelper.java
  - https://android.googlesource.com/platform/build/+/refs/tags/android-14.0.0_r1/target/product/runtime_libart.mk
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-14.0.0_r1/services/core/java/com/android/server/pm/DexOptHelper.java
  - https://r8.googlesource.com/r8/+/refs/tags/9.5.28/src/main/java/com/android/tools/r8/Version.java
  - https://r8.googlesource.com/r8/+/refs/tags/9.5.28/src/main/java/com/android/tools/r8/shaking/Enqueuer.java
  - https://r8.googlesource.com/r8/+/refs/tags/9.5.28/src/main/java/com/android/tools/r8/dex/distribution/PackageSplitPopulator.java
  - https://r8.googlesource.com/r8/+/refs/tags/9.5.28/src/main/java/com/android/tools/r8/profile/art/ArtProfile.java
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/tasks/InstallVariantTask.java
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/utils/DefaultDeviceApkOutput.kt
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/utils/InstallApkUtils.kt
  - https://android.googlesource.com/platform/frameworks/support/+/7f64d624bc8d619b4f6915bfba4d15f824b44aa1/profileinstaller/profileinstaller/src/main/java/androidx/profileinstaller/ProfileInstaller.java
  - https://android.googlesource.com/platform/frameworks/support/+/7f64d624bc8d619b4f6915bfba4d15f824b44aa1/profileinstaller/profileinstaller/src/main/java/androidx/profileinstaller/ProfileInstallerInitializer.java
  - https://android.googlesource.com/platform/frameworks/support/+/7f64d624bc8d619b4f6915bfba4d15f824b44aa1/profileinstaller/profileinstaller/src/main/java/androidx/profileinstaller/ProfileInstallReceiver.java
  - https://android.googlesource.com/platform/frameworks/support/+/7f64d624bc8d619b4f6915bfba4d15f824b44aa1/profileinstaller/profileinstaller/src/main/AndroidManifest.xml
  - https://android.googlesource.com/platform/frameworks/support/+/7f64d624bc8d619b4f6915bfba4d15f824b44aa1/profileinstaller/profileinstaller/src/main/java/androidx/profileinstaller/DeviceProfileWriter.java
  - https://source.android.com/docs/core/runtime/configure
  - https://source.android.com/docs/core/runtime/jit-compiler
  - https://developer.android.com/topic/performance/baselineprofiles/overview
  - https://developer.android.com/topic/performance/baselineprofiles/manually-create-measure
  - https://developer.android.com/topic/performance/startupprofiles/dex-layout-optimizations
  - https://developer.android.com/topic/performance/app-optimization/enable-app-optimization
  - https://developer.android.com/topic/performance/app-optimization/keep-rules-overview
  - https://developer.android.com/topic/performance/issues/launch-time
  - https://developer.android.com/about/versions/10/behavior-changes-10
  - https://developer.android.com/about/versions/16/behavior-changes-all
rebuild: true
device: true
drafted: ai
edited_by: Gurpreet Singh
---
