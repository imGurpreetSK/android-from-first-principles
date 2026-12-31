---
title: "Testing"
section: Production
sidebar:
  order: 8
checked:
  android: 17
  aosp: android-17.0.0_r1
  libraries: { agp: "9.5.0", androidx.test.espresso: "3.7.0", androidx.test.orchestrator: "1.6.1", androidx.test.runner: "1.7.0", kotlinx.coroutines: "1.11.0" }
  emulator: { image: "system-images;android-37.0;google_apis;arm64-v8a", revision: 8 }
sources:
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/app/Instrumentation.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/app/ActivityThread.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/app/LoadedApk.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/am/ActivityManagerService.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/cmds/am/src/com/android/commands/am/Instrument.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/cmds/am/src/com/android/commands/am/Am.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/am/ProcessRecord.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/wm/BackgroundLaunchProcessController.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/app/UiAutomationConnection.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/os/TestLooperManager.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-16.0.0_r1/core/java/android/os/TestLooperManager.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-15.0.0_r20/core/java/android/os/TestLooperManager.java
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/builder/src/main/java/com/android/builder/testing/MockableJarGenerator.java
  - https://github.com/android/android-test/blob/axt_2025_07_30_stable/espresso/core/java/androidx/test/espresso/base/UiControllerImpl.java
  - https://github.com/android/android-test/blob/axt_2025_07_30_stable/espresso/core/java/androidx/test/espresso/base/Interrogator.java
  - https://github.com/android/android-test/blob/axt_2025_07_30_stable/espresso/core/java/androidx/test/espresso/base/TestLooperManagerCompat.java
  - https://github.com/android/android-test/blob/axt_2025_07_30_stable/espresso/core/java/androidx/test/espresso/base/IdlingResourceRegistry.java
  - https://github.com/android/android-test/blob/axt_2025_07_30_stable/runner/android_junit_runner/java/androidx/test/runner/AndroidJUnitRunner.java
  - https://github.com/android/android-test/blob/axt_2025_07_31_stable/runner/android_test_orchestrator/java/androidx/test/orchestrator/TestRunnable.java
  - https://github.com/Kotlin/kotlinx.coroutines/blob/1.11.0/kotlinx-coroutines-test/common/src/TestCoroutineScheduler.kt
  - https://github.com/Kotlin/kotlinx.coroutines/blob/1.11.0/kotlinx-coroutines-test/common/src/TestBuilders.kt
  - https://github.com/Kotlin/kotlinx.coroutines/blob/1.11.0/kotlinx-coroutines-test/common/src/TestDispatchers.kt
  - https://developer.android.com/training/testing/fundamentals
  - https://developer.android.com/training/testing/local-tests
  - https://developer.android.com/training/testing/local-tests/robolectric
  - https://developer.android.com/training/testing/instrumented-tests
  - https://developer.android.com/training/testing/instrumented-tests/stability
  - https://developer.android.com/training/testing/instrumented-tests/androidx-test-libraries/runner
  - https://developer.android.com/training/testing/espresso
  - https://developer.android.com/training/testing/espresso/idling-resource
  - https://developer.android.com/kotlin/coroutines/test
  - https://developer.android.com/develop/ui/compose/testing/synchronization
  - https://developer.android.com/about/versions/17/changes/messagequeue
  - https://developer.android.com/about/versions/17/behavior-changes-17
  - https://developer.android.com/about/versions/12/behavior-changes-all
  - https://developer.android.com/jetpack/androidx/releases/test
rebuild: true
device: true
drafted: ai
edited_by: Gurpreet Singh
---
