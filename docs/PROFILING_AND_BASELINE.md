# Baseline Profiles & Recomposition Tracing

This project already ships with:
- `androidx.profileinstaller:profileinstaller:1.4.1`
- R8 full-mode optimization enabled for release builds
- Compose `1.13.1` (`composeBom = 2026.12.00`) and Material 3 `1.5.0` stable

## 1. Generating a real Baseline Profile (requires Android Studio + device/emulator)
1. Open the project in Android Studio.
2. Select **File → New → New Module → Baseline Profile Generator** (targeting `:app`).
3. Record a startup + first-hand critical user journey:
   - Launch `MainActivity`
   - Open `DurakGameScreen` and tap cards in the hand tray
   - Open `StatisticsScreen` and scroll recent matches
4. Run the generated `:baselineprofile` Gradle task against a connected Android device (API 33+ or rooted emulator).
5. Commit the generated `baseline-prof.txt` under `app/src/main/baselineProfiles/`.

## 2. Recomposition Tracing in Perfetto (debug builds only)
Do **not** leave tracing enabled in release APKs. To inspect unnecessary recompositions during bot turns:
1. Build and install a `debug` build on a connected device.
2. Open **Android Studio Profiler → CPU → System Trace** (or record directly in Perfetto with Compose Tracing enabled).
3. Play a few rounds of Durak and inspect `DurakGameScreen` / `AdaptiveHandRow` recomposition slices.
