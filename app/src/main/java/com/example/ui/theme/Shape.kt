package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Official Material 3 Expressive 1.5.0 shape scale. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
val CardGameShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    largeIncreased = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(28.dp),
    extraLargeIncreased = RoundedCornerShape(30.dp),
    extraExtraLarge = RoundedCornerShape(32.dp),
)

/** Convenience expressive shape aliases aligned with M3 1.5.0 ShapeDefaults. */
object ExpressiveCorners {
    val Large = RoundedCornerShape(24.dp)
    val ExtraLarge = RoundedCornerShape(28.dp)
    val ExtraExtraLarge = RoundedCornerShape(32.dp)
    val CardGroup = RoundedCornerShape(24.dp)
    val Full = RoundedCornerShape(percent = 50)
}
