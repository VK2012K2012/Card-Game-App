# Card Game Hub — Baseline Profile & Compose 1.13 Guide

All core Material 3 1.5.0 stable, Compose BOM `2026.12.00` (Compose 1.13.1), `core-ktx 1.20.0`, `profileinstaller 1.4.1`, R8 full mode, edge-to-edge, `MotionScheme.expressive()`, and `CapturedAnimatedVisibility` updates are already applied in the app code.

## 1. Build & Verify Locally

```bash
./gradlew clean :app:testDebugUnitTest :app:assembleRelease
```

## 2. Generate a Baseline Profile (optional module)

In Android Studio: **File → New → New Module → Baseline Profile Generator** (target `:app`), then record:
- Cold start into `HomeHubScreen`
- Opening the inline game menu (`play-menu-arrow`)
- Starting a local Durak match (`primary-play`)
- Navigating to `Stats` and `Settings`

`androidx.profileinstaller:profileinstaller:1.4.1` is already added to `app/build.gradle.kts`, so generated profiles apply automatically on release installs.

## 3. Ready-to-Add Compose 1.13 Enhancements

- **`MorphPolygonShape` / `PolygonShape`:** replace static `RoundedCornerShape(5.dp)` on trump star badges or active turn indicators with a draw-phase morph from `PolygonShape.circle()` to `PolygonShape.star(...)`.
- **Progressive Blur on Dialogs:** configure `blurBehindRadius`, `scrimAlpha`, and `windowShape` on `DialogProperties` for `AlertDialog` and onboarding dialogs when `WindowInfo.isCrossWindowBlurEnabled` is true.
- **`FlexBox` / `Grid`:** migrate the remaining `FlowRow` calls in `DurakGameScreen.kt` (line 183) and `CardGameSessionScreen.kt` (lines 358, 365) to stable Compose 1.13 `FlexBox` layouts for responsive multi-device spacing.
- **`computedStateOf` & `LazyLayoutCacheWindow`:** use `computedStateOf` for lightweight boolean button-enablement checks and attach `LazyLayoutCacheWindow` on `StatisticsScreen`'s `LazyColumn` for smoother scrolling with larger match histories.
- **Recomposition Tracing in Perfetto:** enable briefly while profiling bot turns to pinpoint any remaining unnecessary recompositions, then disable before shipping release builds.
