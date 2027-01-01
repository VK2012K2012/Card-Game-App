# Card Game Hub — Open Card-Game AI Model (`cgh-durak-evaluator`)

This folder hosts the **specialized, compact on-device evaluation model** for Card Game Hub.
It is intentionally **not bundled inside the APK** so the app stays lightweight on low-storage devices.

## How it works in the app
- Turning **AI Move Coach ON** in *Settings* downloads the latest model defined in `manifest.json` directly into app-private storage (`filesDir/ai_coach/`).
- Turning **AI Move Coach OFF** automatically removes the downloaded model to free space.
- Whenever *Settings* opens while the coach is enabled, the app checks `manifest.json` for a newer model version — just like in-app updates.
- All move analysis runs **100% locally on the phone** with zero cloud calls.

## Files
- `manifest.json` — latest model version, download URL, device requirements, and changelog.
- `durak-coach-model-v1.json` — phase weights, rank value curve (`6–A`), rating tier thresholds, and 7-language tactical explanations (`en`, `uk`, `pl`, `de`, `es`, `fr`, `it`).
