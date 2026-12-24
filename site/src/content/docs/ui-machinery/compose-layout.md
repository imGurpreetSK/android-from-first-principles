---
title: "Compose layout & modifiers"
section: UI Machinery
sidebar:
  order: 4
checked:
  android: 17
  aosp: android-17.0.0_r1
  libraries: { "androidx.compose.ui:ui": "1.13.1", "androidx.compose.ui:ui-unit": "1.13.1", "androidx.compose.foundation:foundation-layout": "1.13.1" }
sources:
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/Modifier.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/ModifierNodeElement.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/NodeChain.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/LayoutNode.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/NodeCoordinator.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/LayoutModifierNodeCoordinator.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/InnerNodeCoordinator.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/MeasurePassDelegate.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/LayoutNodeLayoutDelegate.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/MeasureAndLayoutDelegate.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/androidMain/kotlin/androidx/compose/ui/platform/AndroidComposeView.android.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/layout/Layout.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/layout/MeasurePolicy.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/layout/Measurable.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/layout/Placeable.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/layout/LayoutModifier.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/LayoutModifierNode.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui-unit/src/commonMain/kotlin/androidx/compose/ui/unit/Constraints.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/Padding.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/Size.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/RowColumnMeasurePolicy.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/ui/ui/src/commonMain/kotlin/androidx/compose/ui/node/ParentDataModifierNode.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/Row.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/RowColumnImpl.kt
  - https://android.googlesource.com/platform/frameworks/support/+/baec1a2224f4776c726619546fdf561d8ea17fa0/compose/foundation/foundation-layout/src/commonMain/kotlin/androidx/compose/foundation/layout/Intrinsic.kt
  - https://developer.android.com/develop/ui/compose/phases
  - https://developer.android.com/develop/ui/compose/layouts/constraints-modifiers
  - https://developer.android.com/develop/ui/compose/layouts/intrinsic-measurements
  - https://developer.android.com/about/versions/15/behavior-changes-15
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-15.0.0_r1/core/java/com/android/internal/policy/PhoneWindow.java
  - https://android.googlesource.com/platform/frameworks/base/+/refs/tags/android-16.0.0_r1/core/java/com/android/internal/policy/PhoneWindow.java
  - https://developer.android.com/about/versions/16/behavior-changes-16
rebuild: true
device: false
drafted: ai
edited_by: Gurpreet Singh
---
