package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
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

private val CardOuterShape = RoundedCornerShape(16.dp)
private val CardInnerFrameShape = RoundedCornerShape(12.dp)
private val CardAmbientShadow = Color(0x29000000)
private val CardSpotShadow = Color(0x38000000)
private val TrumpStarTint = Color(0xFF3A2E00)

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
    val interactive = onClick != null && isSelectable
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by if (interactive) {
        interactionSource.collectIsPressedAsState()
    } else {
        remember { androidx.compose.runtime.mutableStateOf(false) }
    }

    val spatialDpSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val spatialFloatSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>()

    val lift by animateDpAsState(
        targetValue = when {
            isSelected -> 12.dp
            pressed -> 5.dp
            else -> 0.dp
        },
        animationSpec = spatialDpSpec,
        label = "cardLift",
    )
    val scale by animateFloatAsState(
        targetValue = when {
            pressed -> 0.93f
            isSelected -> 1.06f
            else -> 1f
        },
        animationSpec = spatialFloatSpec,
        label = "cardScale",
    )
    val rotation by animateFloatAsState(
        targetValue = when {
            isSelected -> -2.0f
            pressed -> 1.0f
            else -> 0f
        },
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "cardRotation",
    )
    val flipRotation by animateFloatAsState(
        targetValue = if (card.isFaceUp) 0f else 180f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "cardFlip",
    )
    val showFace = flipRotation <= 90f

    val targetBorderColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        card.isTrump && showFace -> TrumpGold.copy(alpha = 0.85f)
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
    }
    val borderColor by animateColorAsState(
        targetValue = targetBorderColor,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "cardBorderColor",
    )
    val borderWidth = if (isSelected || (card.isTrump && showFace)) 2.dp else 1.dp
    val targetElevationDp = when {
        isSelected -> 10.dp
        pressed -> 3.dp
        else -> 2.dp
    }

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
                shadowElevation = targetElevationDp.toPx()
                shape = CardOuterShape
                clip = false
                ambientShadowColor = CardAmbientShadow
                spotShadowColor = CardSpotShadow
            }
            .clip(CardOuterShape)
            .border(borderWidth, borderColor, CardOuterShape)
            .then(
                if (interactive) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick!!,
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
        shape = CardOuterShape,
        colors = CardDefaults.cardColors(
            containerColor = if (showFace) {
                MaterialTheme.colorScheme.surfaceContainerLowest
            } else {
                MaterialTheme.colorScheme.primaryContainer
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
            CardFaceGraphic(card = card, width = width, isSelected = isSelected)
        }
    }
}

/**
 * Optimized card face without BoxWithConstraints subcomposition overhead.
 * Caches its vertical tonal wash inside drawWithCache.
 */
@Composable
fun CardFaceGraphic(
    card: Card,
    width: Dp = 68.dp,
    isSelected: Boolean = false,
) {
    val suitColor = if (card.suit.isRed) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val tintWash = when {
        isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.24f)
        card.isTrump -> TrumpGold.copy(alpha = 0.12f)
        else -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.22f)
    }
    val compact = width < 46.dp
    val rankSp = (width.value * 0.21f).coerceIn(10f, 15f).sp
    val miniSuitSp = (width.value * 0.15f).coerceIn(8f, 11f).sp
    val centerSuitSp = (width.value * 0.36f).coerceIn(16f, 28f).sp
    val badgeSize = if (compact) 11.dp else 15.dp
    val starSize = if (compact) 7.dp else 9.dp
    val medallionSize = if (compact) 24.dp else 34.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawWithCache {
                val brush = Brush.verticalGradient(colors = listOf(tintWash, Color.Transparent))
                onDrawBehind { drawRect(brush) }
            }
            .padding(4.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    width = 0.75.dp,
                    color = suitColor.copy(alpha = 0.10f),
                    shape = CardInnerFrameShape,
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 2.dp, top = 1.dp),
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
                    color = suitColor.copy(alpha = 0.90f),
                    lineHeight = miniSuitSp,
                )
            }
        }

        if (card.isTrump) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(1.dp)
                    .size(badgeSize)
                    .clip(CircleShape)
                    .background(TrumpGold),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Trump",
                    tint = TrumpStarTint,
                    modifier = Modifier.size(starSize),
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(medallionSize)
                .clip(CircleShape)
                .background(suitColor.copy(alpha = 0.08f)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = card.suit.symbol,
                fontSize = centerSuitSp,
                color = suitColor,
                textAlign = TextAlign.Center,
                lineHeight = centerSuitSp,
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 2.dp, bottom = 1.dp),
        ) {
            if (!compact) {
                Text(
                    text = card.suit.symbol,
                    fontSize = miniSuitSp,
                    fontWeight = FontWeight.Bold,
                    color = suitColor.copy(alpha = 0.90f),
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

/**
 * Material 3 Expressive geometric card-back motif using drawWithCache
 * so brushes, strokes, and corner radii are allocated once per size change.
 */
@Composable
fun CardBackGraphic(modifier: Modifier = Modifier) {
    val bgTop = MaterialTheme.colorScheme.primaryContainer
    val bgBottom = MaterialTheme.colorScheme.secondaryContainer
    val accent = MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawWithCache {
                val w = size.width
                val h = size.height
                val bgBrush = Brush.verticalGradient(listOf(bgTop, bgBottom))
                val frameColor = accent.copy(alpha = 0.35f)
                val stripeColor = accent.copy(alpha = 0.14f)
                val medallionFill = accent.copy(alpha = 0.22f)
                val medallionStroke = accent.copy(alpha = 0.55f)
                val cornerRadius = CornerRadius(10f, 10f)
                val frameTopLeft = Offset(w * 0.09f, h * 0.08f)
                val frameSize = Size(w * 0.82f, h * 0.84f)
                val center = Offset(w / 2f, h / 2f)
                val outerStroke = Stroke(width = 1.5f)
                val innerStroke = Stroke(width = 1.8f)

                onDrawBehind {
                    drawRect(brush = bgBrush)
                    drawRoundRect(
                        color = frameColor,
                        topLeft = frameTopLeft,
                        size = frameSize,
                        cornerRadius = cornerRadius,
                        style = outerStroke,
                    )
                    val step = 13f
                    var x = -h
                    while (x < w + h) {
                        drawLine(
                            color = stripeColor,
                            start = Offset(x, 0f),
                            end = Offset(x + h, h),
                            strokeWidth = 1f,
                        )
                        x += step
                    }
                    drawCircle(color = medallionFill, radius = w * 0.22f, center = center)
                    drawCircle(
                        color = medallionStroke,
                        radius = w * 0.15f,
                        center = center,
                        style = innerStroke,
                    )
                }
            }
    )
}
