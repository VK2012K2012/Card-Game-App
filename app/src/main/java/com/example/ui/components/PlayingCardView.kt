package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.durak.model.Card

/**
 * Native, crisp playing card view with strict un-crushed aspect ratio,
 * clean classic corner indices, centered suit pip, and optional trump dot.
 * Designed so text NEVER overlaps in portrait or landscape on any phone size.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PlayingCardView(
    card: Card,
    modifier: Modifier = Modifier,
    width: Dp = 60.dp,
    height: Dp = 88.dp,
    isSelectable: Boolean = true,
    isSelected: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    // Guarantee cards never get squashed below a readable classic ~5:7 ratio
    val safeWidth = width.coerceAtLeast(38.dp)
    val safeHeight = maxOf(height, safeWidth * 1.38f)
    val isCompact = safeHeight < 66.dp
    val showBottomIndex = safeHeight >= 76.dp && safeWidth >= 50.dp

    val cardFace = Color(0xFFFFFDF9)
    val suitColor = if (card.suit.isRed) Color(0xFFC62828) else Color(0xFF1E222A)
    val trumpGold = Color(0xFFD99A1E)

    val borderColor by animateColorAsState(
        targetValue = when {
            isSelected -> MaterialTheme.colorScheme.primary
            card.isTrump -> trumpGold
            else -> Color(0xFFD7D1C5)
        },
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "cardBorder",
    )
    val liftY by animateDpAsState(
        targetValue = if (isSelected) (-10).dp else 0.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "cardLift",
    )
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.04f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "cardScale",
    )
    val elevation = if (isSelected) 10.dp else 3.dp
    val cornerRadius = (safeWidth * 0.14f).coerceIn(6.dp, 12.dp)
    val indexFont = (safeWidth.value * 0.23f).coerceIn(9.5f, 14.5f).sp
    val miniSuitFont = (safeWidth.value * 0.19f).coerceIn(8f, 12f).sp
    val centerSuitFont = (safeWidth.value * 0.40f).coerceIn(15f, 28f).sp

    if (!card.isFaceUp) {
        CardBackGraphic(modifier = modifier.requiredSize(width = safeWidth, height = safeHeight))
        return
    }

    val interactionSource = remember { MutableInteractionSource() }
    Surface(
        modifier = modifier
            .requiredSize(width = safeWidth, height = safeHeight)
            .graphicsLayer {
                translationY = liftY.toPx()
                scaleX = scale
                scaleY = scale
            }
            .then(
                if (onClick != null && isSelectable) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                },
            ),
        shape = RoundedCornerShape(cornerRadius),
        color = cardFace,
        shadowElevation = elevation,
        border = BorderStroke(
            width = if (isSelected) 2.5.dp else if (card.isTrump) 1.6.dp else 1.dp,
            color = borderColor,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (isCompact) 3.dp else 4.dp, vertical = if (isCompact) 2.dp else 4.dp),
        ) {
            // Top-left crisp index (rank + tiny suit stacked cleanly)
            Column(
                modifier = Modifier.align(Alignment.TopStart),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy((-3).dp),
            ) {
                Text(
                    text = card.rank.label,
                    color = suitColor,
                    fontSize = indexFont,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = indexFont,
                    maxLines = 1,
                )
                Text(
                    text = card.suit.symbol,
                    color = suitColor,
                    fontSize = miniSuitFont,
                    lineHeight = miniSuitFont,
                    maxLines = 1,
                )
            }

            // Subtle trump badge dot in top-right (never overlaps rank)
            if (card.isTrump) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 1.dp, end = 1.dp)
                        .size(if (isCompact) 6.dp else 8.dp)
                        .clip(CircleShape)
                        .background(trumpGold),
                )
            }

            // Clean center suit pip
            Text(
                text = card.suit.symbol,
                color = suitColor.copy(alpha = if (showBottomIndex) 0.92f else 0.85f),
                fontSize = centerSuitFont,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center),
            )

            // Bottom-right mirrored index on larger cards only
            if (showBottomIndex) {
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .rotate(180f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((-3).dp),
                ) {
                    Text(
                        text = card.rank.label,
                        color = suitColor,
                        fontSize = indexFont,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = indexFont,
                        maxLines = 1,
                    )
                    Text(
                        text = card.suit.symbol,
                        color = suitColor,
                        fontSize = miniSuitFont,
                        lineHeight = miniSuitFont,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Composable
fun CardBackGraphic(
    modifier: Modifier = Modifier,
) {
    val bg = MaterialTheme.colorScheme.primary
    val accent = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = bg,
        shadowElevation = 2.dp,
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.82f)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(4.dp)) {
            val step = 12f
            var x = -size.height
            while (x < size.width + size.height) {
                drawLine(accent, Offset(x, 0f), Offset(x + size.height, size.height), strokeWidth = 1.4f)
                drawLine(accent, Offset(x, size.height), Offset(x + size.height, 0f), strokeWidth = 1.4f)
                x += step
            }
            val cx = size.width / 2f
            val cy = size.height / 2f
            val diamond = Path().apply {
                moveTo(cx, cy - size.minDimension * 0.18f)
                lineTo(cx + size.minDimension * 0.14f, cy)
                lineTo(cx, cy + size.minDimension * 0.18f)
                lineTo(cx - size.minDimension * 0.14f, cy)
                close()
            }
            drawPath(diamond, Color.White.copy(alpha = 0.35f), style = Stroke(width = 1.6f))
        }
    }
}
