# Card Game Hub v1.4.0 release R8 configuration.
# R8 full mode is enabled by the release build type with Android's optimized default rule set.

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

# Strip verbose/debug/info logs from release builds to reduce APK size and runtime overhead.
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

# Keep useful information in release crash traces while allowing R8 to optimize application code.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
