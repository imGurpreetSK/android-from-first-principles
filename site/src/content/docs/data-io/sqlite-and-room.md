---
title: "SQLite & Room"
section: Data & I/O
sidebar:
  order: 2
checked:
  android: 17
  aosp: android-17.0.0_r1
  libraries: { androidx.room: "2.8.5" }
  emulator: { image: "system-images;android-37.0;google_apis;arm64-v8a", revision: 8 }
sources:
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteDatabase.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-15.0.0_r1/core/java/android/database/sqlite/SQLiteDatabase.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteConnectionPool.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteSession.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteConnection.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteDatabaseConfiguration.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteGlobal.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/res/res/values/config.xml
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-17.0.0_r1/core/java/android/database/sqlite/SQLiteOpenHelper.java
  - https://android.googlesource.com/platform/external/sqlite/+/refs/tags/android-17.0.0_r1/dist/Android.bp
  - https://android.googlesource.com/platform/build/release/+/refs/tags/android-17.0.0_r1/flag_values/cp1a/RELEASE_PACKAGE_LIBSQLITE3.textproto
  - https://android.googlesource.com/platform/build/release/+/refs/tags/android-17.0.0_r1/release_configs/cp2a.textproto
  - https://android.googlesource.com/platform/build/+/refs/tags/android-17.0.0_r1/core/build_id.mk
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/commonMain/kotlin/androidx/room/RoomConnectionManager.kt
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/androidMain/kotlin/androidx/room/RoomConnectionManager.android.kt
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/androidMain/kotlin/androidx/room/RoomDatabase.android.kt
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/commonMain/kotlin/androidx/room/InvalidationTracker.kt
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/commonMain/kotlin/androidx/room/util/DBUtil.kt
  - https://android.googlesource.com/platform/frameworks/support/+/b0fa397b49a0c6614fed04cec9dee0ec01f6b3a3/room/room-runtime/src/commonMain/kotlin/androidx/room/coroutines/FlowBuilder.kt
  - https://developer.android.com/jetpack/androidx/releases/room
rebuild: true
device: true
drafted: ai
edited_by: Gurpreet Singh
---
