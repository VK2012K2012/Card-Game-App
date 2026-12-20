package com.example.ui.components

/**
 * Shared animation timing multiplier wired to the user's Animation Speed setting:
 * 0 = Fast (0.65x), 1 = Normal (1.0x), 2 = Slow (1.6x).
 */
object MotionScale {
    @Volatile
    var speedLevel: Int = 1

    fun multiplier(): Float = when (speedLevel) {
        0 -> 0.65f
        2 -> 1.6f
        else -> 1.0f
    }

    fun durationMs(baseMs: Int): Int =
        (baseMs * multiplier()).toInt().coerceIn(80, 1200)
}
