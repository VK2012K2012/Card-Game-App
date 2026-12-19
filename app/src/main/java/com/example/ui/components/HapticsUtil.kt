package com.example.ui.components

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

object HapticsUtil {
    // 0 = Off, 1 = Light, 2 = Medium, 3 = Strong
    @Volatile
    var intensityLevel: Int = 2

    private fun vibrator(context: Context): Vibrator? = runCatching {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val manager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            manager?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    }.getOrNull()

    fun click(context: Context, overrideLevel: Int = intensityLevel) {
        if (overrideLevel <= 0) return
        val vib = vibrator(context) ?: return
        if (!vib.hasVibrator()) return
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val effect = when (overrideLevel) {
                    1 -> VibrationEffect.EFFECT_TICK
                    2 -> VibrationEffect.EFFECT_CLICK
                    else -> VibrationEffect.EFFECT_HEAVY_CLICK
                }
                vib.vibrate(VibrationEffect.createPredefined(effect))
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val ms = when (overrideLevel) { 1 -> 10L; 2 -> 18L; else -> 30L }
                vib.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vib.vibrate(if (overrideLevel == 1) 10L else if (overrideLevel == 2) 18L else 30L)
            }
        }
    }

    fun heavy(context: Context, overrideLevel: Int = intensityLevel) {
        if (overrideLevel <= 0) return
        val vib = vibrator(context) ?: return
        if (!vib.hasVibrator()) return
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val effect = if (overrideLevel == 1) VibrationEffect.EFFECT_CLICK else VibrationEffect.EFFECT_HEAVY_CLICK
                vib.vibrate(VibrationEffect.createPredefined(effect))
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val ms = when (overrideLevel) { 1 -> 18L; 2 -> 28L; else -> 44L }
                vib.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vib.vibrate(if (overrideLevel == 1) 18L else if (overrideLevel == 2) 28L else 44L)
            }
        }
    }
}
