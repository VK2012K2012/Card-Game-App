# Card Game Hub

&lt;p align=&quot;center&quot;&gt;
  A modern, offline-first Android card game collection built with &lt;strong&gt;Jetpack Compose&lt;/strong&gt; and &lt;strong&gt;Material 3 Expressive&lt;/strong&gt;.
&lt;/p&gt;

&lt;p align=&quot;center&quot;&gt;
  &lt;a href=&quot;https://github.com/VK2012K2012/Card-Game-App/releases/latest&quot;&gt;
    &lt;img src=&quot;https://img.shields.io/github/v/release/VK2012K2012/Card-Game-App?style=flat-square&amp;label=Release&quot; alt=&quot;Latest Release&quot;&gt;
  &lt;/a&gt;
  &lt;img src=&quot;https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=flat-square&amp;logo=kotlin&amp;logoColor=white&quot; alt=&quot;Kotlin&quot;&gt;
  &lt;img src=&quot;https://img.shields.io/badge/Compose-1.13.1-4285F4?style=flat-square&amp;logo=jetpackcompose&amp;logoColor=white&quot; alt=&quot;Jetpack Compose&quot;&gt;
  &lt;img src=&quot;https://img.shields.io/badge/Material%203-1.5.0-6750A4?style=flat-square&quot; alt=&quot;Material 3&quot;&gt;
  &lt;img src=&quot;https://img.shields.io/badge/Android-7.0%2B%20(API%2024%E2%80%9337)-3DDC84?style=flat-square&amp;logo=android&amp;logoColor=white&quot; alt=&quot;Android API&quot;&gt;
&lt;/p&gt;

**Card Game Hub** brings classic card games together in a single, clean, ad-free Android app with tactile animations, deep Material 3 customization, local match history, and full offline play.

## Download

Grab the latest signed APK from [GitHub Releases](https://www.google.com/search?q=https%3A%2F%2Fgithub.com%2FVK2012K2012%2FCard-Game-App%2Freleases%2Flatest).

> The app also includes a built-in updater in **Settings → App → About** that checks GitHub Releases directly and shows live download progress.

## Included Games

| Game | Players | Highlights |
| :--- | :---: | :--- |
| **Durak** | 2–4 | 4 modes: **Standard (Throw-in)**, **Classic (1v1)**, **Transfer**, and **No Trump** |
| **Crazy Eights** | 2–4 | Wild 8s with suit selection and dynamic draw-pile reshuffling |
| **War** | 2–4 | Fast reveal battles with tie wars |
| **Go Fish** | 2–5 | Collect 4-of-a-kind books against local bots or friends |
| **Blackjack** | 1–4 | Classic 21 against the dealer with natural blackjack detection |
| **Hearts** | 3–4 | Trick-taking with hearts-broken rules, Q♠ penalty, and Shoot the Moon |
| **Spades** | 2–4 | Permanent trump suit trick-taking |
| **Solitaire** *(v1.4+)* | 1 | Classic Klondike with stock/waste, foundations, and undo stack |
| **Last Card** *(v1.4+)* | 2–4 | Fast action shedding with wild 8s, stackable +2s, reverses, and skips |

## Features

- **Native Material 3 Expressive UI**: Built exclusively with stable Compose `1.13.1` and Material 3 `1.5.0` APIs, smooth spring motion physics, edge-to-edge layout, and expressive typography.
- **Deep Visual Customization**:
  - Separate **Theme Mode** (`System` / `Light` / `Dark`) and **Colors** controls
  - Independent **AMOLED pure black** and **Monochrome (B&W)** toggles
  - Soft pastel Material 3 palettes plus a custom HSV color picker
  - **Google Sans Flex** variable font with an option to switch to the system default font
  - Subtle **haptic feedback** levels (0–3) and configurable animation speed
- **Offline-First & Private**: No ads, no tracking, no accounts required. All game state and match history stay locally on your device via Room.
- **Backup & Restore**: Export and restore your settings and match history anytime using `.cghbackup` files.
- **Multilingual**: Available in **English**, **Українська**, **Polski**, **Deutsch**, **Español**, **Français**, and **Italiano**.

## Tech Stack

| Layer | Library / Version |
| :--- | :--- |
| Language & Compiler | Kotlin `2.2.10`, KSP `2.3.11`, AGP `9.3.0` |
| UI Framework | Jetpack Compose BOM `2026.12.00` (Compose `1.13.1`), Material 3 `1.5.0` |
| Architecture & Lifecycle | `lifecycle` `2.11.0`, `activity-compose` `1.13.0`, `kotlinx-coroutines` `1.10.2` |
| Persistence | Room `2.8.4` with exported schemas & migration tests |
| Performance | `profileinstaller` `1.4.1`, R8 full mode with resource shrinking |

## Project Structure

```text
app/src/main/java/com/example/
├── cardgames/      # Game catalog, deck utilities, and per-game rule engines
├── durak/          # Durak game engine, card models, and offline bot AI
├── data/           # Room database, DAO, JSON state codec, and backup manager
├── multiplayer/    # Transport-agnostic P2P protocol scaffold (v1.4+)
├── update/         # GitHub Releases update checker
└── ui/
    ├── components/ # Reusable cards, table felt, haptics, and action buttons
    ├── screens/    # Home hub, game tables, onboarding, statistics, and settings
    ├── theme/      # Material 3 palettes, typography, shapes, and preferences
    └── viewmodel/  # Game and UI state coordination
```

## Building from Source

1. Clone the repository:
   ```bash
   git clone https://github.com/VK2012K2012/Card-Game-App.git
   cd Card-Game-App
   ```
2. Run unit tests and assemble a debug APK:
   ```bash
   ./gradlew testDebugUnitTest assembleDebug
   ```
3. To build a signed release APK, configure these environment variables (stored safely in GitHub Actions Secrets for CI builds):
   - `ANDROID_KEYSTORE_PATH`
   - `ANDROID_KEYSTORE_PASSWORD`
   - `ANDROID_KEY_ALIAS`
   - `ANDROID_KEY_PASSWORD`

## Roadmap

- Expanded statistics, win streaks, and achievements
- Card back styles and optional 4-color suit deck for improved readability
- Local offline multiplayer over Wi-Fi Direct / Nearby Connections
- Adaptive two-pane layouts for tablets and foldables

## Disclaimer

This is an independent open-source project built for fun and learning. All card games are implemented natively for offline play.
