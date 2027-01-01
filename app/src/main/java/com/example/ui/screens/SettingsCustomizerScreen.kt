package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.expandVertically
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import com.example.ui.theme.ThemePreferences
import com.example.ui.theme.SavedCustomPalette
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenu
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Add
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FontDownload
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.NavigationAppearance
import com.example.ui.theme.CustomPalette
import com.example.ui.components.HapticsUtil
import com.example.ui.components.MotionScale
import com.example.ui.components.SoundManager
import com.example.ui.i18n.LocalAppStrings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Psychology
import com.example.durak.ai.AiCoachModelManager
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.TextButton
import com.example.data.AppBackupManager
import com.example.data.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.palettePreviewTones
import com.example.feedback.GitHubIssueReporter
import com.example.update.GitHubReleaseInfo
import com.example.update.GitHubUpdateChecker
import com.example.update.UpdateCheckResult
import kotlinx.coroutines.launch

private const val GITHUB_REPO_URL = "https://github.com/VK2012K2012/Card-Game-App"

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SettingsCustomizerScreen(
    themeSummary: String,
    onOpenDesign: () -> Unit,
    onOpenAbout: () -> Unit,
    onLanguageChange: (String) -> Unit = {},
) {
    val strings = LocalAppStrings.current
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = remember(ctx) { ctx.getSharedPreferences("appearance_prefs", android.content.Context.MODE_PRIVATE) }
    val hapticContext = LocalContext.current
    val itemColors = ListItemDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    )

    var hapticLevel by remember { mutableIntStateOf(com.example.ui.theme.ThemePreferences.readHapticLevel(prefs)) }
    var animationSpeed by remember { mutableIntStateOf(com.example.ui.theme.ThemePreferences.readAnimationSpeed(prefs)) }
    var soundEnabled by remember { mutableStateOf(com.example.ui.theme.ThemePreferences.readSoundEnabled(prefs)) }
    var aiCoachEnabled by remember { mutableStateOf(com.example.ui.theme.ThemePreferences.readAiCoachEnabled(prefs)) }
    var aiPackInstalled by remember { mutableStateOf(AiCoachModelManager.getInstalledModel(ctx)) }
    var aiPackDownloading by remember { mutableStateOf(false) }
    var aiModelUpdate by remember { mutableStateOf<com.example.durak.ai.CoachModelUpdateInfo?>(null) }
    val aiReadiness = remember(ctx) { AiCoachModelManager.checkDeviceReadiness(ctx) }

    var selectedLang by remember { mutableStateOf(com.example.ui.theme.ThemePreferences.readLanguage(prefs)) }

    LaunchedEffect(aiCoachEnabled) {
        if (aiCoachEnabled) {
            AiCoachModelManager.checkForUpdate(ctx, selectedLang.ifBlank { java.util.Locale.getDefault().language })
                .onSuccess { info ->
                    aiModelUpdate = info
                    if (info.isUpdateAvailable && aiPackInstalled == null && aiReadiness.isSupported) {
                        aiPackDownloading = true
                        AiCoachModelManager.downloadModel(ctx)
                            .onSuccess { model -> aiPackInstalled = model }
                        aiPackDownloading = false
                    }
                }
        }
    }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var showClearDialog by remember { mutableStateOf(false) }
    var showLanguageSheet by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json"),
    ) { uri ->
        if (uri != null) {
            scope.launch {
                AppBackupManager.exportToUri(ctx, uri, prefs)
                    .onSuccess { statusMessage = strings.backupSaved }
                    .onFailure { statusMessage = it.message ?: strings.exportFailed }
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null) {
            scope.launch {
                AppBackupManager.importFromUri(ctx, uri, prefs)
                    .onSuccess { count ->
                        hapticLevel = com.example.ui.theme.ThemePreferences.readHapticLevel(prefs)
                        HapticsUtil.intensityLevel = hapticLevel
                        animationSpeed = com.example.ui.theme.ThemePreferences.readAnimationSpeed(prefs)
                        soundEnabled = com.example.ui.theme.ThemePreferences.readSoundEnabled(prefs)
                        aiCoachEnabled = com.example.ui.theme.ThemePreferences.readAiCoachEnabled(prefs)
                        selectedLang = com.example.ui.theme.ThemePreferences.readLanguage(prefs)
                        statusMessage = String.format(strings.backupRestoredFmt, count)
                    }
                    .onFailure { statusMessage = it.message ?: strings.restoreFailed }
            }
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text(strings.clearHistoryDialogTitle, fontWeight = FontWeight.Bold) },
            text = { Text(strings.clearHistoryDialogBody) },
            confirmButton = {
                Button(onClick = {
                    showClearDialog = false
                    scope.launch {
                        withContext(Dispatchers.IO) {
                            AppDatabase.getDatabase(ctx).gameDao().clearMatchHistory()
                        }
                        HapticsUtil.heavy(ctx)
                        statusMessage = strings.historyCleared
                    }
                }) {
                    Text(strings.clearAction)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text(strings.cancelAction)
                }
            },
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .statusBarsPadding()
                    .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = strings.settingsTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = strings.settingsSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            if (statusMessage != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = statusMessage.orEmpty(),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(onClick = { statusMessage = null }) {
                                Text("OK")
                            }
                        }
                    }
                }
            }

            // 1. CUSTOMIZATION (Design, Vibration, Animations)
            item {
                SectionLabel(strings.sectionCustomization)
                Spacer(Modifier.height(8.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SegmentedListItem(
                        onClick = onOpenDesign,
                        shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.Palette,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = { Text(themeSummary, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        trailingContent = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                        content = { Text(strings.designTitle, fontWeight = FontWeight.SemiBold) },
                    )

                    Text(
                        text = strings.vibrationTitle,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp),
                    )
                    val hapticOptions = listOf(0 to strings.vibrationOff, 1 to strings.vibrationLight, 2 to strings.vibrationMed, 3 to strings.vibrationStrong)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    ) {
                        hapticOptions.forEachIndexed { index, (level, label) ->
                            val checked = hapticLevel == level
                            ToggleButton(
                                checked = checked,
                                onCheckedChange = {
                                    hapticLevel = level
                                    HapticsUtil.intensityLevel = level
                                    com.example.ui.theme.ThemePreferences.writeHapticLevel(prefs, level)
                                    if (level > 0) HapticsUtil.click(ctx, level)
                                },
                                shapes = when (index) {
                                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                    hapticOptions.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                },
                                colors = ToggleButtonDefaults.colors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                ),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .semantics { role = Role.RadioButton },
                            ) {
                                Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }

                    Text(
                        text = strings.animationsTitle,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp),
                    )
                    val animOptions = listOf(0 to strings.animFast, 1 to strings.animNormal, 2 to strings.animSlow)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    ) {
                        animOptions.forEachIndexed { index, (speed, label) ->
                            val checked = animationSpeed == speed
                            ToggleButton(
                                checked = checked,
                                onCheckedChange = {
                                    animationSpeed = speed
                                    com.example.ui.theme.ThemePreferences.writeAnimationSpeed(prefs, speed)
                                    MotionScale.speedLevel = speed
                                    SoundManager.playTap()
                                    HapticsUtil.click(ctx)
                                },
                                shapes = when (index) {
                                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                    animOptions.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                },
                                colors = ToggleButtonDefaults.colors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                ),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .semantics { role = Role.RadioButton },
                            ) {
                                Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }

            // 2. GENERAL (Sound effects, Language)
            item {
                SectionLabel(strings.sectionGeneral)
                Spacer(Modifier.height(8.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    SegmentedListItem(
                        onClick = {
                            soundEnabled = !soundEnabled
                            com.example.ui.theme.ThemePreferences.writeSoundEnabled(prefs, soundEnabled)
                                SoundManager.enabled = soundEnabled
                                if (soundEnabled) SoundManager.playTap()
                            HapticsUtil.click(ctx)
                        },
                        shapes = ListItemDefaults.segmentedShapes(index = 0, count = 3),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = androidx.compose.material.icons.Icons.AutoMirrored.Filled.VolumeUp,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = { Text(strings.soundEffectsSubtitle) },
                        trailingContent = { Switch(checked = soundEnabled, onCheckedChange = null) },
                        content = { Text(strings.soundEffectsTitle, fontWeight = FontWeight.SemiBold) },
                    )
                    SegmentedListItem(
                        onClick = {
                            if (aiPackDownloading) return@SegmentedListItem
                            HapticsUtil.click(ctx)
                            if (aiCoachEnabled) {
                                // Turning OFF automatically deletes the downloaded model to free space
                                aiCoachEnabled = false
                                com.example.ui.theme.ThemePreferences.writeAiCoachEnabled(prefs, false)
                                AiCoachModelManager.deleteModel(ctx)
                                aiPackInstalled = null
                                aiModelUpdate = null
                            } else {
                                // Turning ON checks device storage and downloads the latest model from GitHub
                                if (!aiReadiness.isSupported) {
                                    statusMessage = strings.aiPackLowStorage
                                    return@SegmentedListItem
                                }
                                aiPackDownloading = true
                                scope.launch {
                                    AiCoachModelManager.downloadModel(ctx)
                                        .onSuccess { model ->
                                            aiPackInstalled = model
                                            aiCoachEnabled = true
                                            com.example.ui.theme.ThemePreferences.writeAiCoachEnabled(prefs, true)
                                            aiModelUpdate = null
                                        }
                                        .onFailure {
                                            statusMessage = strings.aiPackError
                                        }
                                    aiPackDownloading = false
                                }
                            }
                        },
                        shapes = ListItemDefaults.segmentedShapes(index = 1, count = 3),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.Psychology,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = {
                            val sub = when {
                                aiPackDownloading -> strings.aiPackDownloading
                                aiCoachEnabled && aiModelUpdate?.isUpdateAvailable == true ->
                                    "${strings.aiPackTitle} · v${aiModelUpdate?.latestVersion.orEmpty()}"
                                aiCoachEnabled && aiPackInstalled != null ->
                                    String.format(
                                        strings.aiPackInstalledFmt,
                                        aiPackInstalled?.version.orEmpty(),
                                        ((aiPackInstalled?.sizeBytes ?: 0L) / 1024L).coerceAtLeast(1L),
                                    )
                                !aiReadiness.isSupported -> strings.aiPackLowStorage
                                else -> strings.aiPackNotInstalled
                            }
                            Text(sub)
                        },
                        trailingContent = {
                            Switch(
                                checked = aiCoachEnabled,
                                onCheckedChange = null,
                                enabled = !aiPackDownloading,
                            )
                        },
                        content = { Text(strings.reviewCoachTitle, fontWeight = FontWeight.SemiBold) },
                    )
                }

                val languages = listOf(
                    "" to strings.languageSystem,
                    "en" to "English",
                    "uk" to "Українська",
                    "pl" to "Polski",
                    "de" to "Deutsch",
                    "es" to "Español",
                    "fr" to "Français",
                    "it" to "Italiano",
                )
                val activeLanguageLabel = languages.firstOrNull { it.first == selectedLang }?.second ?: strings.languageSystem
                Spacer(Modifier.height(ListItemDefaults.SegmentedGap))
                SegmentedListItem(
                    onClick = { showLanguageSheet = true },
                    shapes = ListItemDefaults.segmentedShapes(index = 2, count = 3),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.Language,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = { Text(activeLanguageLabel) },
                    trailingContent = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    content = { Text(strings.languageTitle, fontWeight = FontWeight.SemiBold) },
                )
                if (showLanguageSheet) {
                    ModalBottomSheet(
                        onDismissRequest = { showLanguageSheet = false },
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .padding(bottom = 28.dp),
                            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                        ) {
                            Text(
                                text = strings.languageTitle,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                            )
                            languages.forEachIndexed { index, (tag, name) ->
                                val selected = selectedLang == tag
                                SegmentedListItem(
                                    onClick = {
                                        selectedLang = tag
                                        com.example.ui.theme.ThemePreferences.writeLanguage(prefs, tag)
                                        onLanguageChange(tag)
                                        HapticsUtil.click(ctx)
                                        val locale = if (tag.isBlank()) java.util.Locale.getDefault() else java.util.Locale.forLanguageTag(tag)
                                        java.util.Locale.setDefault(locale)
                                        showLanguageSheet = false
                                    },
                                    shapes = ListItemDefaults.segmentedShapes(index = index, count = languages.size),
                                    colors = ListItemDefaults.colors(
                                        containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                                    ),
                                    trailingContent = {
                                        if (selected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            )
                                        }
                                    },
                                    content = { Text(name, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) },
                                )
                            }
                        }
                    }
                }
            }

            // 3. DATA & BACKUP (.cghbackup export/restore + clear match history)
            item {
                SectionLabel(strings.sectionDataBackup)
                Spacer(Modifier.height(8.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    SegmentedListItem(
                        onClick = { exportLauncher.launch("card-game-hub.cghbackup") },
                        shapes = ListItemDefaults.segmentedShapes(index = 0, count = 3),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.SaveAlt,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = { Text(strings.exportBackupSubtitle) },
                        trailingContent = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                        content = { Text(strings.exportBackupTitle, fontWeight = FontWeight.SemiBold) },
                    )
                    SegmentedListItem(
                        onClick = { importLauncher.launch(arrayOf("*/*")) },
                        shapes = ListItemDefaults.segmentedShapes(index = 1, count = 3),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.Restore,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = { Text(strings.restoreBackupSubtitle) },
                        trailingContent = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                        content = { Text(strings.restoreBackupTitle, fontWeight = FontWeight.SemiBold) },
                    )
                    SegmentedListItem(
                        onClick = { showClearDialog = true },
                        shapes = ListItemDefaults.segmentedShapes(index = 2, count = 3),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.DeleteOutline,
                                containerColor = MaterialTheme.colorScheme.errorContainer,
                                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                            )
                        },
                        supportingContent = { Text(strings.clearHistorySubtitle) },
                        trailingContent = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                            )
                        },
                        content = { Text(strings.clearHistoryTitle, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.error) },
                    )
                }
            }

            // 4. APP (About & Updates)
            item {
                SectionLabel(strings.sectionApp)
                Spacer(Modifier.height(8.dp))
                SegmentedListItem(
                    onClick = onOpenAbout,
                    shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.Info,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = { Text(String.format(strings.aboutSubtitleFmt, BuildConfig.VERSION_NAME)) },
                    trailingContent = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    content = { Text(strings.aboutTitle, fontWeight = FontWeight.SemiBold) },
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
    monochrome: Boolean,
    currentPalette: PaletteOption,
    currentCustom: CustomPalette?,
    currentAppearance: NavigationAppearance,
    useGoogleSansFlex: Boolean,
    onModeChange: (ThemeMode) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onMonochromeChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
    onCustomApply: (CustomPalette) -> Unit,
    onToggleCompactNav: () -> Unit,
    onGoogleSansFlexChange: (Boolean) -> Unit,
    onBack: () -> Unit,
) {
    val dcsHaptics = LocalContext.current
    val dcsPrefs = remember(dcsHaptics) { dcsHaptics.getSharedPreferences("appearance_prefs", android.content.Context.MODE_PRIVATE) }
    var savedCustomPalettes by remember { mutableStateOf(ThemePreferences.readSavedCustomPalettes(dcsPrefs)) }
    var showCustomEditor by remember { mutableStateOf(false) }
    val itemColors = ListItemDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    )
    val isCompactNav = currentAppearance == NavigationAppearance.COMPACT

    val dStrings = LocalAppStrings.current
    val modeOptions = remember(dStrings) {
        listOf(
            Triple(ThemeMode.SYSTEM, dStrings.themeSystem, Icons.Default.BrightnessAuto),
            Triple(ThemeMode.LIGHT, dStrings.themeLight, Icons.Default.LightMode),
            Triple(ThemeMode.DARK, dStrings.themeDark, Icons.Default.DarkMode),
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { SettingsTopBar(title = dStrings.designTitle, onBack = onBack) },
    ) { innerPadding ->
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentPadding = PaddingValues(start = 16.dp, top = 4.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {

        // 1. THEME MODE (independent from color palette!)
        item {
            SectionLabel(LocalAppStrings.current.themeModeLabel)
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            ) {
                Surface(
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 12.dp, bottomEnd = 12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                    ) {
                        modeOptions.forEachIndexed { index, (mode, label, icon) ->
                            val checked = currentMode == mode
                            ToggleButton(
                                checked = checked,
                                onCheckedChange = { onModeChange(mode) },
                                shapes = when (index) {
                                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                    modeOptions.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                },
                                colors = ToggleButtonDefaults.colors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .semantics { role = Role.RadioButton },
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                                Text(
                                    text = label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }

                val hasAmoled = true
                val modeGroupCount = if (hasAmoled) 2 else 1
                if (hasAmoled) {
                    SegmentedListItem(
                        onClick = { onAmoledBlackChange(!amoledBlack) },
                        shapes = ListItemDefaults.segmentedShapes(index = 1, count = modeGroupCount),
                        colors = itemColors,
                        leadingContent = {
                            AdaptiveIconBadge(
                                icon = Icons.Default.DarkMode,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        },
                        supportingContent = { Text(LocalAppStrings.current.amoledSubtitle) },
                        trailingContent = {
                            Switch(checked = amoledBlack, onCheckedChange = null)
                        },
                        content = { Text(LocalAppStrings.current.amoledTitle, fontWeight = FontWeight.Medium) },
                    )
                }
            }
        }

        // 2. COLOR PALETTE (Pixel-style 3-tone circular swatches, always editable independently of theme mode)
        item {
            SectionLabel(LocalAppStrings.current.colorsLabel)
            Spacer(Modifier.height(8.dp))
            SegmentedListItem(
                onClick = { HapticsUtil.click(dcsHaptics); onMonochromeChange(!monochrome) },
                shapes = if (monochrome) ListItemDefaults.segmentedShapes(index = 0, count = 1)
                    else ListItemDefaults.segmentedShapes(index = 0, count = 2),
                colors = itemColors,
                leadingContent = {
                    AdaptiveIconBadge(
                        icon = Icons.Default.Palette,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                },
                supportingContent = { Text(LocalAppStrings.current.useDefaultColorsSubtitle) },
                trailingContent = {
                    Switch(checked = monochrome, onCheckedChange = null)
                },
                content = { Text(LocalAppStrings.current.useDefaultColors, fontWeight = FontWeight.Medium) },
            )
            Spacer(Modifier.height(if (monochrome) 0.dp else ListItemDefaults.SegmentedGap))
            AnimatedVisibility(
                visible = !monochrome,
                enter = expandVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeIn(MaterialTheme.motionScheme.defaultEffectsSpec()),
                exit = shrinkVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeOut(MaterialTheme.motionScheme.defaultEffectsSpec()),
            ) {
            AnimatedContent(
                targetState = showCustomEditor,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "paletteSection",
            ) { customOpen ->
                if (customOpen) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { showCustomEditor = false }
                                    .padding(vertical = 4.dp, horizontal = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = LocalAppStrings.current.backToPlay,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                                Text(
                                    text = dStrings.backToPresets,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            CustomSettingsPaletteEditor(
                                initial = currentCustom ?: CustomPalette(
                                    primary = currentPalette.seed,
                                    secondary = currentPalette.secondarySeed,
                                    tertiary = currentPalette.tertiarySeed,
                                ),
                                onApply = { custom ->
                                    savedCustomPalettes = ThemePreferences.addSavedCustomPalette(dcsPrefs, custom)
                                    onCustomApply(custom)
                                    showCustomEditor = false
                                },
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 24.dp, bottomEnd = 24.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(14.dp)
                                    .graphicsLayer { alpha = if (monochrome) 0.45f else 1f },
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                PaletteCatalog.featured.chunked(4).forEach { rowItems ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        rowItems.forEach { option ->
                                            val selected = !monochrome && currentCustom == null && currentPalette.id == option.id
                                            PixelPaletteSwatchTile(
                                                option = option,
                                                selected = selected,
                                                onClick = { HapticsUtil.click(dcsHaptics); if (monochrome) onMonochromeChange(false); onPaletteChange(option) },
                                                modifier = Modifier.weight(1f),
                                            )
                                        }
                                        repeat(4 - rowItems.size) {
                                            Spacer(Modifier.weight(1f))
                                        }
                                    }
                                }
                                // Saved custom palettes + native '+' add button (long-press any saved palette to delete)
                                val customRowItems = savedCustomPalettes.map<SavedCustomPalette, SavedCustomPalette?> { it } + listOf(null)
                                customRowItems.chunked(4).forEach { rowItems ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        rowItems.forEach { entry ->
                                            if (entry == null) {
                                                AddPalettePlusTile(
                                                    onClick = {
                                                        HapticsUtil.click(dcsHaptics)
                                                        showCustomEditor = true
                                                    },
                                                    modifier = Modifier.weight(1f),
                                                )
                                            } else {
                                                val isSelected = !monochrome &&
                                                    currentCustom?.primary == entry.palette.primary &&
                                                    currentCustom.secondary == entry.palette.secondary &&
                                                    currentCustom.tertiary == entry.palette.tertiary
                                                SavedCustomPaletteTile(
                                                    entry = entry,
                                                    selected = isSelected,
                                                    onClick = {
                                                        HapticsUtil.click(dcsHaptics)
                                                        if (monochrome) onMonochromeChange(false)
                                                        onCustomApply(entry.palette)
                                                    },
                                                    onDelete = {
                                                        HapticsUtil.click(dcsHaptics)
                                                        savedCustomPalettes = ThemePreferences.deleteSavedCustomPalette(dcsPrefs, entry.id)
                                                    },
                                                    modifier = Modifier.weight(1f),
                                                )
                                            }
                                        }
                                        repeat(4 - rowItems.size) {
                                            Spacer(Modifier.weight(1f))
                                        }
                                    }
                                }
                            }
                        }

                    }
                
                    }
                }
            }
        }

        // 3. TYPOGRAPHY & NAVIGATION (unified inside Design tab!)
        item {
            SectionLabel(dStrings.typographyNavLabel)
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            ) {
                SegmentedListItem(
                    onClick = { onGoogleSansFlexChange(!useGoogleSansFlex) },
                    shapes = ListItemDefaults.segmentedShapes(index = 0, count = 3),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.FontDownload,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = { Text(dStrings.defaultFontSubtitle) },
                    trailingContent = {
                        val useDefaultFont = !useGoogleSansFlex
                        Switch(checked = useDefaultFont, onCheckedChange = null)
                    },
                    content = { Text(dStrings.defaultFontTitle, fontWeight = FontWeight.Medium) },
                )

                SegmentedListItem(
                    onClick = onToggleCompactNav,
                    shapes = ListItemDefaults.segmentedShapes(index = 1, count = 3),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.ViewAgenda,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = { Text(dStrings.compactBarSubtitle) },
                    trailingContent = {
                        Switch(checked = isCompactNav, onCheckedChange = null)
                    },
                    content = { Text(dStrings.compactBarTitle, fontWeight = FontWeight.Medium) },
                )
            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AboutAppScreen(onBack: () -> Unit) {
    val aStrings = LocalAppStrings.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val itemColors = ListItemDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    )
    var updateStatus by remember { mutableStateOf<UpdateStatus>(UpdateStatus.Idle) }

    fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        runCatching { context.startActivity(intent) }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { SettingsTopBar(title = aStrings.aboutTitle, onBack = onBack) },
    ) { innerPadding ->
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentPadding = PaddingValues(start = 16.dp, top = 4.dp, end = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 26.dp, horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Style,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(34.dp),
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
                            text = String.format(aStrings.versionBuildFmt, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        )
                    }
                }
            }
        }

        when (val st = updateStatus) {
            is UpdateStatus.Available -> {
                item {
                    val sizeMb = if (st.release.apk.size > 0L) String.format("%.1f MB", st.release.apk.size / (1024f * 1024f)) else ""
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            AdaptiveIconBadge(
                                icon = Icons.Default.Refresh,
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = String.format(aStrings.checkUpdatesAvailableFmt, st.version),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                                if (sizeMb.isNotEmpty()) {
                                    Text(
                                        text = sizeMb,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                                    )
                                }
                            }
                            Button(
                                shapes = ButtonDefaults.shapes(),
                                onClick = {
                                    HapticsUtil.click(context)
                                    updateStatus = UpdateStatus.Downloading(st.version, 0L, st.release.apk.size)
                                    scope.launch {
                                        runCatching {
                                            GitHubUpdateChecker.downloadApk(
                                                context = context,
                                                asset = st.release.apk,
                                                onProgress = { dl, tot ->
                                                    updateStatus = UpdateStatus.Downloading(st.version, dl, tot)
                                                },
                                            )
                                        }.onSuccess { apk ->
                                            updateStatus = UpdateStatus.ReadyToInstall(st.version, apk)
                                            if (GitHubUpdateChecker.canRequestInstallPackages(context)) {
                                                runCatching { GitHubUpdateChecker.launchInstaller(context, apk) }
                                            }
                                        }.onFailure { err ->
                                            updateStatus = UpdateStatus.Failed(err.message ?: "Download failed")
                                        }
                                    }
                                },
                            ) {
                                Text(aStrings.updateAction)
                            }
                        }
                    }
                }
            }
            is UpdateStatus.Downloading -> {
                item {
                    val fraction = if (st.total > 0L) (st.downloaded.toFloat() / st.total.toFloat()).coerceIn(0f, 1f) else 0f
                    val dlMb = st.downloaded / (1024f * 1024f)
                    val totMb = if (st.total > 0L) st.total / (1024f * 1024f) else 0f
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = String.format(aStrings.downloadingFmt, st.version),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                                Text(
                                    text = if (totMb > 0f) String.format("%.1f / %.1f MB", dlMb, totMb) else String.format("%.1f MB", dlMb),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                            LinearProgressIndicator(
                                progress = { fraction },
                                modifier = Modifier.fillMaxWidth(),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            )
                        }
                    }
                }
            }
            is UpdateStatus.ReadyToInstall -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            AdaptiveIconBadge(
                                icon = Icons.Default.Check,
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            )
                            Text(
                                text = String.format(aStrings.checkUpdatesReadyFmt, st.version),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.weight(1f),
                            )
                            Button(
                                shapes = ButtonDefaults.shapes(),
                                onClick = {
                                    runCatching { GitHubUpdateChecker.launchInstaller(context, st.apk) }
                                },
                            ) {
                                Text(aStrings.installAction)
                            }
                        }
                    }
                }
            }
            else -> Unit
        }

        item {
            SectionLabel(aStrings.updatesSourceLabel)
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            ) {
                SegmentedListItem(
                    onClick = {
                        if (updateStatus !is UpdateStatus.Checking) {
                            updateStatus = UpdateStatus.Checking
                            scope.launch {
                                val result = GitHubUpdateChecker.checkLatestRelease(BuildConfig.VERSION_NAME)
                                updateStatus = when (result) {
                                    is UpdateCheckResult.UpToDate -> UpdateStatus.UpToDate(result.latestVersion)
                                    is UpdateCheckResult.UpdateAvailable -> UpdateStatus.Available(result.latestVersion, result.releaseUrl, result.release)
                                    is UpdateCheckResult.Failed -> UpdateStatus.Failed(result.message)
                                }
                            }
                        }
                    },
                    shapes = ListItemDefaults.segmentedShapes(index = 0, count = 2),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.Refresh,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = {
                        val subtitle = when (val status = updateStatus) {
                            UpdateStatus.Idle -> aStrings.checkUpdatesIdle
                            UpdateStatus.Checking -> aStrings.checkUpdatesChecking
                            is UpdateStatus.UpToDate -> String.format(aStrings.checkUpdatesUpToDateFmt, status.version)
                            is UpdateStatus.Available -> String.format(aStrings.checkUpdatesAvailableFmt, status.version)
                            is UpdateStatus.Downloading -> {
                                val dlMb = status.downloaded / (1024f * 1024f)
                                val totMb = if (status.total > 0L) status.total / (1024f * 1024f) else 0f
                                if (totMb > 0f) String.format("Downloading %.1f MB / %.1f MB", dlMb, totMb) else String.format("Downloading %.1f MB…", dlMb)
                            }
                            is UpdateStatus.ReadyToInstall -> "Version ${status.version} ready to install"
                            is UpdateStatus.Failed -> status.message
                        }
                        Text(subtitle)
                    },
                    trailingContent = {
                        if (updateStatus is UpdateStatus.Checking) {
                            LoadingIndicator(modifier = Modifier.size(28.dp))
                        } else {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                    content = { Text(aStrings.checkUpdatesTitle, fontWeight = FontWeight.Medium) },
                )

                SegmentedListItem(
                    onClick = { openUrl(GITHUB_REPO_URL) },
                    shapes = ListItemDefaults.segmentedShapes(index = 1, count = 2),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.Code,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    },
                    supportingContent = { Text(aStrings.githubRepoSubtitle) },
                    trailingContent = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    content = { Text(aStrings.githubRepoTitle, fontWeight = FontWeight.Medium) },
                )

                var showReportDialog by remember { mutableStateOf(false) }
                SegmentedListItem(
                    onClick = { showReportDialog = true },
                    shapes = ListItemDefaults.segmentedShapes(index = 2, count = 3),
                    colors = itemColors,
                    leadingContent = {
                        AdaptiveIconBadge(
                            icon = Icons.Default.BugReport,
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        )
                    },
                    supportingContent = {
                        val isUk = aStrings.navPlay == "Грати"
                        Text(if (isUk) "Надіслати прямо з додатку (без браузера)" else "Submit directly in-app (no browser)")
                    },
                    content = {
                        val isUk = aStrings.navPlay == "Грати"
                        Text(if (isUk) "Повідомити про баг" else "Report a bug", fontWeight = FontWeight.Medium)
                    },
                )

                if (showReportDialog) {
                    val isUk = aStrings.navPlay == "Грати"
                    var reportTitle by remember { mutableStateOf("") }
                    var reportBody by remember { mutableStateOf("") }
                    var relayInput by remember { mutableStateOf(GitHubIssueReporter.getRelayUrl(context)) }
                    var sending by remember { mutableStateOf(false) }
                    var resultMsg by remember { mutableStateOf<String?>(null) }

                    AlertDialog(
                        onDismissRequest = { if (!sending) showReportDialog = false },
                        title = { Text(if (isUk) "Надіслати баг-репорт" else "Send bug report") },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = reportTitle,
                                    onValueChange = { reportTitle = it },
                                    label = { Text(if (isUk) "Короткий заголовок" else "Short title") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                OutlinedTextField(
                                    value = reportBody,
                                    onValueChange = { reportBody = it },
                                    label = { Text(if (isUk) "Що сталося?" else "What happened?") },
                                    minLines = 3,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                OutlinedTextField(
                                    value = relayInput,
                                    onValueChange = { relayInput = it },
                                    label = { Text(if (isUk) "URL Relay (Cloudflare Worker)" else "Relay URL (Cloudflare Worker)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                resultMsg?.let { msg ->
                                    Text(
                                        text = msg,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                        },
                        confirmButton = {
                            Button(
                                enabled = !sending && reportTitle.isNotBlank() && reportBody.isNotBlank(),
                                shapes = ButtonDefaults.shapes(),
                                onClick = {
                                    sending = true
                                    resultMsg = null
                                    GitHubIssueReporter.saveRelayUrl(context, relayInput)
                                    scope.launch {
                                        val res = GitHubIssueReporter.submitIssue(
                                            context = context,
                                            title = reportTitle,
                                            description = reportBody,
                                        )
                                        sending = false
                                        resultMsg = res.message
                                        if (res.ok) {
                                            reportTitle = ""
                                            reportBody = ""
                                        }
                                    }
                                },
                            ) {
                                Text(if (sending) "..." else if (isUk) "Надіслати" else "Send")
                            }
                        },
                        dismissButton = {
                            TextButton(enabled = !sending, onClick = { showReportDialog = false }) {
                                Text(aStrings.cancelAction)
                            }
                        },
                    )
                }
            }
        }
    }
    }
}

private sealed interface UpdateStatus {
    data object Idle : UpdateStatus
    data object Checking : UpdateStatus
    data class UpToDate(val version: String) : UpdateStatus
    data class Available(val version: String, val url: String, val release: GitHubReleaseInfo) : UpdateStatus
    data class Downloading(val version: String, val downloaded: Long, val total: Long) : UpdateStatus
    data class ReadyToInstall(val version: String, val apk: java.io.File) : UpdateStatus
    data class Failed(val message: String) : UpdateStatus
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsTopBar(title: String, onBack: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                )
            }
        },
        windowInsets = TopAppBarDefaults.windowInsets,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainer,
        ),
    )
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 12.dp),
    )
}

@Composable
private fun AdaptiveIconBadge(
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(containerColor),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(20.dp),
        )
    }
}

/**
 * Native Android / Pixel Wallpaper & Style 3-tone circular palette swatch disc.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PixelPaletteSwatchTile(
    option: PaletteOption,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tones = remember(option.id) { palettePreviewTones(option) }
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val cornerRadius by animateDpAsState(
        targetValue = when {
            pressed -> 12.dp
            selected -> 22.dp
            else -> 18.dp
        },
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "swatchCorner",
    )
    val tileBg by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f)
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "swatchBg",
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(tileBg)
            .then(
                if (selected) {
                    Modifier.border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(cornerRadius))
                } else {
                    Modifier
                }
            )
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier.size(44.dp),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val p = tones.getOrElse(0) { option.seed }
                val s = tones.getOrElse(1) { option.secondarySeed }
                val t = tones.getOrElse(2) { option.tertiarySeed }
                // Top semicircle: Primary
                drawArc(color = p, startAngle = 180f, sweepAngle = 180f, useCenter = true)
                // Bottom-left quarter: Secondary
                drawArc(color = s, startAngle = 90f, sweepAngle = 90f, useCenter = true)
                // Bottom-right quarter: Tertiary
                drawArc(color = t, startAngle = 0f, sweepAngle = 90f, useCenter = true)
            }
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = LocalAppStrings.current.selectedLabel,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(13.dp),
                    )
                }
            }
        }
        Text(
            text = option.title.substringBefore(" "),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
    }
}

private data class HsvControlState(val hue: Float, val saturation: Float, val value: Float)

private fun Color.hsvForSettings(): HsvControlState {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(toArgb(), hsv)
    return HsvControlState(hsv[0], hsv[1], hsv[2])
}

private fun hsvColor(hue: Float, saturation: Float, value: Float): Color =
    Color(android.graphics.Color.HSVToColor(floatArrayOf(hue.coerceIn(0f, 360f), saturation.coerceIn(0f, 1f), value.coerceIn(0f, 1f))))

private fun Color.hexLabel(): String = String.format("#%06X", 0xFFFFFF and toArgb())

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CustomSettingsPaletteEditor(
    initial: CustomPalette,
    onApply: (CustomPalette) -> Unit,
) {
    var primary by remember(initial) { mutableStateOf(initial.primary) }
    var secondary by remember(initial) { mutableStateOf(initial.secondary) }
    var tertiary by remember(initial) { mutableStateOf(initial.tertiary) }
    var activeRole by remember { mutableIntStateOf(0) }

    val activeColor = when (activeRole) {
        0 -> primary
        1 -> secondary
        else -> tertiary
    }
    val initialHsv = remember(activeRole) { activeColor.hsvForSettings() }
    var hue by remember(activeRole) { mutableFloatStateOf(initialHsv.hue) }
    var saturation by remember(activeRole) { mutableFloatStateOf(initialHsv.saturation) }
    var value by remember(activeRole) { mutableFloatStateOf(initialHsv.value) }

    fun pushColor(h: Float, s: Float, v: Float) {
        val next = hsvColor(h, s, v)
        when (activeRole) {
            0 -> primary = next
            1 -> secondary = next
            else -> tertiary = next
        }
    }

    val hueGradient = remember {
        Brush.horizontalGradient(
            listOf(
                Color(0xFFFF0000),
                Color(0xFFFFFF00),
                Color(0xFF00FF00),
                Color(0xFF00FFFF),
                Color(0xFF0000FF),
                Color(0xFFFF00FF),
                Color(0xFFFF0000),
            )
        )
    }
    val satGradient = Brush.horizontalGradient(
        listOf(hsvColor(hue, 0f, value), hsvColor(hue, 1f, value))
    )
    val valGradient = Brush.horizontalGradient(
        listOf(Color.Black, hsvColor(hue, saturation, 1f))
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Role switcher pills with REAL color dot previews (never masked by active theme!)
        val cStrings = LocalAppStrings.current
        val roles = listOf(
            Triple(0, cStrings.rolePrimary, primary),
            Triple(1, cStrings.roleSecondary, secondary),
            Triple(2, cStrings.roleTertiary, tertiary),
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
        ) {
            roles.forEachIndexed { index, (roleIndex, roleLabel, roleColor) ->
                val selected = activeRole == roleIndex
                ToggleButton(
                    checked = selected,
                    onCheckedChange = { activeRole = roleIndex },
                    shapes = when (index) {
                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        roles.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    },
                    colors = ToggleButtonDefaults.colors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .semantics { role = Role.RadioButton },
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(roleColor)
                            .border(0.75.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), CircleShape),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = roleLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }

        // Live color preview bar with exact HEX code
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(activeColor)
                        .border(1.dp, Color.Black.copy(alpha = 0.16f), RoundedCornerShape(10.dp)),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = roles[activeRole].second,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = activeColor.hexLabel(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                // Mini 3-tone live preview disc
                Canvas(modifier = Modifier.size(30.dp)) {
                    drawArc(color = primary, startAngle = 180f, sweepAngle = 180f, useCenter = true)
                    drawArc(color = secondary, startAngle = 90f, sweepAngle = 90f, useCenter = true)
                    drawArc(color = tertiary, startAngle = 0f, sweepAngle = 90f, useCenter = true)
                }
            }
        }

        // True visual gradient sliders (easy to read regardless of current Light/Dark/accent theme!)
        ColorGradientSlider(
            label = LocalAppStrings.current.hueLabel,
            valueText = "${hue.toInt()}°",
            fraction = (hue / 360f).coerceIn(0f, 1f),
            brush = hueGradient,
            thumbColor = hsvColor(hue, 1f, 1f),
            onFractionChange = { f ->
                hue = f * 360f
                pushColor(hue, saturation, value)
            },
        )
        ColorGradientSlider(
            label = LocalAppStrings.current.saturationLabel,
            valueText = "${(saturation * 100).toInt()}%",
            fraction = saturation.coerceIn(0f, 1f),
            brush = satGradient,
            thumbColor = activeColor,
            onFractionChange = { f ->
                saturation = f
                pushColor(hue, saturation, value)
            },
        )
        ColorGradientSlider(
            label = LocalAppStrings.current.brightnessLabel,
            valueText = "${(value * 100).toInt()}%",
            fraction = value.coerceIn(0f, 1f),
            brush = valGradient,
            thumbColor = activeColor,
            onFractionChange = { f ->
                value = f
                pushColor(hue, saturation, value)
            },
        )

        val applyHapticCtx = LocalContext.current
        Button(
            onClick = {
                HapticsUtil.click(applyHapticCtx)
                onApply(CustomPalette(primary, secondary, tertiary))
            },
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(min = 120.dp)
                .height(50.dp),
            shapes = ButtonDefaults.shapes(),
        ) {
            Text(LocalAppStrings.current.applyCustomPalette, fontWeight = FontWeight.SemiBold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ColorGradientSlider(
    label: String,
    valueText: String,
    fraction: Float,
    brush: Brush,
    thumbColor: Color,
    onFractionChange: (Float) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = valueText,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        val sliderState = remember { androidx.compose.material3.SliderState(value = fraction.coerceIn(0f, 1f)) }
        LaunchedEffect(fraction) {
            val clamped = fraction.coerceIn(0f, 1f)
            if (kotlin.math.abs(sliderState.value - clamped) > 0.002f) {
                sliderState.value = clamped
            }
        }
        val trackOutline = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
        Slider(
            state = sliderState,
            onValueChange = { onFractionChange(it.coerceIn(0f, 1f)) },
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                activeTrackColor = Color.Transparent,
                inactiveTrackColor = Color.Transparent,
            ),
            track = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(CircleShape)
                        .background(brush)
                        .border(
                            width = 0.75.dp,
                            color = trackOutline,
                            shape = CircleShape,
                        ),
                )
            },
        )
    }
}

@Composable
private fun AddPalettePlusTile(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.72f),
        ),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add custom palette",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(22.dp),
                )
            }
            Text(
                text = LocalAppStrings.current.addLabel,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SavedCustomPaletteTile(
    entry: SavedCustomPalette,
    selected: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val cornerRadius by animateDpAsState(
        targetValue = when {
            isPressed -> 12.dp
            selected -> 22.dp
            else -> 18.dp
        },
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "savedPaletteCorner",
    )
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "savedPaletteScale",
    )
    val bgColor = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
        else MaterialTheme.colorScheme.surfaceContainerHigh
    val borderColor = if (selected) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)

    Box(modifier = modifier) {
        Surface(
            shape = RoundedCornerShape(cornerRadius),
            color = bgColor,
            border = BorderStroke(width = if (selected) 2.dp else 1.dp, color = borderColor),
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    scaleX = pressScale
                    scaleY = pressScale
                }
                .clip(RoundedCornerShape(cornerRadius))
                .combinedClickable(
                    interactionSource = interactionSource,
                    indication = androidx.compose.material3.ripple(),
                    onClick = onClick,
                    onLongClick = { menuExpanded = true },
                ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Canvas(modifier = Modifier.size(44.dp)) {
                        drawArc(
                            color = entry.palette.primary,
                            startAngle = 180f,
                            sweepAngle = 180f,
                            useCenter = true,
                        )
                        drawArc(
                            color = entry.palette.secondary,
                            startAngle = 90f,
                            sweepAngle = 90f,
                            useCenter = true,
                        )
                        drawArc(
                            color = entry.palette.tertiary,
                            startAngle = 0f,
                            sweepAngle = 90f,
                            useCenter = true,
                        )
                    }
                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(12.dp),
                            )
                        }
                    }
                }
                Text(
                    text = entry.name,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        DropdownMenu(
            expanded = menuExpanded,
            onDismissRequest = { menuExpanded = false },
        ) {
            DropdownMenuItem(
                text = { Text(LocalAppStrings.current.deleteLabel) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                    )
                },
                onClick = {
                    menuExpanded = false
                    onDelete()
                },
            )
        }
    }
}
