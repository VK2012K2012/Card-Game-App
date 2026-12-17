package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Official Material 3 Expressive shape scale. */
val CardGameShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Extra expressive radii beyond the standard M3 [Shapes] container. */
object ExpressiveCorners {
    val ExtraExtraLarge = RoundedCornerShape(32.dp)
    val CardGroup = RoundedCornerShape(24.dp)
    val Full = RoundedCornerShape(percent = 50)
}
