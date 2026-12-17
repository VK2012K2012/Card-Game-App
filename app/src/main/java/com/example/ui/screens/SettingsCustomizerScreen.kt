package com.example.ui.screens

import android.content.Intent
import android.graphics.Color as AndroidColor
import android.net.Uri
import android.provider.Settings
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BuildConfig
import com.example.NavigationAppearance
import com.example.ui.theme.AppVisualStyle
import com.example.ui.theme.CustomPalette
import com.example.ui.theme.ExpressiveCorners
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.theme.hsvColorForThemeEditor
import com.example.ui.theme.palettePreviewTones
import com.example.ui.theme.previewOnColor
import com.example.update.GitHubReleaseInfo
import com.example.update.GitHubUpdateChecker
import com.example.update.GITHUB_RELEASES_PAGE_URL
import kotlinx.coroutines.launch

private const val SOURCE_URL = "https://github.com/VK2012K2012/Card-Game-App"

@Composable
fun SettingsCustomizerScreen(
    onOpenDesign: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val listState = rememberLazyListState()

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(
                modifier = Modifier.statusBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "SETTINGS",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp
                )
                Text(
                    text = "Make it yours.",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                SettingsEntry(
                    icon = Icons.Default.Tune,
                    title = "Design customization",
                    subtitle = "Colors, mode, navigation and type.",
                    index = 0,
                    count = 2,
                    onClick = onOpenDesign,
                )
                SettingsEntry(
                    icon = Icons.Default.Info,
                    title = "About app",
                    subtitle = "Version and updates.",
                    index = 1,
                    count = 2,
                    onClick = onOpenAbout,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DesignCustomizationScreen(
    currentMode: ThemeMode,
    systemTheme: Boolean,
    amoledBlack: Boolean,
    currentPalette: PaletteOption,
    currentCustom: CustomPalette?,
    currentAppearance: NavigationAppearance,
    currentVisualStyle: AppVisualStyle,
    useGoogleSansFlex: Boolean,
    onModeChange: (ThemeMode) -> Unit,
    onSystemThemeChange: (Boolean) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
    onCustomApply: (CustomPalette) -> Unit,
    onAppearanceChange: (NavigationAppearance) -> Unit,
    onVisualStyleChange: (AppVisualStyle) -> Unit,
    onGoogleSansFlexChange: (Boolean) -> Unit,
    onBack: () -> Unit,
) {
    var showCustom by remember(currentCustom, currentPalette.id) { mutableStateOf(currentCustom != null) }
    val primarySeed = remember(currentCustom, currentPalette.id) {
        currentCustom?.primary?.hsvForSettings() ?: currentPalette.seed.hsvForSettings()
    }
    val secondarySeed = remember(currentCustom, currentPalette.id) {
        currentCustom?.secondary?.hsvForSettings()
            ?: hsvColorForThemeEditor((primarySeed.hue + 32f) % 360f, 0.62f, 0.82f).hsvForSettings()
    }
    val tertiarySeed = remember(currentCustom, currentPalette.id) {
        currentCustom?.tertiary?.hsvForSettings()
            ?: hsvColorForThemeEditor((primarySeed.hue + 68f) % 360f, 0.56f, 0.86f).hsvForSettings()
    }
    var primaryColor by remember(currentCustom, currentPalette.id) { mutableStateOf(primarySeed) }
    var secondaryColor by remember(currentCustom, currentPalette.id) { mutableStateOf(secondarySeed) }
    var tertiaryColor by remember(currentCustom, currentPalette.id) { mutableStateOf(tertiarySeed) }
    val customPalette = CustomPalette(primaryColor.toColor(), secondaryColor.toColor(), tertiaryColor.toColor())

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            SettingsHeader(eyebrow = "DESIGN CUSTOMIZATION", title = "Make it yours.", onBack = onBack)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SettingsSectionLabel(icon = Icons.Default.Palette, title = "Visual style")
                Text(
                    "Choose the look used across the app. One UI-inspired is recreated with standard Android components.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    AppVisualStyle.entries.forEach { style ->
                        DesignStyleChoiceCard(
                            modifier = Modifier.weight(1f),
                            style = style,
                            selected = currentVisualStyle == style,
                            onSelected = { onVisualStyleChange(style) },
                        )
                    }
                }
            }
        }
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                    SettingsSectionLabel(icon = Icons.Default.DarkMode, title = "Appearance")
                    Text(
                        "Choose the theme mode and one accent color.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    SegmentedListItem(
                        onClick = { onSystemThemeChange(!systemTheme) },
                        shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                        supportingContent = { Text("Follow your phone's light or dark mode") },
                        trailingContent = {
                            AppearanceSwitch(
                                checked = systemTheme,
                                onCheckedChange = onSystemThemeChange,
                            )
                        },
                        content = { Text("Use system theme") },
                    )
                    if (!systemTheme) {
                        Text("Accent color", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    val accentFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
                        val accentFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
                        AnimatedContent(
                        targetState = showCustom,
                        transitionSpec = {
                            fadeIn(accentFadeIn) togetherWith fadeOut(accentFadeOut) using
                                androidx.compose.animation.SizeTransform(clip = false)
                        },
                        label = "accentColorModeTransition",
                    ) { customOpen ->
                        if (customOpen) {
                            CustomSettingsPaletteEditor(
                                primary = primaryColor,
                                secondary = secondaryColor,
                                tertiary = tertiaryColor,
                                onPrimaryChange = { primaryColor = it },
                                onSecondaryChange = { secondaryColor = it },
                                onTertiaryChange = { tertiaryColor = it },
                                palette = customPalette,
                                onChoosePreset = { showCustom = false },
                                onApply = { onCustomApply(customPalette) },
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "Choose a ready-made table palette or create your own.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    PaletteCatalog.all.chunked(2).forEachIndexed { rowIndex, row ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        ) {
                                            row.forEachIndexed { columnIndex, option ->
                                                SettingsPaletteTile(
                                                    modifier = Modifier.weight(1f),
                                                    option = option,
                                                    selected = currentCustom == null && currentPalette.id == option.id,
                                                    hasSelection = currentCustom == null,
                                                    entranceIndex = rowIndex * 2 + columnIndex,
                                                    onClick = { onPaletteChange(option) },
                                                )
                                            }
                                            if (row.size == 1) Spacer(Modifier.weight(1f))
                                        }
                                    }
                                }
                                Button(
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = { showCustom = true },
                                    colors = ButtonDefaults.filledTonalButtonColors(),
                                ) { Text("Create custom palette") }
                            }
                        }
                    }
                    }
                    Text(
                        "App theme",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (systemTheme) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                    )
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        val manualModes = listOf(ThemeMode.LIGHT, ThemeMode.DARK)
                        manualModes.forEachIndexed { index, mode ->
                            SegmentedButton(
                                selected = !systemTheme && currentMode == mode,
                                enabled = !systemTheme,
                                onClick = { onModeChange(mode) },
                                shape = SegmentedButtonDefaults.itemShape(index, manualModes.size),
                            ) { Text(mode.title, style = MaterialTheme.typography.labelLarge) }
                        }
                    }
                    SegmentedListItem(
                        onClick = if (systemTheme) ({}) else ({ onAmoledBlackChange(!amoledBlack) }),
                        shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                        colors = ListItemDefaults.colors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            headlineColor = if (systemTheme) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                        ),
                        supportingContent = { Text(if (systemTheme) "Turn off system theme first" else "Black background with dark-gray surfaces") },
                        trailingContent = {
                            AppearanceSwitch(
                                checked = amoledBlack,
                                onCheckedChange = if (systemTheme) null else onAmoledBlackChange,
                                enabled = !systemTheme,
                            )
                        },
                        content = { Text("AMOLED black") },
                    )
                }
        }
        item {
            SettingsSectionLabel(icon = Icons.Default.Navigation, title = "Navigation")
        }
        item {
            Text(
                "Choose whether navigation shows destination labels.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
                NavigationAppearanceListRow(
                    title = "Labeled",
                    subtitle = "Show destination names",
                    selected = currentAppearance == NavigationAppearance.STANDARD,
                    index = 0,
                    count = 2,
                    onSelected = { onAppearanceChange(NavigationAppearance.STANDARD) },
                )
                NavigationAppearanceListRow(
                    title = "Compact",
                    subtitle = "Use icons without visible labels",
                    selected = currentAppearance == NavigationAppearance.COMPACT,
                    index = 1,
                    count = 2,
                    onSelected = { onAppearanceChange(NavigationAppearance.COMPACT) },
                )
            }
        }
        item {
            SettingsSectionLabel(icon = Icons.Default.TextFields, title = "Typography")
        }
        item {
            SegmentedListItem(
                onClick = { onGoogleSansFlexChange(!useGoogleSansFlex) },
                shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                supportingContent = { Text("Google variable font") },
                trailingContent = { Switch(checked = useGoogleSansFlex, onCheckedChange = onGoogleSansFlexChange) },
                content = { Text("Google Sans Flex") },
            )
        }
    }
}

@Composable
private fun DesignStyleChoiceCard(
    modifier: Modifier,
    style: AppVisualStyle,
    selected: Boolean,
    onSelected: () -> Unit,
) {
    val expressive = style == AppVisualStyle.MATERIAL_3_EXPRESSIVE
    val previewCorner = if (expressive) 18.dp else 10.dp
    Surface(
        modifier = modifier.selectable(
            selected = selected,
            onClick = onSelected,
            role = Role.RadioButton,
        ),
        shape = RoundedCornerShape(if (expressive) 26.dp else 18.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = style.title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )
                RadioButton(selected = selected, onClick = null)
            }
            Text(
                text = style.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                minLines = 2,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .clip(RoundedCornerShape(previewCorner))
                    .background(MaterialTheme.colorScheme.surface),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.weight(1f).height(24.dp),
                    shape = RoundedCornerShape(if (expressive) 16.dp else 8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {}
                Surface(
                    modifier = Modifier.weight(0.55f).height(24.dp),
                    shape = RoundedCornerShape(if (expressive) 16.dp else 8.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                ) {}
            }
        }
    }
}

@Composable
private fun SettingsSectionLabel(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.secondaryContainer,
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(6.dp).size(18.dp),
            )
        }
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun SettingsPaletteTile(
    modifier: Modifier = Modifier,
    option: PaletteOption,
    selected: Boolean,
    hasSelection: Boolean,
    entranceIndex: Int,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    var entered by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(entranceIndex * 35L)
        entered = true
    }

    val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val defaultSpatialFloat = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()
    val fastEffectsColor = MaterialTheme.motionScheme.fastEffectsSpec<Color>()
    val emphasis by animateFloatAsState(
        targetValue = if (!hasSelection || selected) 1f else 0.86f,
        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>(),
        label = "paletteTileEmphasis",
    )
    val entryScale by animateFloatAsState(
        targetValue = if (entered) 1f else 0.82f,
        animationSpec = defaultSpatialFloat,
        label = "paletteTileEntryScale",
    )
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = fastSpatialFloat,
        label = "paletteTilePressScale",
    )
    val corner by animateDpAsState(
        targetValue = if (pressed) 20.dp else if (selected) 26.dp else 20.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "paletteTileCorner",
    )
    val containerColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
        animationSpec = fastEffectsColor,
        label = "paletteTileContainer",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
        animationSpec = fastEffectsColor,
        label = "paletteTileBorder",
    )
    val previewScale by animateFloatAsState(
        targetValue = if (selected) 1.08f else 1f,
        animationSpec = fastSpatialFloat,
        label = "palettePreviewScale",
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(104.dp)
            .graphicsLayer {
                scaleX = entryScale * pressScale
                scaleY = entryScale * pressScale
                alpha = if (entered) emphasis else 0f
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(corner),
        color = containerColor,
        border = androidx.compose.foundation.BorderStroke(2.dp, borderColor),
    ) {
        Box(Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.align(Alignment.Center).fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Canvas(
                    modifier = Modifier
                        .size(42.dp)
                        .graphicsLayer {
                            scaleX = previewScale
                            scaleY = previewScale
                        }
                        .clip(CircleShape),
                ) {
                    val tones = palettePreviewTones(option)
                    val sweep = 360f / tones.size
                    tones.forEachIndexed { index, color ->
                        drawArc(
                            color = color,
                            startAngle = index * sweep - 90f,
                            sweepAngle = sweep,
                            useCenter = true,
                        )
                    }
                }
                Text(
                    text = option.title,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            androidx.compose.animation.AnimatedVisibility(
                modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
                visible = selected,
                enter = fadeIn(MaterialTheme.motionScheme.defaultEffectsSpec()) + androidx.compose.animation.scaleIn(initialScale = 0.6f, animationSpec = MaterialTheme.motionScheme.fastSpatialSpec()),
                exit = fadeOut(MaterialTheme.motionScheme.fastEffectsSpec()) + androidx.compose.animation.scaleOut(targetScale = 0.6f, animationSpec = MaterialTheme.motionScheme.fastSpatialSpec()),
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.padding(5.dp).size(16.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CustomSettingsPaletteEditor(
    primary: HsvControlState,
    secondary: HsvControlState,
    tertiary: HsvControlState,
    onPrimaryChange: (HsvControlState) -> Unit,
    onSecondaryChange: (HsvControlState) -> Unit,
    onTertiaryChange: (HsvControlState) -> Unit,
    palette: CustomPalette,
    onChoosePreset: () -> Unit,
    onApply: () -> Unit,
) {
    var activeChannel by remember { mutableStateOf(CustomColorChannel.PRIMARY) }
    val activeState = when (activeChannel) {
        CustomColorChannel.PRIMARY -> primary
        CustomColorChannel.SECONDARY -> secondary
        CustomColorChannel.TERTIARY -> tertiary
    }
    val activeColor = activeState.toColor()

    fun updateActive(update: (HsvControlState) -> HsvControlState) {
        val next = update(activeState)
        when (activeChannel) {
            CustomColorChannel.PRIMARY -> onPrimaryChange(next)
            CustomColorChannel.SECONDARY -> onSecondaryChange(next)
            CustomColorChannel.TERTIARY -> onTertiaryChange(next)
        }
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.ExtraExtraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            TextButton(onClick = onChoosePreset) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Choose preset colors")
            }
            Text("Custom colors", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                "Tap a color below, then adjust it.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            CustomColorRoleRow(
                label = "Primary",
                color = primary.toColor(),
                selected = activeChannel == CustomColorChannel.PRIMARY,
                onClick = { activeChannel = CustomColorChannel.PRIMARY },
            )
            CustomColorRoleRow(
                label = "Secondary",
                color = secondary.toColor(),
                selected = activeChannel == CustomColorChannel.SECONDARY,
                onClick = { activeChannel = CustomColorChannel.SECONDARY },
            )
            CustomColorRoleRow(
                label = "Tertiary",
                color = tertiary.toColor(),
                selected = activeChannel == CustomColorChannel.TERTIARY,
                onClick = { activeChannel = CustomColorChannel.TERTIARY },
            )
            val roleFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
            val roleFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
            val roleSlideIn = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
            val roleSlideOut = MaterialTheme.motionScheme.fastSpatialSpec<IntOffset>()
            AnimatedContent(
                targetState = activeChannel,
                transitionSpec = {
                    (fadeIn(roleFadeIn) + androidx.compose.animation.slideInVertically(
                        initialOffsetY = { it / 4 },
                        animationSpec = roleSlideIn,
                    )) togetherWith
                        (fadeOut(roleFadeOut) + androidx.compose.animation.slideOutVertically(
                            targetOffsetY = { -it / 4 },
                            animationSpec = roleSlideOut,
                        ))
                },
                label = "customColorRoleTransition",
            ) { channel ->
                val selectedState = when (channel) {
                    CustomColorChannel.PRIMARY -> primary
                    CustomColorChannel.SECONDARY -> secondary
                    CustomColorChannel.TERTIARY -> tertiary
                }
                val selectedColor = selectedState.toColor()
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "${channel.title} controls",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    SettingsColorSlider(
                        label = "Hue",
                        value = selectedState.hue,
                        color = selectedColor,
                        valueRange = 0f..360f,
                        onValueChange = { hue -> updateActive { state -> state.copy(hue = hue) } },
                    )
                    SettingsColorSlider(
                        label = "Saturation",
                        value = selectedState.saturation,
                        color = selectedColor,
                        valueRange = 0f..1f,
                        onValueChange = { saturation -> updateActive { state -> state.copy(saturation = saturation) } },
                    )
                    SettingsColorSlider(
                        label = "Brightness",
                        value = selectedState.value,
                        color = selectedColor,
                        valueRange = 0f..1f,
                        onValueChange = { brightness -> updateActive { state -> state.copy(value = brightness) } },
                    )
                }
            }
            val lightPreview = com.example.ui.theme.lightSchemeForCustom(palette)
            val darkPreview = com.example.ui.theme.darkSchemeForCustom(palette)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    Modifier.weight(1f),
                    shape = MaterialTheme.shapes.medium,
                    color = lightPreview.primaryContainer,
                    contentColor = lightPreview.onPrimaryContainer,
                ) {
                    Text(
                        "Light preview",
                        Modifier.padding(vertical = 12.dp),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Surface(
                    Modifier.weight(1f),
                    shape = MaterialTheme.shapes.medium,
                    color = darkPreview.primaryContainer,
                    contentColor = darkPreview.onPrimaryContainer,
                ) {
                    Text(
                        "Dark preview",
                        Modifier.padding(vertical = 12.dp),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onApply,
                colors = ButtonDefaults.filledTonalButtonColors(),
            ) { Text("Save custom palette") }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CustomColorRoleRow(
    label: String,
    color: Color,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val fastEffectsColor = MaterialTheme.motionScheme.fastEffectsSpec<Color>()
    val containerColor by animateColorAsState(
        targetValue = if (selected) color.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surfaceContainer,
        animationSpec = fastEffectsColor,
        label = "customRoleContainer",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) color else Color.Transparent,
        animationSpec = fastEffectsColor,
        label = "customRoleBorder",
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        color = containerColor,
        border = androidx.compose.foundation.BorderStroke(2.dp, borderColor),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(Modifier.size(30.dp).clip(CircleShape).background(color))
            Column(Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Text(
                    color.toHexString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            RadioButton(selected = selected, onClick = null)
        }
    }
}

@Composable
private fun SettingsColorSlider(
    label: String,
    value: Float,
    color: Color,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.width(86.dp), style = MaterialTheme.typography.labelLarge)
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            modifier = Modifier.weight(1f),
            colors = SliderDefaults.colors(
                thumbColor = color,
                activeTrackColor = color,
            ),
        )
        Text(
            text = if (valueRange.endInclusive > 1f) "${value.toInt()}°" else "${(value * 100f).toInt()}%",
            modifier = Modifier.width(44.dp),
            textAlign = TextAlign.End,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private enum class CustomColorChannel(val title: String) {
    PRIMARY("Primary"),
    SECONDARY("Secondary"),
    TERTIARY("Tertiary"),
}

private data class HsvControlState(
    val hue: Float,
    val saturation: Float,
    val value: Float,
) {
    fun toColor(): Color = hsvColorForThemeEditor(hue, saturation, value)
}

private fun Color.hsvForSettings(): HsvControlState {
    val hsv = FloatArray(3)
    AndroidColor.colorToHSV(toArgb(), hsv)
    return HsvControlState(hsv[0], hsv[1], hsv[2])
}

private fun Color.toHexString(): String = "#%08X".format(toArgb())

private sealed interface UpdateStatus {
    data object Idle : UpdateStatus
    data object Checking : UpdateStatus
    data object Downloading : UpdateStatus
    data class Available(val release: GitHubReleaseInfo) : UpdateStatus
    data class UpToDate(val release: GitHubReleaseInfo) : UpdateStatus
    data class Failed(val message: String) : UpdateStatus
}

@Composable
fun AboutAppScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var updateStatus by remember { mutableStateOf<UpdateStatus>(UpdateStatus.Idle) }
    val busy = updateStatus is UpdateStatus.Checking || updateStatus is UpdateStatus.Downloading

    fun checkForUpdates() {
        if (busy) return
        scope.launch {
            updateStatus = UpdateStatus.Checking
            runCatching { GitHubUpdateChecker.fetchLatestRelease() }
                .onSuccess { release ->
                    updateStatus = if (GitHubUpdateChecker.isNewerVersion(release.tagName, BuildConfig.VERSION_NAME)) {
                        UpdateStatus.Available(release)
                    } else {
                        UpdateStatus.UpToDate(release)
                    }
                }
                .onFailure { error ->
                    updateStatus = UpdateStatus.Failed(error.message ?: "Could not check for updates.")
                }
        }
    }

    fun startInstall(release: GitHubReleaseInfo) {
        if (!GitHubUpdateChecker.canRequestInstallPackages(context)) {
            context.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${context.packageName}"),
                )
            )
            return
        }
        scope.launch {
            updateStatus = UpdateStatus.Downloading
            runCatching {
                GitHubUpdateChecker.downloadApk(context, release.apk).also {
                    GitHubUpdateChecker.launchInstaller(context, it)
                }
            }.onFailure { error ->
                updateStatus = UpdateStatus.Failed(error.message ?: "Could not download the update.")
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SettingsHeader(
                eyebrow = "ABOUT APP",
                title = "Card Game Hub.",
                onBack = onBack
            )
        }
        item {
            AnimatedSettingsEntry(
                icon = Icons.Default.Refresh,
                title = "Check for updates",
                subtitle = when (val status = updateStatus) {
                    UpdateStatus.Idle -> "Look for a newer GitHub release."
                    UpdateStatus.Checking -> "Checking GitHub releases…"
                    UpdateStatus.Downloading -> "Downloading the update…"
                    is UpdateStatus.Available -> "Version ${status.release.tagName} is available."
                    is UpdateStatus.UpToDate -> GitHubUpdateChecker.upToDateMessage(
                        BuildConfig.VERSION_NAME,
                        status.release.tagName,
                    )
                    is UpdateStatus.Failed -> status.message
                },
                onClick = ::checkForUpdates,
                trailing = if (busy) Icons.Default.Refresh else Icons.AutoMirrored.Filled.ArrowForward,
                busy = busy,
            )
        }
        if (updateStatus is UpdateStatus.Checking || updateStatus is UpdateStatus.Downloading) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Text(
                        text = if (updateStatus is UpdateStatus.Checking) "Checking GitHub…" else "Downloading APK…",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        val available = (updateStatus as? UpdateStatus.Available)?.release
        if (available != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = ExpressiveCorners.ExtraExtraLarge,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(available.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            text = available.notes.ifBlank { "A new version is ready to install." }.take(240),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Button(
                            onClick = { startInstall(available) },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Download and install")
                        }
                    }
                }
            }
        }
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = ExpressiveCorners.ExtraExtraLarge,
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text("Version ${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                    Text(
                        "Build ${BuildConfig.VERSION_CODE}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        item {
            SettingsEntry(
                icon = Icons.Default.Code,
                title = "GitHub project",
                subtitle = "Source code and published releases.",
                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SOURCE_URL))) },
                trailing = Icons.AutoMirrored.Filled.OpenInNew,
                index = 0,
                count = 2
            )
        }
        item {
            SettingsEntry(
                icon = Icons.Default.Download,
                title = "GitHub releases",
                subtitle = "Published versions, APKs, and release notes.",
                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_RELEASES_PAGE_URL))) },
                trailing = Icons.AutoMirrored.Filled.OpenInNew,
                index = 1,
                count = 2,
            )
        }
    }
}

@Composable
private fun SettingsHeader(eyebrow: String, title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        ExpressiveBackButton(
            onClick = onBack,
            contentDescription = "Back",
            size = 48.dp,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.1.sp,
            )
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
            )
        }
    }
}

@Composable
private fun AppearanceSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    enabled: Boolean = true,
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        enabled = enabled,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AnimatedSettingsEntry(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    trailing: ImageVector,
    busy: Boolean,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val corner by animateDpAsState(
        targetValue = if (pressed) 18.dp else 28.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "updateEntryCorner",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = fastSpatialFloat,
        label = "updateEntryScale",
    )
    val trailingRotation by animateFloatAsState(
        targetValue = if (busy) 180f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "updateEntryIconRotation",
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(corner))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier.size(40.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(26.dp))
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Icon(
            trailing,
            contentDescription = null,
            modifier = Modifier
                .size(24.dp)
                .graphicsLayer { rotationZ = trailingRotation },
        )
    }
}

@Composable
private fun SettingsEntry(
    icon: ImageVector,
    title: String,
    subtitle: String,
    index: Int = 0,
    count: Int = 1,
    onClick: () -> Unit,
    trailing: ImageVector = Icons.AutoMirrored.Filled.ArrowForward
) {
    SegmentedListItem(
        onClick = onClick,
        shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        leadingContent = {
            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
            }
        },
        supportingContent = { Text(subtitle) },
        trailingContent = { Icon(trailing, contentDescription = null) },
        content = { Text(title) }
    )
}

@Composable
private fun NavigationAppearanceListRow(
    title: String,
    subtitle: String,
    selected: Boolean,
    index: Int,
    count: Int,
    onSelected: () -> Unit
) {
    SegmentedListItem(
        selected = selected,
        onClick = onSelected,
        shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        supportingContent = { Text(subtitle) },
        trailingContent = { RadioButton(selected = selected, onClick = null) },
        content = { Text(title) }
    )
}
