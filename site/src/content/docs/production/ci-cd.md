---
title: "CI/CD: signing, bundles, release"
section: Production
sidebar:
  order: 9
checked:
  android: 17
  aosp: android-17.0.0_r1
  libraries: { agp: "9.5.0", bundletool: "1.18.3" }
  emulator: { image: "system-images;android-37.0;google_apis;arm64-v8a", revision: 8 }
sources:
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/PackageManagerServiceUtils.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/InstallPackageHelper.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/content/pm/SigningDetails.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/util/apk/ApkSignatureVerifier.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/util/apk/ApkSignatureSchemeV3Verifier.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-13.0.0_r1/core/java/android/util/apk/ApkSignatureSchemeV3Verifier.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-11.0.0_r1/core/java/android/util/apk/ApkSignatureVerifier.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/PackageInstallerSession.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/Settings.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/PackageSignatures.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/services/core/java/com/android/server/pm/PackageManagerShellCommand.java
  - https://android.googlesource.com/platform/build/release/+/refs/tags/android-17.0.0_r1/aconfig/cp2a/android.security/apk_pqc_hybrid_signing_flag_values.textproto
  - https://android.googlesource.com/platform/tools/apksig/+/refs/tags/android-17.0.0_r1/src/main/java/com/android/apksig/SigningCertificateLineage.java
  - https://android.googlesource.com/platform/tools/apksig/+/refs/tags/android-17.0.0_r1/src/apksigner/java/com/android/apksigner/help_sign.txt
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/tasks/FinalizeBundleTask.kt
  - https://android.googlesource.com/platform/tools/base/+/refs/tags/studio-2026.2.2/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/tasks/ValidateSigningTask.kt
  - https://github.com/google/bundletool/blob/1.18.3/src/main/java/com/android/tools/build/bundletool/commands/BuildApksCommand.java
  - https://github.com/google/bundletool/blob/1.18.3/src/main/java/com/android/tools/build/bundletool/commands/DebugKeystoreUtils.java
  - https://github.com/google/bundletool/blob/1.18.3/src/main/java/com/android/tools/build/bundletool/commands/InstallApksCommand.java
  - https://developer.android.com/about/versions/11/behavior-changes-11
  - https://source.android.com/docs/security/features/apksigning
  - https://source.android.com/docs/security/features/apksigning/v3
  - https://source.android.com/docs/security/features/apksigning/v3-1
  - https://source.android.com/docs/security/features/apksigning/v3-2
  - https://developer.android.com/tools/apksigner
  - https://developer.android.com/studio/publish/app-signing
  - https://developer.android.com/build/build-variants
  - https://developer.android.com/build/building-cmdline
  - https://developer.android.com/guide/app-bundle
  - https://developer.android.com/guide/app-bundle/app-bundle-format
  - https://developer.android.com/tools/bundletool
  - https://developer.android.com/studio/publish/versioning
  - https://support.google.com/googleplay/android-developer/answer/9842756
  - https://support.google.com/googleplay/android-developer/answer/9859348
  - https://support.google.com/googleplay/android-developer/answer/6346149
  - https://developers.google.com/android-publisher/api-ref/rest
  - https://developers.google.com/android-publisher/api-ref/rest/v3/edits.tracks
rebuild: true
device: true
drafted: ai
edited_by: Gurpreet Singh
---
