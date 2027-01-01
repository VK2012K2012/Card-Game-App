# Card Game Hub — R8 Full Mode Keep Rules (v1.6.1)

# Preserve line numbers for readable crash reports
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Room discovers generated _Impl database classes through their no-arg constructor at runtime.
-keep class * extends androidx.room.RoomDatabase {
    public <init>();
}
-keep @androidx.room.Database class * {
    public <init>();
}

# Preserve P2P message type enum names for wire serialization.
-keepclassmembers enum com.example.multiplayer.P2pMessageType {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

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
