# Card Game Hub — R8 Full Mode Keep Rules (v1.6.1)

# Preserve line numbers for readable crash reports
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Room ships its own consumer keep rules for generated implementations & DAOs.
# Only keep pure-Kotlin reflection/wire models that R8 cannot infer.
-keep class com.example.multiplayer.P2pEnvelope { *; }
-keep class com.example.multiplayer.P2pEnvelope$Companion { *; }
-keep class com.example.multiplayer.UniversalGameAction { *; }
-keep class com.example.multiplayer.UniversalGameAction$Companion { *; }
-keep class com.example.durak.ai.AiCoachModelManager { *; }
-keep class com.example.feedback.ReportSubmissionResult { *; }
-keep class com.example.leaderboard.GlobalLeaderboardEntry { *; }
-keep class com.example.leaderboard.GlobalLeaderboardSnapshot { *; }
-keep class com.example.update.GitHubReleaseAsset { *; }
-keep class com.example.update.GitHubReleaseInfo { *; }

# Keep BuildConfig version fields
-keep class com.example.BuildConfig { *; }

# Ignore benign warnings from optional JVM-only annotations
-dontwarn org.jetbrains.annotations.**
