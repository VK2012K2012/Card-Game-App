package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cardgames.PlayerLevelInfo
import com.example.cardgames.QuestCatalog
import com.example.cardgames.QuestCategory
import com.example.cardgames.QuestIconType
import com.example.cardgames.QuestProgress
import com.example.data.GameStatsEntity
import com.example.data.MatchHistoryEntity
import com.example.ui.components.MotionScale
import com.example.ui.i18n.AppStrings
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.ExpressiveCorners

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalFoundationApi::class)
@Composable
fun StatisticsScreen(
    stats: GameStatsEntity,
    matchHistory: List<MatchHistoryEntity>,
) {
    val strings = LocalAppStrings.current
    val winRate = if (stats.totalGamesPlayed == 0) 0 else stats.totalWins * 100 / stats.totalGamesPlayed
    val recentMatches = remember(matchHistory) { matchHistory.take(25) }
    val perGameCounts = remember(matchHistory) {
        matchHistory.groupingBy { it.gameType }.eachCount().entries.sortedByDescending { it.value }
    }
    val allQuests = remember(stats, matchHistory) { QuestCatalog.buildQuests(stats, matchHistory) }
    val levelInfo = remember(stats, allQuests) { QuestCatalog.calculateLevel(stats, allQuests) }
    var selectedFilter by remember { mutableStateOf<QuestCategory?>(null) }
    val visibleQuests = remember(allQuests, selectedFilter) {
        if (selectedFilter == null) allQuests else allQuests.filter { it.category == selectedFilter }
    }
    val completedCount = remember(allQuests) { allQuests.count { it.isCompleted } }

    val cacheWindow = remember { LazyLayoutCacheWindow(aheadFraction = 0.5f, behindFraction = 0.2f) }
    val listState = rememberLazyListState()

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        cacheWindow = cacheWindow,
    ) {
        item(key = "statsHeader") {
            Column(
                modifier = Modifier.statusBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Text(
                    text = strings.statsKicker,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp,
                )
                Text(
                    text = strings.statsTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = strings.statsSubtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        item(key = "levelCard") {
            PlayerLevelCard(
                levelInfo = levelInfo,
                completedCount = completedCount,
                totalCount = allQuests.size,
            )
        }
        item(key = "recordSummary") {
            RecordSummary(
                winRate = winRate,
                wins = stats.totalWins,
                games = stats.totalGamesPlayed,
                losses = stats.totalLossesDurak,
                winStreak = stats.winStreak,
                bestStreak = stats.bestStreak,
            )
        }
        item(key = "personalBests") {
            PersonalBestsSection(strings = strings)
        }
        item(key = "questsHeader") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = strings.questsTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Badge(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ) {
                        Text(String.format(strings.questsCompletedFmt, completedCount, allQuests.size))
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = selectedFilter == null,
                        onClick = { selectedFilter = null },
                        label = { Text(strings.questsFilterAll) },
                    )
                    FilterChip(
                        selected = selectedFilter == QuestCategory.DAILY,
                        onClick = { selectedFilter = QuestCategory.DAILY },
                        label = { Text(strings.questsFilterDaily) },
                    )
                    FilterChip(
                        selected = selectedFilter == QuestCategory.WEEKLY,
                        onClick = { selectedFilter = QuestCategory.WEEKLY },
                        label = { Text(strings.questsFilterWeekly) },
                    )
                    FilterChip(
                        selected = selectedFilter == QuestCategory.CAREER,
                        onClick = { selectedFilter = QuestCategory.CAREER },
                        label = { Text(strings.questsFilterCareer) },
                    )
                }
            }
        }
        itemsIndexed(
            items = visibleQuests,
            key = { _, quest -> "quest_${quest.id}" },
            contentType = { _, _ -> "questRow" },
        ) { _, quest ->
            QuestCard(quest = quest, strings = strings)
        }
        if (perGameCounts.isNotEmpty()) {
            item(key = "gameBreakdownHeader") {
                Text(
                    text = strings.statsByGame,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
            itemsIndexed(
                items = perGameCounts,
                key = { _, entry -> "breakdown_${entry.key}" },
                contentType = { _, _ -> "breakdownRow" },
            ) { index, entry ->
                SegmentedListItem(
                    onClick = {},
                    shapes = ListItemDefaults.segmentedShapes(index = index, count = perGameCounts.size),
                    colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    trailingContent = {
                        Badge(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        ) { Text("${entry.value}") }
                    },
                    content = { Text(entry.key, fontWeight = FontWeight.Medium) },
                )
            }
        }
        item(key = "recentHeader") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(strings.statsRecentMatches, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                Text("${recentMatches.size}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (recentMatches.isEmpty()) {
            item(key = "emptyHistory") { EmptyHistory() }
        } else {
            itemsIndexed(
                items = recentMatches,
                key = { _, match -> match.matchId },
                contentType = { _, _ -> "matchHistoryRow" },
            ) { index, match ->
                MatchHistoryRow(match = match, index = index, count = recentMatches.size)
            }
        }
    }
}

@Composable
private fun PersonalBestsSection(strings: AppStrings) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val isUk = strings.navPlay == "Грати"
    val records = remember(context) {
        listOf(
            com.example.cardgames.CardGameId.SOLITAIRE,
            com.example.cardgames.CardGameId.FREECELL,
            com.example.cardgames.CardGameId.SPIDER,
        ).map { com.example.data.PersonalBestsManager.getBest(context, it) }
    }
    if (records.all { it.winsCount == 0 && it.bestMoves == 0 && !it.dailyCompletedToday }) return

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.Large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = if (isUk) "Особисті рекорди (пасьянси)" else "Personal bests (solitaires)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            records.forEach { rec ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = rec.gameId.title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (rec.dailyCompletedToday) {
                            Badge(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                            ) {
                                Text(if (isUk) "День ✓" else "Daily ✓")
                            }
                        }
                        val meta = buildList {
                            if (rec.bestMoves > 0) add(if (isUk) "мін. ${rec.bestMoves} х." else "best ${rec.bestMoves}")
                            if (rec.winsCount > 0) add(if (isUk) "${rec.winsCount} пер." else "${rec.winsCount}W")
                        }.joinToString(" · ")
                        if (meta.isNotEmpty()) {
                            Text(
                                text = meta,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PlayerLevelCard(
    levelInfo: PlayerLevelInfo,
    completedCount: Int,
    totalCount: Int,
) {
    val strings = LocalAppStrings.current
    val animatedXp by animateFloatAsState(
        targetValue = levelInfo.progress,
        animationSpec = tween(durationMillis = MotionScale.durationMs(480)),
        label = "playerXpProgress",
    )
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.ExtraLarge,
        color = MaterialTheme.colorScheme.primaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    Column {
                        Text(
                            text = String.format(strings.levelFmt, levelInfo.level),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        Text(
                            text = String.format(strings.xpProgressFmt, levelInfo.currentLevelXp, levelInfo.nextLevelXp),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                        )
                    }
                }
                Badge(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ) {
                    Text(String.format(strings.questsCompletedFmt, completedCount, totalCount))
                }
            }
            LinearProgressIndicator(
                progress = { animatedXp },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f),
            )
        }
    }
}

@Composable
private fun QuestCard(
    quest: QuestProgress,
    strings: AppStrings,
) {
    val icon: ImageVector = when (quest.iconType) {
        QuestIconType.FLAME -> Icons.Default.LocalFireDepartment
        QuestIconType.CALENDAR -> Icons.Default.CalendarToday
        QuestIconType.TROPHY -> Icons.Default.EmojiEvents
        QuestIconType.STAR -> Icons.Default.Star
        QuestIconType.BOLT -> Icons.Default.Bolt
        QuestIconType.EXPLORE -> Icons.Default.Explore
    }
    val categoryLabel = when (quest.category) {
        QuestCategory.DAILY -> strings.questsFilterDaily
        QuestCategory.WEEKLY -> strings.questsFilterWeekly
        QuestCategory.CAREER -> strings.questsFilterCareer
    }
    val (title, desc) = resolveQuestText(quest.titleKey, quest.descKey, strings)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.Large,
        color = if (quest.isCompleted) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLow
        },
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = if (quest.isCompleted) Icons.Default.CheckCircle else icon,
                    contentDescription = null,
                    tint = if (quest.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(22.dp),
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "$categoryLabel · $desc",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Badge(
                    containerColor = if (quest.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = if (quest.isCompleted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onTertiaryContainer,
                ) {
                    Text(if (quest.isCompleted) strings.dailyDone else "+${quest.xpReward} XP")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                LinearProgressIndicator(
                    progress = { quest.progress },
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                )
                Text(
                    text = "${quest.current}/${quest.target}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

private fun resolveQuestText(titleKey: String, descKey: String, s: AppStrings): Pair<String, String> = when (titleKey) {
    "q_daily_play2" -> s.qDailyPlay2 to s.qDailyPlay2Desc
    "q_daily_win1" -> s.qDailyWin1 to s.qDailyWin1Desc
    "q_daily_durak" -> s.qDailyDurak to s.qDailyDurakDesc
    "q_daily_other" -> s.qDailyOther to s.qDailyOtherDesc
    "q_daily_tough" -> s.qDailyTough to s.qDailyToughDesc
    "q_week_play5" -> s.qWeekPlay5 to s.qWeekPlay5Desc
    "q_week_win3" -> s.qWeekWin3 to s.qWeekWin3Desc
    "q_week_variety2" -> s.qWeekVariety2 to s.qWeekVariety2Desc
    "q_week_durak2" -> s.qWeekDurak2 to s.qWeekDurak2Desc
    "q_week_rounds10" -> s.qWeekRounds10 to s.qWeekRounds10Desc
    "q_week_multi2" -> s.qWeekMulti2 to s.qWeekMulti2Desc
    "ach_first_win" -> s.achFirstWin to s.achFirstWinDesc
    "q_career_games5" -> s.qCareerGames5 to s.qCareerGames5Desc
    "ach_games10" -> s.achGames10 to s.achGames10Desc
    "q_career_games25" -> s.qCareerGames25 to s.qCareerGames25Desc
    "q_career_wins10" -> s.qCareerWins10 to s.qCareerWins10Desc
    "ach_wins25" -> s.achWins25 to s.achWins25Desc
    "ach_streak3" -> s.achStreak3 to s.achStreak3Desc
    "ach_streak5" -> s.achStreak5 to s.achStreak5Desc
    "ach_all_rounder" -> s.achAllRounder to s.achAllRounderDesc
    "q_career_explorer5" -> s.qCareerExplorer5 to s.qCareerExplorer5Desc
    "q_career_hard1" -> s.qCareerHard1 to s.qCareerHard1Desc
    "q_career_rounds30" -> s.qCareerRounds30 to s.qCareerRounds30Desc
    else -> titleKey to descKey
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun RecordSummary(
    winRate: Int,
    wins: Int,
    games: Int,
    losses: Int,
    winStreak: Int,
    bestStreak: Int,
) {
    val strings = LocalAppStrings.current
    val animatedProgress by animateFloatAsState(
        targetValue = (winRate / 100f).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = MotionScale.durationMs(520)),
        label = "statsWinRateProgress",
    )
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.ExtraExtraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(
                    modifier = Modifier.size(46.dp),
                    shape = ExpressiveCorners.Full,
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(strings.statsAllGames, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                    Text(
                        if (games == 0) strings.statsFirstMatchHint else strings.statsAllInOneHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Badge(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                ) { Text("$winRate%") }
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(strings.statsWinRate, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(String.format(strings.statsOfFmt, wins, games), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurface)
                }
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                SummaryNumber(strings.statsGames, games.toString())
                SummaryNumber(strings.statsWins, wins.toString())
                SummaryNumber(strings.statsDurakLosses, losses.toString())
                SummaryNumber(strings.statsStreak, "$winStreak/$bestStreak")
            }
        }
    }
}

@Composable
private fun SummaryNumber(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(value, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun EmptyHistory() {
    val strings = LocalAppStrings.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Surface(
                modifier = Modifier.size(52.dp),
                shape = ExpressiveCorners.Full,
                color = MaterialTheme.colorScheme.tertiaryContainer,
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Style,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                    )
                }
            }
            Text(strings.statsNoMatchesTitle, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(
                strings.statsNoMatchesSubtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MatchHistoryRow(match: MatchHistoryEntity, index: Int, count: Int) {
    val strings = LocalAppStrings.current
    val isDraw = match.playerPosition == "Draw"
    val resultText = when {
        match.isWin -> strings.statsResultWin
        isDraw -> strings.statsResultDraw
        else -> strings.statsResultLoss
    }
    val resultContainer = when {
        match.isWin -> MaterialTheme.colorScheme.primaryContainer
        isDraw -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val resultContent = when {
        match.isWin -> MaterialTheme.colorScheme.onPrimaryContainer
        isDraw -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val botWord = if (match.opponentCount == 1) strings.statsBotSingular else strings.statsBotPlural

    SegmentedListItem(
        onClick = {},
        shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        leadingContent = {
            Badge(containerColor = resultContainer, contentColor = resultContent) { Text(resultText) }
        },
        supportingContent = {
            Text(
                "${match.opponentCount} $botWord · ${match.botDifficulty} · ${match.roundsPlayed} ${strings.statsRoundsLabel}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        },
        content = {
            Text("${match.gameType} · ${match.playerPosition}", color = MaterialTheme.colorScheme.onSurface)
        },
    )
}
