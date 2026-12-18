package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.durak.model.Card
import com.example.ui.theme.TrumpGold

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PlayingCardView(
    card: Card,
    modifier: Modifier = Modifier,
    width: Dp = 68.dp,
    height: Dp = 100.dp,
    isSelected: Boolean = false,
    isSelectable: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val spatialDpSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val spatialFloatSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>()

    val lift by animateDpAsState(
        targetValue = when {
            isSelected -> 10.dp
            pressed && isSelectable -> 4.dp
            else -> 0.dp
        },
        animationSpec = spatialDpSpec,
        label = "cardLift",
    )
    val scale by animateFloatAsState(
        targetValue = when {
            pressed && isSelectable -> 0.94f
            isSelected -> 1.05f
            else -> 1f
        },
        animationSpec = spatialFloatSpec,
        label = "cardScale",
    )
    val rotation by animateFloatAsState(
        targetValue = when {
            isSelected -> -1.5f
            pressed && isSelectable -> 0.8f
            else -> 0f
        },
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "cardRotation",
    )
    val elevationDp by animateDpAsState(
        targetValue = when {
            isSelected -> 8.dp
            pressed && isSelectable -> 3.dp
            else -> 1.5.dp
        },
        animationSpec = spatialDpSpec,
        label = "cardShadow",
    )
    val flipRotation by animateFloatAsState(
        targetValue = if (card.isFaceUp) 0f else 180f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "cardFlip",
    )
    val showFace = flipRotation <= 90f

    val shape = RoundedCornerShape(13.dp)
    val targetBorderColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        card.isTrump && showFace -> TrumpGold
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
    }
    val borderColor by animateColorAsState(
        targetValue = targetBorderColor,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "cardBorderColor",
    )
    val borderWidth by animateDpAsState(
        targetValue = if (isSelected || (card.isTrump && showFace)) 2.dp else 0.75.dp,
        animationSpec = spatialDpSpec,
        label = "cardBorderWidth",
    )

    Card(
        modifier = modifier
            .size(width = width, height = height)
            .graphicsLayer {
                translationY = -lift.toPx()
                scaleX = scale
                scaleY = scale
                rotationZ = rotation
                rotationY = flipRotation
                cameraDistance = 12f * density
                shadowElevation = elevationDp.toPx()
                this.shape = shape
                clip = false
                ambientShadowColor = Color.Black.copy(alpha = 0.14f)
                spotShadowColor = Color.Black.copy(alpha = 0.20f)
            }
            .clip(shape)
            .border(borderWidth, borderColor, shape)
            .then(
                if (onClick != null && isSelectable) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                }
            )
            .semantics {
                contentDescription = if (card.isFaceUp) {
                    "${card.rank.label} of ${card.suit.name.lowercase()}${if (card.isTrump) ", trump" else ""}"
                } else {
                    "Face-down card"
                }
                selected = isSelected
            },
        shape = shape,
        colors = CardDefaults.cardColors(
            containerColor = if (showFace) {
                MaterialTheme.colorScheme.surfaceContainerLowest
            } else {
                MaterialTheme.colorScheme.secondary
            },
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        if (!showFace) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f },
            ) {
                CardBackGraphic(modifier = Modifier.fillMaxSize())
            }
        } else {
            CardFaceGraphic(card = card)
        }
    }
}

@Composable
fun CardFaceGraphic(card: Card) {
    val suitColor = if (card.suit.isRed) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp),
    ) {
        val compact = maxWidth < 46.dp
        val rankSp = (maxWidth.value * 0.21f).coerceIn(10f, 15f).sp
        val miniSuitSp = (maxWidth.value * 0.16f).coerceIn(8f, 12f).sp
        val centerSuitSp = (maxWidth.value * 0.34f).coerceIn(15f, 26f).sp
        val badgeSize = if (compact) 11.dp else 15.dp
        val starSize = if (compact) 7.dp else 9.dp

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.TopStart),
        ) {
            Text(
                text = card.rank.label,
                fontSize = rankSp,
                fontWeight = FontWeight.ExtraBold,
                color = suitColor,
                lineHeight = rankSp,
            )
            if (!compact) {
                Text(
                    text = card.suit.symbol,
                    fontSize = miniSuitSp,
                    fontWeight = FontWeight.Bold,
                    color = suitColor,
                    lineHeight = miniSuitSp,
                )
            }
        }

        if (card.isTrump) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(badgeSize)
                    .clip(CircleShape)
                    .background(TrumpGold),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Trump",
                    tint = Color(0xFF3A2E00),
                    modifier = Modifier.size(starSize),
                )
            }
        }

        Text(
            text = card.suit.symbol,
            fontSize = centerSuitSp,
            color = suitColor,
            textAlign = TextAlign.Center,
            lineHeight = centerSuitSp,
            modifier = Modifier.align(Alignment.Center),
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.BottomEnd),
        ) {
            if (!compact) {
                Text(
                    text = card.suit.symbol,
                    fontSize = miniSuitSp,
                    fontWeight = FontWeight.Bold,
                    color = suitColor,
                    lineHeight = miniSuitSp,
                )
            }
            Text(
                text = card.rank.label,
                fontSize = rankSp,
                fontWeight = FontWeight.ExtraBold,
                color = suitColor,
                lineHeight = rankSp,
            )
        }
    }
}

/** Crisp geometric card-back motif using theme secondary & tertiary tones. */
@Composable
fun CardBackGraphic(modifier: Modifier = Modifier) {
    val primaryColor = MaterialTheme.colorScheme.secondary
    val accentColor = MaterialTheme.colorScheme.tertiary

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        drawRect(color = primaryColor)
        drawRoundRect(
            color = accentColor.copy(alpha = 0.68f),
            topLeft = Offset(w * 0.09f, h * 0.08f),
            size = Size(w * 0.82f, h * 0.84f),
            cornerRadius = CornerRadius(6f, 6f),
            style = Stroke(width = 1.6f),
        )

        val step = 14f
        var x = 0f
        while (x < w) {
            drawLine(
                color = accentColor.copy(alpha = 0.16f),
                start = Offset(x, 0f),
                end = Offset(x + h, h),
                strokeWidth = 1f,
            )
            drawLine(
                color = accentColor.copy(alpha = 0.16f),
                start = Offset(x, h),
                end = Offset(x + h, 0f),
                strokeWidth = 1f,
            )
            x += step
        }

        drawCircle(
            color = accentColor.copy(alpha = 0.85f),
            radius = w * 0.16f,
            center = Offset(w / 2f, h / 2f),
            style = Stroke(width = 2f),
        )
    }
}
