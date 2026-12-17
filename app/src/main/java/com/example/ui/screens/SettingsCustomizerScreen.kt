package com.example.ui.screens

import android.content.Intent
import android.graphics.Color as AndroidColor
import android.net.Uri
import android.provider.Settings
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewCompact
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BuildConfig
import com.example.NavigationAppearance
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.theme.CustomPalette
import com.example.ui.theme.ExpressiveCorners
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.hsvColorForThemeEditor
import com.example.ui.theme.palettePreviewTones
import com.example.ui.theme.previewOnColor
import com.example.update.GITHUB_RELEASES_PAGE_URL
import com.example.update.GitHubReleaseInfo
import com.example.update.GitHubUpdateChecker
import kotlinx.coroutines.launch

private const val SOURCE_URL = "https://github.com/VK2012K2012/Card-Game-App"

private sealed interface UpdateStatus {
    data object Idle : UpdateStatus
    data object Checking : UpdateStatus
    data object Downloading : UpdateStatus
    data class Available(val release: GitHubReleaseInfo) : UpdateStatus
    data class UpToDate(val release: GitHubReleaseInfo) : UpdateStatus
    data class Failed(val message: String) : UpdateStatus
}

// ---------------------------------------------------------------------
// Main Settings List (clean ChatGPT / M3 Expressive grouped cards)
// ---------------------------------------------------------------------

@Composable
fun SettingsCustomizerScreen(
    themeSummary: String,
    currentAppearance: NavigationAppearance,
    useGoogleSansFlex: Boolean,
    onOpenDesign: () -> Unit,
    onOpenAbout: () -> Unit,
    onToggleCompactNav: () -> Unit,
    onGoogleSansFlexChange: (Boolean) -> Unit,
) {
    val context = LocalContext.current
    val isCompactNav = currentAppearance == NavigationAppearance.COMPACT

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
            ) {
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                )
            }
        }

        item {
            SettingsGroup(title = "APPEARANCE") {
                SettingsRow(
                    icon = Icons.Default.Palette,
                    iconContainer = MaterialTheme.colorScheme.primaryContainer,
                    iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
                    title = "Theme & colors",
                    subtitle = themeSummary,
                    onClick = onOpenDesign,
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.ViewCompact,
                    iconContainer = MaterialTheme.colorScheme.secondaryContainer,
                    iconTint = MaterialTheme.colorScheme.onSecondaryContainer,
                    title = "Compact bottom bar",
                    subtitle = if (isCompactNav) "52 dp · Icons only" else "64 dp · Icons and labels",
                    onClick = onToggleCompactNav,
                    trailing = {
                        Switch(
                            checked = isCompactNav,
                            onCheckedChange = { onToggleCompactNav() },
                        )
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.TextFields,
                    iconContainer = MaterialTheme.colorScheme.tertiaryContainer,
                    iconTint = MaterialTheme.colorScheme.onTertiaryContainer,
                    title = "Google Sans Flex",
                    subtitle = if (useGoogleSansFlex) "Variable font enabled" else "System default font",
                    onClick = { onGoogleSansFlexChange(!useGoogleSansFlex) },
                    trailing = {
                        Switch(
                            checked = useGoogleSansFlex,
                            onCheckedChange = onGoogleSansFlexChange,
                        )
                    },
                )
            }
        }

        item {
            SettingsGroup(title = "ABOUT") {
                SettingsRow(
                    icon = Icons.Default.Info,
                    iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    title = "About Card Game Hub",
                    subtitle = "v${BuildConfig.VERSION_NAME} · Build ${BuildConfig.VERSION_CODE}",
                    onClick = onOpenAbout,
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.Code,
                    iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    title = "Source code",
                    subtitle = "View on GitHub",
                    onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SOURCE_URL)))
                    },
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.Download,
                    iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    title = "Releases",
                    subtitle = "Published APKs & notes",
                    onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_RELEASES_PAGE_URL)))
                    },
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
            }
        }
    }
}

// ---------------------------------------------------------------------
// Theme & Appearance Subpage
// ---------------------------------------------------------------------

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DesignCustomizationScreen(
    currentMode: ThemeMode,
    systemTheme: Boolean,
    amoledBlack: Boolean,
    currentPalette: PaletteOption,
    currentCustom: CustomPalette?,
    currentAppearance: NavigationAppearance,
    useGoogleSansFlex: Boolean,
    onModeChange: (ThemeMode) -> Unit,
    onSystemThemeChange: (Boolean) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
    onCustomApply: (CustomPalette) -> Unit,
    onAppearanceChange: (NavigationAppearance) -> Unit,
    onGoogleSansFlexChange: (Boolean) -> Unit,
    onBack: () -> Unit,
) {
    var showCustom by remember { mutableStateOf(currentCustom != null) }
    var primaryColor by remember(currentCustom) {
        mutableStateOf((currentCustom?.primaryColor ?: currentPalette.primary).hsvForSettings())
    }
    var secondaryColor by remember(currentCustom) {
        mutableStateOf((currentCustom?.secondaryColor ?: currentPalette.secondary).hsvForSettings())
    }
    var tertiaryColor by remember(currentCustom) {
        mutableStateOf((currentCustom?.tertiaryColor ?: currentPalette.tertiary).hsvForSettings())
    }

    val accentFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
    val accentFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            SettingsTopBar(title = "Theme & colors", onBack = onBack)
        }

        item {
            SettingsGroup(title = "THEME MODE") {
                SettingsRow(
                    icon = Icons.Default.Tune,
                    iconContainer = MaterialTheme.colorScheme.primaryContainer,
                    iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
                    title = "Follow system theme",
                    subtitle = if (systemTheme) "Uses wallpaper dynamic colors" else "Manual theme mode",
                    onClick = { onSystemThemeChange(!systemTheme) },
                    trailing = {
                        Switch(
                            checked = systemTheme,
                            onCheckedChange = onSystemThemeChange,
                        )
                    },
                )
                if (!systemTheme) {
                    GroupDivider()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ThemeModePill(
                            label = "Light",
                            icon = Icons.Default.LightMode,
                            selected = currentMode == ThemeMode.LIGHT,
                            onClick = { onModeChange(ThemeMode.LIGHT) },
                            modifier = Modifier.weight(1f),
                        )
                        ThemeModePill(
                            label = "Dark",
                            icon = Icons.Default.DarkMode,
                            selected = currentMode == ThemeMode.DARK,
                            onClick = { onModeChange(ThemeMode.DARK) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (currentMode == ThemeMode.DARK) {
                        GroupDivider()
                        SettingsRow(
                            icon = Icons.Default.DarkMode,
                            iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                            iconTint = MaterialTheme.colorScheme.onSurface,
                            title = "AMOLED pure black",
                            subtitle = "True #000000 surfaces in dark mode",
                            onClick = { onAmoledBlackChange(!amoledBlack) },
                            trailing = {
                                Switch(
                                    checked = amoledBlack,
                                    onCheckedChange = onAmoledBlackChange,
                                )
                            },
                        )
                    }
                }
            }
        }

        if (!systemTheme) {
            item {
                AnimatedContent(
                    targetState = showCustom,
                    transitionSpec = { fadeIn(accentFadeIn) togetherWith fadeOut(accentFadeOut) },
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
                            onChoosePreset = { showCustom = false },
                            onApply = {
                                onCustomApply(
                                    CustomPalette(
                                        primaryColor.toColor().toArgb(),
                                        secondaryColor.toColor().toArgb(),
                                        tertiaryColor.toColor().toArgb(),
                                    )
                                )
                            },
                        )
                    } else {
                        SettingsGroup(title = "ACCENT COLOR") {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                PaletteCatalog.featured.chunked(3).forEach { rowItems ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        rowItems.forEach { option ->
                                            PaletteSwatchTile(
                                                option = option,
                                                selected = currentCustom == null && currentPalette.id == option.id,
                                                onClick = { onPaletteChange(option) },
                                                modifier = Modifier.weight(1f),
                                            )
                                        }
                                        repeat(3 - rowItems.size) {
                                            Spacer(Modifier.weight(1f))
                                        }
                                    }
                                }
                                TextButton(
                                    onClick = { showCustom = true },
                                    modifier = Modifier.align(Alignment.End),
                                ) {
                                    Icon(Icons.Default.Palette, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Custom colors")
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            SettingsGroup(title = "NAVIGATION BAR") {
                NavigationChoiceRow(
                    title = "Standard",
                    subtitle = "64 dp height · icons and labels",
                    selected = currentAppearance == NavigationAppearance.STANDARD,
                    onClick = { onAppearanceChange(NavigationAppearance.STANDARD) },
                )
                GroupDivider()
                NavigationChoiceRow(
                    title = "Compact",
                    subtitle = "52 dp height · icons only",
                    selected = currentAppearance == NavigationAppearance.COMPACT,
                    onClick = { onAppearanceChange(NavigationAppearance.COMPACT) },
                )
            }
        }

        item {
            SettingsGroup(title = "TYPOGRAPHY") {
                SettingsRow(
                    icon = Icons.Default.TextFields,
                    iconContainer = MaterialTheme.colorScheme.tertiaryContainer,
                    iconTint = MaterialTheme.colorScheme.onTertiaryContainer,
                    title = "Google Sans Flex",
                    subtitle = if (useGoogleSansFlex) "Using variable font" else "Using system default font",
                    onClick = { onGoogleSansFlexChange(!useGoogleSansFlex) },
                    trailing = {
                        Switch(
                            checked = useGoogleSansFlex,
                            onCheckedChange = onGoogleSansFlexChange,
                        )
                    },
                )
            }
        }
    }
}

// ---------------------------------------------------------------------
// About App Subpage
// ---------------------------------------------------------------------

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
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
        contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            SettingsTopBar(title = "About", onBack = onBack)
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = ExpressiveCorners.ExtraExtraLarge,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 28.dp, horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Style,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                    Text(
                        text = "Card Game Hub",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                    ) {
                        Text(
                            text = "Version ${BuildConfig.VERSION_NAME} · Build ${BuildConfig.VERSION_CODE}",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                }
            }
        }

        val available = (updateStatus as? UpdateStatus.Available)?.release
        if (available != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = ExpressiveCorners.CardGroup,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(available.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            text = available.notes.ifBlank { "A newer version is ready to install." }.take(240),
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
            SettingsGroup(title = "UPDATES & LINKS") {
                val spin by animateFloatAsState(
                    targetValue = if (busy) 180f else 0f,
                    animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
                    label = "updateSpin",
                )
                SettingsRow(
                    icon = Icons.Default.Refresh,
                    iconContainer = MaterialTheme.colorScheme.primaryContainer,
                    iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
                    title = "Check for updates",
                    subtitle = when (val status = updateStatus) {
                        UpdateStatus.Idle -> "Look for a newer GitHub release"
                        UpdateStatus.Checking -> "Checking GitHub releases…"
                        UpdateStatus.Downloading -> "Downloading update…"
                        is UpdateStatus.Available -> "Version ${status.release.tagName} available"
                        is UpdateStatus.UpToDate -> GitHubUpdateChecker.upToDateMessage(
                            BuildConfig.VERSION_NAME,
                            status.release.tagName,
                        )
                        is UpdateStatus.Failed -> status.message
                    },
                    onClick = ::checkForUpdates,
                    trailing = {
                        if (busy) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                            )
                        } else {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                modifier = Modifier.graphicsLayer { rotationZ = spin },
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.Code,
                    iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    title = "GitHub repository",
                    subtitle = "Source code & issue tracker",
                    onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SOURCE_URL)))
                    },
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
                GroupDivider()
                SettingsRow(
                    icon = Icons.Default.Download,
                    iconContainer = MaterialTheme.colorScheme.surfaceContainerHighest,
                    iconTint = MaterialTheme.colorScheme.onSurface,
                    title = "GitHub releases",
                    subtitle = "Published APKs & changelogs",
                    onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_RELEASES_PAGE_URL)))
                    },
                    trailing = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                )
            }
        }
    }
}

// ---------------------------------------------------------------------
// Shared Reusable Settings Primitives
// ---------------------------------------------------------------------

@Composable
private fun SettingsTopBar(title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ExpressiveBackButton(onClick = onBack, contentDescription = "Back", size = 42.dp)
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun SettingsGroup(
    title: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = 12.dp),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.8.sp,
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = ExpressiveCorners.CardGroup,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Column(content = content)
        }
    }
}

@Composable
private fun GroupDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 68.dp, end = 16.dp),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
    )
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    iconContainer: Color,
    iconTint: Color,
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit,
    trailing: @Composable () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = iconTint,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        trailing()
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ThemeModePill(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val container by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "themeModePillBg",
    )
    val content by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "themeModePillFg",
    )
    Surface(
        modifier = modifier
            .height(48.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = container,
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp),
        ) {
            Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(label, color = content, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun NavigationChoiceRow(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PaletteSwatchTile(
    option: PaletteOption,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>(),
        label = "swatchScale",
    )
    val corner by animateDpAsState(
        targetValue = if (selected) 24.dp else 18.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "swatchCorner",
    )
    val border by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "swatchBorder",
    )
    val checkFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
    val checkFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
    val checkScaleIn = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val checkScaleOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()

    val tones = palettePreviewTones(option)
    Surface(
        modifier = modifier
            .height(92.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(corner))
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick),
        shape = RoundedCornerShape(corner),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(2.dp, border),
    ) {
        Box(Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Canvas(modifier = Modifier.size(34.dp)) {
                    drawCircle(color = tones.primary)
                    drawArc(
                        color = tones.secondary,
                        startAngle = 0f,
                        sweepAngle = 120f,
                        useCenter = true,
                    )
                    drawArc(
                        color = tones.tertiary,
                        startAngle = 120f,
                        sweepAngle = 120f,
                        useCenter = true,
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = option.name,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            }
            AnimatedVisibility(
                visible = selected,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp),
                enter = fadeIn(checkFadeIn) + scaleIn(initialScale = 0.6f, animationSpec = checkScaleIn),
                exit = fadeOut(checkFadeOut) + scaleOut(targetScale = 0.6f, animationSpec = checkScaleOut),
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(13.dp),
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// Custom Palette Editor (clean & hoisted motionScheme specs)
// ---------------------------------------------------------------------

private enum class CustomColorChannel(val title: String) {
    PRIMARY("Primary"),
    SECONDARY("Secondary"),
    TERTIARY("Tertiary"),
}

private data class HsvControlState(val hue: Float, val saturation: Float, val value: Float) {
    fun toColor(): Color = hsvColorForThemeEditor(hue, saturation, value)
}

private fun Color.hsvForSettings(): HsvControlState {
    val hsv = FloatArray(3)
    AndroidColor.colorToHSV(toArgb(), hsv)
    return HsvControlState(hsv[0], hsv[1].coerceIn(0f, 1f), hsv[2].coerceIn(0f, 1f))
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
    onChoosePreset: () -> Unit,
    onApply: () -> Unit,
) {
    var activeChannel by remember { mutableStateOf(CustomColorChannel.PRIMARY) }
    val activeState = when (activeChannel) {
        CustomColorChannel.PRIMARY -> primary
        CustomColorChannel.SECONDARY -> secondary
        CustomColorChannel.TERTIARY -> tertiary
    }

    fun updateActive(update: (HsvControlState) -> HsvControlState) {
        val next = update(activeState)
        when (activeChannel) {
            CustomColorChannel.PRIMARY -> onPrimaryChange(next)
            CustomColorChannel.SECONDARY -> onSecondaryChange(next)
            CustomColorChannel.TERTIARY -> onTertiaryChange(next)
        }
    }

    val roleFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
    val roleFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
    val roleSlideIn = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
    val roleSlideOut = MaterialTheme.motionScheme.fastSpatialSpec<IntOffset>()

    SettingsGroup(title = "CUSTOM COLORS") {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            TextButton(onClick = onChoosePreset) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Back to presets")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                CustomColorChannel.entries.forEach { channel ->
                    val swatchColor = when (channel) {
                        CustomColorChannel.PRIMARY -> primary.toColor()
                        CustomColorChannel.SECONDARY -> secondary.toColor()
                        CustomColorChannel.TERTIARY -> tertiary.toColor()
                    }
                    val selected = activeChannel == channel
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(CircleShape)
                            .clickable { activeChannel = channel },
                        shape = CircleShape,
                        color = if (selected) swatchColor else MaterialTheme.colorScheme.surfaceContainerHigh,
                        border = if (selected) BorderStroke(2.dp, MaterialTheme.colorScheme.outline) else null,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = channel.title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = if (selected) previewOnColor(swatchColor) else MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }
            AnimatedContent(
                targetState = activeChannel,
                transitionSpec = {
                    (fadeIn(roleFadeIn) + slideInVertically(initialOffsetY = { it / 5 }, animationSpec = roleSlideIn))
                        .togetherWith(
                            fadeOut(roleFadeOut) + slideOutVertically(targetOffsetY = { -it / 5 }, animationSpec = roleSlideOut)
                        )
                },
                label = "customRoleSliders",
            ) { channel ->
                val state = when (channel) {
                    CustomColorChannel.PRIMARY -> primary
                    CustomColorChannel.SECONDARY -> secondary
                    CustomColorChannel.TERTIARY -> tertiary
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Hue", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Slider(
                        value = state.hue,
                        onValueChange = { v -> updateActive { it.copy(hue = v) } },
                        valueRange = 0f..360f,
                    )
                    Text("Saturation", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Slider(
                        value = state.saturation,
                        onValueChange = { v -> updateActive { it.copy(saturation = v) } },
                        valueRange = 0f..1f,
                    )
                    Text("Brightness", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Slider(
                        value = state.value,
                        onValueChange = { v -> updateActive { it.copy(value = v) } },
                        valueRange = 0.15f..1f,
                    )
                }
            }
            Button(
                onClick = onApply,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Apply custom palette")
            }
        }
    }
}
