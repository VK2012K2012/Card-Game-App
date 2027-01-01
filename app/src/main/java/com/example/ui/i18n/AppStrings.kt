package com.example.ui.i18n

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import java.util.Locale

@Immutable
class AppStrings private constructor() {
    var navPlay: String = ""
        private set
    var navStats: String = ""
        private set
    var navSettings: String = ""
        private set
    var settingsTitle: String = ""
        private set
    var settingsSubtitle: String = ""
        private set
    var sectionCustomization: String = ""
        private set
    var designTitle: String = ""
        private set
    var vibrationTitle: String = ""
        private set
    var vibrationOff: String = ""
        private set
    var vibrationLight: String = ""
        private set
    var vibrationMed: String = ""
        private set
    var vibrationStrong: String = ""
        private set
    var animationsTitle: String = ""
        private set
    var animFast: String = ""
        private set
    var animNormal: String = ""
        private set
    var animSlow: String = ""
        private set
    var sectionGeneral: String = ""
        private set
    var soundEffectsTitle: String = ""
        private set
    var soundEffectsSubtitle: String = ""
        private set
    var languageTitle: String = ""
        private set
    var languageSubtitle: String = ""
        private set
    var languageSystem: String = ""
        private set
    var sectionDataBackup: String = ""
        private set
    var exportBackupTitle: String = ""
        private set
    var exportBackupSubtitle: String = ""
        private set
    var restoreBackupTitle: String = ""
        private set
    var restoreBackupSubtitle: String = ""
        private set
    var clearHistoryTitle: String = ""
        private set
    var clearHistorySubtitle: String = ""
        private set
    var clearHistoryDialogTitle: String = ""
        private set
    var clearHistoryDialogBody: String = ""
        private set
    var clearAction: String = ""
        private set
    var cancelAction: String = ""
        private set
    var backupSaved: String = ""
        private set
    var backupRestoredFmt: String = ""
        private set
    var historyCleared: String = ""
        private set
    var exportFailed: String = ""
        private set
    var restoreFailed: String = ""
        private set
    var sectionApp: String = ""
        private set
    var aboutTitle: String = ""
        private set
    var aboutSubtitleFmt: String = ""
        private set
    var themeModeLabel: String = ""
        private set
    var themeSystem: String = ""
        private set
    var themeLight: String = ""
        private set
    var themeDark: String = ""
        private set
    var amoledTitle: String = ""
        private set
    var amoledSubtitle: String = ""
        private set
    var colorsLabel: String = ""
        private set
    var defaultColorsChip: String = ""
        private set
    var customColorsTitle: String = ""
        private set
    var customColorsActive: String = ""
        private set
    var customColorsHint: String = ""
        private set
    var backToPresets: String = ""
        private set
    var applyCustomPalette: String = ""
        private set
    var rolePrimary: String = ""
        private set
    var roleSecondary: String = ""
        private set
    var roleTertiary: String = ""
        private set
    var hueLabel: String = ""
        private set
    var saturationLabel: String = ""
        private set
    var brightnessLabel: String = ""
        private set
    var addLabel: String = ""
        private set
    var deleteLabel: String = ""
        private set
    var typographyNavLabel: String = ""
        private set
    var defaultFontTitle: String = ""
        private set
    var defaultFontSubtitle: String = ""
        private set
    var compactBarTitle: String = ""
        private set
    var compactBarSubtitle: String = ""
        private set
    var updatesSourceLabel: String = ""
        private set
    var checkUpdatesTitle: String = ""
        private set
    var checkUpdatesIdle: String = ""
        private set
    var checkUpdatesChecking: String = ""
        private set
    var checkUpdatesUpToDateFmt: String = ""
        private set
    var checkUpdatesAvailableFmt: String = ""
        private set
    var checkUpdatesReadyFmt: String = ""
        private set
    var downloadingFmt: String = ""
        private set
    var updateAction: String = ""
        private set
    var installAction: String = ""
        private set
    var githubRepoTitle: String = ""
        private set
    var githubRepoSubtitle: String = ""
        private set
    var versionBuildFmt: String = ""
        private set
    var onboardingContinue: String = ""
        private set
    var onboardingStart: String = ""
        private set
    var statsTitle: String = ""
        private set
    var statsSubtitle: String = ""
        private set
    var homeReadySubtitle: String = ""
        private set
    var homeFirstGame: String = ""
        private set
    var homeGamesPlayedFmt: String = ""
        private set
    var homeReadyBadge: String = ""
        private set
    var homeNextTable: String = ""
        private set
    var homeTableDesc: String = ""
        private set
    var playersFmt: String = ""
        private set
    var cardsFmt: String = ""
        private set
    var standardDeck: String = ""
        private set
    var modeClassic: String = ""
        private set
    var modeTransfer: String = ""
        private set
    var modeStandard: String = ""
        private set
    var modeNoTrump: String = ""
        private set
    var dealingCards: String = ""
        private set
    var leaveMatchTitle: String = ""
        private set
    var leaveMatchBody: String = ""
        private set
    var leaveMatchConfirm: String = ""
        private set
    var leaveMatchDismiss: String = ""
        private set
    var roundFmt: String = ""
        private set
    var noTrump: String = ""
        private set
    var tableReady: String = ""
        private set
    var tableReadyHint: String = ""
        private set
    var defendTable: String = ""
        private set
    var throwInWindow: String = ""
        private set
    var yourAttack: String = ""
        private set
    var chooseDefend: String = ""
        private set
    var defendSelected: String = ""
        private set
    var transferNext: String = ""
        private set
    var takeTable: String = ""
        private set
    var chooseAttack: String = ""
        private set
    var playAttack: String = ""
        private set
    var chooseMatching: String = ""
        private set
    var throwInSelected: String = ""
        private set
    var passThrowIn: String = ""
        private set
    var clearTable: String = ""
        private set
    var yourHand: String = ""
        private set
    var yourHandWaiting: String = ""
        private set
    var tapCardHint: String = ""
        private set
    var selectedSuffix: String = ""
        private set
    var sortSuit: String = ""
        private set
    var sortRank: String = ""
        private set
    var matchComplete: String = ""
        private set
    var backToPlay: String = ""
        private set
    var useDefaultColors: String = "Default colors"
        private set
    var useDefaultColorsSubtitle: String = "Dynamic wallpaper colors (Android 12+)"
        private set
    var navLeaderboard: String = "Ranks"
        private set
    var leaderboardTitle: String = "Leaderboard"
        private set
    var leaderboardSubtitle: String = "Your rankings, win rate & streaks"
        private set
    var leaderboardNoData: String = "Play a match to see your rankings here."
        private set
    var leaderboardBestStreak: String = "Best streak"
        private set
    var leaderboardWins: String = "Wins"
        private set
    var leaderboardWinRate: String = "Win rate"
        private set
    var leaderboardByGame: String = "BY GAME"
        private set
    var submitScoreTitle: String = "Submit score"
        private set
    var submitScoreDesc: String = "Share your stats to the global GitHub leaderboard. Opens a pre-filled GitHub issue."
        private set
    var submitScoreAction: String = "Submit to leaderboard"
        private set
    var nicknameLabel: String = "Nickname"
        private set
    var globalPlayersLabel: String = "GLOBAL PLAYERS"
        private set
    var leaderboardOffline: String = "Couldn't load global rankings. Tap refresh to try again."
        private set
    // Onboarding
    var onboardingWelcomeTitle: String = "Your table\nis ready."
        private set
    var onboardingWelcomeSubtitle: String = "Durak, Hearts, Spades, Blackjack and more — offline, crisp, and built for Material 3 Expressive."
        private set
    var onboardingPillGames: String = "9 games"
        private set
    var onboardingPillBots: String = "Smart bots"
        private set
    var onboardingPillColors: String = "Your colors"
        private set
    var onboardingLanguageTitle: String = "Choose language"
        private set
    var onboardingLanguageSubtitle: String = "You can change this anytime in Settings."
        private set
    var onboardingCustomizeTitle: String = "Make it yours"
        private set
    var onboardingCustomizeSubtitle: String = "Theme mode and colors stay separate — change anytime in Settings."
        private set
    var onboardingStartPlaying: String = "Start playing"
        private set
    var onboardingBack: String = "Back"
        private set
    // Statistics
    var statsKicker: String = "YOUR ACTIVITY"
        private set
    var statsAllGames: String = "All games"
        private set
    var statsFirstMatchHint: String = "Your first match starts the record."
        private set
    var statsAllInOneHint: String = "Your matches, together in one place."
        private set
    var statsWinRate: String = "Win rate"
        private set
    var statsOfFmt: String = "%1\$d of %2\$d"
        private set
    var statsGames: String = "Games"
        private set
    var statsWins: String = "Wins"
        private set
    var statsDurakLosses: String = "Durak losses"
        private set
    var statsStreak: String = "Streak"
        private set
    var statsBestStreak: String = "Best"
        private set
    var statsByGame: String = "By game"
        private set
    var statsRecentMatches: String = "Recent matches"
        private set
    var statsNoMatchesTitle: String = "No matches yet"
        private set
    var statsNoMatchesSubtitle: String = "Play a card game and your results will appear here."
        private set
    var statsResultWin: String = "WIN"
        private set
    var statsResultDraw: String = "DRAW"
        private set
    var statsResultLoss: String = "LOSS"
        private set
    var statsBotSingular: String = "bot"
        private set
    var statsBotPlural: String = "bots"
        private set
    var statsRoundsLabel: String = "rounds"
        private set
    // Game Sessions
    var sessionYou: String = "You"
        private set
    var sessionBotPrefix: String = "Bot"
        private set
    var sessionCardsFmt: String = "%d cards"
        private set
    var sessionMatchComplete: String = "Match complete"
        private set
    var sessionPlayAgain: String = "Play again"
        private set
    var sessionLibrary: String = "Library"
        private set
    var sessionBackToLibrary: String = "Back to library"
        private set
    var sessionChooseSuit: String = "Choose a suit"
        private set
    var sessionLeaveMatch: String = "Leave match"
        private set
    // Multiplayer
    var mpTitle: String = "Local multiplayer"
        private set
    var mpSubtitle: String = "Wi-Fi Direct, Bluetooth, or Nearby"
        private set
    var mpWifiDirect: String = "Wi-Fi Direct"
        private set
    var mpBluetooth: String = "Bluetooth"
        private set
    var mpNearby: String = "Nearby"
        private set
    var mpHostRoom: String = "Host room"
        private set
    var mpJoinRoom: String = "Join room"
        private set
    var mpRoomCode: String = "Room code"
        private set
    var mpDisconnect: String = "Disconnect"
        private set
    var mpPairedDevices: String = "Paired devices"
        private set
    var mpNoDevices: String = "No paired devices found yet."
        private set
    // v1.7.0 Durak UI, Match Review & AI Coach
    var trumpLabel: String = "Trump"
        private set
    var deckLabel: String = "Deck"
        private set
    var deckFmt: String = "Deck (%d)"
        private set
    var swipeToBrowseFmt: String = "%d cards · swipe to browse"
        private set
    var roleAttack: String = "Attack"
        private set
    var roleDefend: String = "Defend"
        private set
    var durakDrawResult: String = "Everyone finished their cards."
        private set
    var durakYouLost: String = "You are the Durak this round."
        private set
    var durakOtherLostFmt: String = "%s is the Durak."
        private set
    var durakVictory: String = "Victory!"
        private set
    var durakDefeat: String = "Defeat"
        private set
    var durakDrawTitle: String = "Draw"
        private set
    var reviewStepSummary: String = "Summary"
        private set
    var reviewStepMoves: String = "Move review"
        private set
    var reviewAccuracyLabel: String = "Move accuracy"
        private set
    var reviewGoodMoves: String = "Smart"
        private set
    var reviewRiskyMoves: String = "Risky"
        private set
    var reviewTotalMoves: String = "Moves"
        private set
    var reviewNextAction: String = "Next"
        private set
    var reviewCoachTitle: String = "AI Move Coach"
        private set
    var reviewCoachSubtitle: String = "Rate smart and risky Durak moves on the end screen"
        private set
    var reviewCoachDisabled: String = "AI Move Coach is turned off in Settings."
        private set
    var reviewNoMoves: String = "No moves recorded for this match."
        private set
    var coachTransfer: String = "Strong transfer to shift pressure"
        private set
    var coachTrumpEarly: String = "Trump used early — save high trumps for endgame"
        private set
    var coachSolidAttack: String = "Solid attack keeping pressure on"
        private set
    var coachCleanDefense: String = "Clean defense without spending a trump"
        private set
    var coachTrumpSave: String = "Defensive trump spent to hold the table"
        private set
    var coachTakeTable: String = "Picked up cards to preserve tempo"
        private set
    var coachTagGood: String = "Smart"
        private set
    var coachTagOkay: String = "Okay"
        private set
    var coachTagRisky: String = "Risky"
        private set
    // v1.7.0 Other 8 games localization
    var turnFmt: String = "%s's turn"
        private set
    var yourTurnLabel: String = "Your turn"
        private set
    var thinkingFmt: String = "%s thinking…"
        private set
    var handOfFmt: String = "%s'S HAND"
        private set
    var yourHandUpper: String = "YOUR HAND"
        private set
    var discardLabel: String = "Discard"
        private set
    var activeSuitLabel: String = "Active suit"
        private set
    var tapDeckToDraw: String = "Tap deck to draw"
        private set
    var drawAction: String = "Draw"
        private set
    var drawPenaltyFmt: String = "Draw %d"
        private set
    var drawPenaltySubFmt: String = "Draw +%d penalty"
        private set
    var passAction: String = "Pass"
        private set
    var dealerTurn: String = "Dealer's turn"
        private set
    var dealerLabel: String = "DEALER"
        private set
    var dealerPlays: String = "Dealer plays"
        private set
    var hitAction: String = "Hit"
        private set
    var standAction: String = "Stand"
        private set
    var pondFmt: String = "Pond %d"
        private set
    var askFmt: String = "Ask %1\$s for %2\$ss"
        private set
    var solitaireWonFmt: String = "You cleared all 4 foundations in %d moves!"
        private set
    var suitSpades: String = "Spades"
        private set
    var suitHearts: String = "Hearts"
        private set
    var suitDiamonds: String = "Diamonds"
        private set
    var suitClubs: String = "Clubs"
        private set
    var drewCardFmt: String = "%s drew a card"
        private set
    var passedFmt: String = "%s passed"
        private set
    var playedFmt: String = "%1\$s played %2\$s"
        private set
    var choseSuitFmt: String = "%1\$s chose %2\$s"
        private set
    // v1.7.0 Leaderboard Profile & GitHub explainer
    var lbProfileTitle: String = "Player profile"
        private set
    var lbProfileSubtitle: String = "Save nickname & PIN for future sync (Google Sign-In coming soon)"
        private set
    var lbProfileSavedFmt: String = "Profile: %s · Ready to sync"
        private set
    var lbPasswordLabel: String = "Password / PIN"
        private set
    var lbSaveProfile: String = "Save profile"
        private set
    var lbChangeProfile: String = "Edit profile"
        private set
    var lbGoogleComingSoon: String = "Google Sign-In sync is coming in a future update."
        private set
    var lbGithubSubmitTitle: String = "Publish to global GitHub ranking?"
        private set
    var lbGithubSubmitExplainer: String = "Global rankings run on GitHub. Tapping Continue opens a pre-filled issue — just tap Submit there and the bot adds your stats automatically."
        private set
    var lbContinueToGithub: String = "Continue to GitHub"
        private set
    var lbSyncQueued: String = "Stats updated locally. Ready to publish."
        private set
    // v1.7.0 Downloadable AI Coach Pack + Skill Rating + Leaderboard Auth Gate
    var coachRatingLabel: String = "Play rating"
        private set
    var coachRankGrandmaster: String = "Grandmaster"
        private set
    var coachRankMaster: String = "Master"
        private set
    var coachRankStrategist: String = "Strategist"
        private set
    var coachRankTactician: String = "Tactician"
        private set
    var coachRankNovice: String = "Novice"
        private set
    var aiPackTitle: String = "AI Coach pack (GitHub)"
        private set
    var aiPackNotInstalled: String = "Not downloaded · keeps app small"
        private set
    var aiPackInstalledFmt: String = "Installed v%1\$s (%2\$d KB) · On-device"
        private set
    var aiPackDownload: String = "Download"
        private set
    var aiPackDownloading: String = "Downloading…"
        private set
    var aiPackDelete: String = "Delete"
        private set
    var aiPackLowStorage: String = "Low free storage — AI pack download disabled."
        private set
    var aiPackLowRam: String = "Low memory device — optional download skipped."
        private set
    var aiPackError: String = "Couldn't download AI pack. Check connection."
        private set
    var aiPackDownloadHint: String = "Download the optional AI Coach pack from GitHub in Settings to unlock full tactical ratings and explanations on your phone."
        private set
    var lbGateTitle: String = "Sign in to Leaderboard"
        private set
    var lbGateSubtitle: String = "Create a local account or sign in to view the global ranking and sync your match results."
        private set
    var lbSignIn: String = "Sign in"
        private set
    var lbRegister: String = "Register"
        private set
    var lbSignOut: String = "Sign out"
        private set
    var lbAuthWrongCreds: String = "Incorrect nickname or PIN."
        private set
    var lbAuthNickEmpty: String = "Enter a nickname (at least 2 chars)."
        private set
    var lbAuthPinShort: String = "PIN / password must be at least 4 characters."
        private set
    var lbSyncNow: String = "Sync stats"
        private set
    var lbSyncSentNote: String = "Your stats are ready in the app. Opening submission…"
        private set
    var lbAboutGithubNote: String = "Global rankings and AI Coach packs are hosted on GitHub (see About app)."
        private set
    // v1.8.0 Learn with AI (MediaPipe Gemma 3 1B .task)
    var navLearnAi: String = "AI"
        private set
    var learnAiTitle: String = "Learn with AI"
        private set
    var learnAiNoModel: String = "Fast protocol mode · import Gemma 3 1B (.task) for chat"
        private set
    var learnAiModelReadyFmt: String = "Gemma 3 1B ready (%d MB) · 100%% on-device"
        private set
    var learnAiWelcome: String = "Finish a Durak match or ask a strategy question below."
        private set
    var learnAiSetupTitle: String = "Connect local Gemma 3 1B (~554 MB)"
        private set
    var learnAiSetupDesc: String = "Download gemma3-1b-it-int4.task from Hugging Face (accept license once), then import the file here. Runs 100% offline with a card-game-only prompt."
        private set
    var learnAiImportBtn: String = "Import .task"
        private set
    var learnAiGetModelBtn: String = "Hugging Face"
        private set
    var learnAiImportedFmt: String = "Model imported (%d MB). Ready for on-device coaching!"
        private set
    var learnAiImportFailed: String = "Could not import the model file."
        private set
    var learnAiInputHint: String = "Ask about your match or strategy…"
        private set
    var learnAiNoMatchYet: String = "Play a Durak match first so the protocol file is created."
        private set
    var learnAiQuickLast: String = "Review last match"
        private set
    var learnAiQuickMistake: String = "Main mistake"
        private set
    var learnAiQuickTrump: String = "When to use trumps"
        private set
    var learnAiQuickOpening: String = "Best opening move"
        private set
    // v1.8.0 Training Mode & Ask AI button
    var askAiAction: String = "Ask AI"
        private set
    var trainingModeLabel: String = "Training"
        private set
    var trainingAttackLowFmt: String = "Best move: open with %s (keeps trumps & high cards safe)."
        private set
    var trainingAttackWarnTrump: String = "Caution: you selected a trump early — try a non-trump first."
        private set
    var trainingDefendCleanFmt: String = "Smart defense: beat with %s (no trump needed)."
        private set
    var trainingDefendTrumpFmt: String = "Only trump works: %s defends, or take if table is small."
        private set
    var trainingDefendTake: String = "No card beats this attack — take the table."
        private set
    var trainingTransferTipFmt: String = "Strong transfer! %s shifts the pressure to the next player."
        private set
    var trainingSelectedSmart: String = "Good choice — efficient move that saves trumps."
        private set
    var trainingSelectedRisky: String = "Risky choice — spending a trump or high card early."
        private set
    // v1.7.0 Final audit fixes & Top Tip card
    var coachTopTipTitle: String = "Tip to improve"
        private set
    var warBattlefield: String = "Battlefield"
        private set
    var warRevealBattle: String = "Reveal battle"
        private set
    var solitaireMovesFmt: String = "Moves %1\$d · %2\$d/52"
        private set
    var solitaireWaste: String = "Waste"
        private set
    var solitaireUndo: String = "Undo"
        private set
    var solitaireNewDeal: String = "New deal"
        private set
    var lastCardChooseSuit8: String = "Choose suit for 8"
        private set
    var lastCardNew: String = "New"
        private set
    var hubBuildTable: String = "Build your table"
        private set
    var hubOnDeviceHint: String = "Everything stays on this device."
        private set
    var hubStartMatch: String = "Start match"
        private set
    // v1.7.0 Daily Challenges & Achievements
    var dailyTitle: String = "Daily challenge"
        private set
    var dailyDone: String = "Done"
        private set
    var dailyPlay2: String = "Play 2 matches today"
        private set
    var dailyWinDurak: String = "Win 1 Durak match today"
        private set
    var dailyTryNew: String = "Win 1 match of any card game today"
        private set
    var achievementsTitle: String = "Achievements"
        private set
    var achFirstWin: String = "First Victory"
        private set
    var achFirstWinDesc: String = "Win your first match"
        private set
    var achStreak3: String = "Hot Hand"
        private set
    var achStreak3Desc: String = "Reach a 3-win streak"
        private set
    var achStreak5: String = "Unstoppable"
        private set
    var achStreak5Desc: String = "Reach a 5-win streak"
        private set
    var achGames10: String = "Regular Player"
        private set
    var achGames10Desc: String = "Finish 10 matches"
        private set
    var achWins25: String = "Card Master"
        private set
    var achWins25Desc: String = "Win 25 matches"
        private set
    var achAllRounder: String = "All-Rounder"
        private set
    var achAllRounderDesc: String = "Play 3 different games"
        private set
    var questsTitle: String = "Quests & XP"
        private set
    var questsFilterAll: String = "All"
        private set
    var questsFilterDaily: String = "Daily"
        private set
    var questsFilterWeekly: String = "Weekly"
        private set
    var questsFilterCareer: String = "Career"
        private set
    var levelFmt: String = "Level %d"
        private set
    var xpProgressFmt: String = "%d / %d XP"
        private set
    var questsCompletedFmt: String = "%d/%d done"
        private set
    var qDailyPlay2: String = "Double Table"
        private set
    var qDailyPlay2Desc: String = "Play 2 matches today"
        private set
    var qDailyWin1: String = "Daily Victor"
        private set
    var qDailyWin1Desc: String = "Win 1 match today"
        private set
    var qDailyDurak: String = "Durak Drill"
        private set
    var qDailyDurakDesc: String = "Play 1 Durak match today"
        private set
    var qDailyOther: String = "Mix It Up"
        private set
    var qDailyOtherDesc: String = "Play any game besides Durak today"
        private set
    var qDailyTough: String = "Rising Challenge"
        private set
    var qDailyToughDesc: String = "Win vs Medium or Hard bots today"
        private set
    var qWeekPlay5: String = "Weekly Regular"
        private set
    var qWeekPlay5Desc: String = "Play 5 matches this week"
        private set
    var qWeekWin3: String = "Hot Week"
        private set
    var qWeekWin3Desc: String = "Win 3 matches this week"
        private set
    var qWeekVariety2: String = "Table Hopper"
        private set
    var qWeekVariety2Desc: String = "Play 2 different games this week"
        private set
    var qWeekDurak2: String = "Durak Champion"
        private set
    var qWeekDurak2Desc: String = "Win 2 Durak matches this week"
        private set
    var qWeekRounds10: String = "Marathon"
        private set
    var qWeekRounds10Desc: String = "Finish 10 rounds this week"
        private set
    var qWeekMulti2: String = "Crowded Table"
        private set
    var qWeekMulti2Desc: String = "Play 2 matches vs 2+ bots this week"
        private set
    var qCareerGames5: String = "Warm-Up"
        private set
    var qCareerGames5Desc: String = "Play 5 total matches"
        private set
    var qCareerGames25: String = "Table Veteran"
        private set
    var qCareerGames25Desc: String = "Play 25 total matches"
        private set
    var qCareerWins10: String = "Card Shark"
        private set
    var qCareerWins10Desc: String = "Win 10 total matches"
        private set
    var qCareerExplorer5: String = "Grand Explorer"
        private set
    var qCareerExplorer5Desc: String = "Play 5 different games"
        private set
    var qCareerHard1: String = "Hard-Mode Slayer"
        private set
    var qCareerHard1Desc: String = "Defeat Hard bots at least once"
        private set
    var qCareerRounds30: String = "Round Grinder"
        private set
    var qCareerRounds30Desc: String = "Complete 30 total rounds"
        private set
    var autoFoundationAction: String = "Auto"
        private set
    var freeCellWinMsg: String = "Victory! All 52 cards moved to foundations."
        private set
    var spiderRunsLabel: String = "Runs"
        private set
    var spiderDealRow: String = "Deal 10"
        private set
    var spiderWinMsg: String = "Victory! All 8 Spider runs completed."
        private set
    var onlineRoomBtn: String = "Online"
        private set
    var onlineRoomTitle: String = "Online Room"
        private set
    var onlineRoomDesc: String = "Host a room or join by Room Code & IP:Port (Wi-Fi / hotspot / Internet)."
        private set
    var onlineHostBtn: String = "Host room"
        private set
    var onlineJoinBtn: String = "Join room"
        private set
    var onlineLeaveBtn: String = "Leave room"
        private set
    var onlineCodeLabel: String = "Room code"
        private set
    var onlineEndpointLabel: String = "Host IP:Port"
        private set
    var onlineSyncedFmt: String = "Synced moves: %d"
        private set
    var debertzTakeTrump: String = "Take trump"
        private set
    var debertzPassTrump: String = "Pass"
        private set
    var debertzNextRound: String = "Next round"
        private set
    var thousandBid100: String = "Bid 100"
        private set
    var thousandBid110: String = "Bid 110"
        private set
    var thousandBid120: String = "Bid 120"
        private set
    var gameLabel: String = "Game"
        private set
    var typeLabel: String = "Type"
        private set
    var playersLabel: String = "Players"
        private set
    var playersCountFmt: String = "%d players"
        private set
    var botDifficultyLabel: String = "Bot difficulty"
        private set
    var winnerGameFmt: String = "%1\$s wins %2\$s!"
        private set
    var winnerBooksFmt: String = "%1\$s wins with %2\$d books!"
        private set
    var winnerLowestFmt: String = "%1\$s wins with the fewest points!"
        private set
    var tieBetweenFmt: String = "Tie between %s."
        private set
    var selectRankAndPlayer: String = "Select rank and player"
        private set
    var blackjackPush: String = "Push"
        private set
    var selectedLabel: String = "Selected"
        private set

    companion object {
        private fun build(base: AppStrings? = null, block: AppStrings.() -> Unit): AppStrings {
            val s = AppStrings()
            if (base != null) {
            s.navPlay = base.navPlay
            s.navStats = base.navStats
            s.navSettings = base.navSettings
            s.settingsTitle = base.settingsTitle
            s.settingsSubtitle = base.settingsSubtitle
            s.sectionCustomization = base.sectionCustomization
            s.designTitle = base.designTitle
            s.vibrationTitle = base.vibrationTitle
            s.vibrationOff = base.vibrationOff
            s.vibrationLight = base.vibrationLight
            s.vibrationMed = base.vibrationMed
            s.vibrationStrong = base.vibrationStrong
            s.animationsTitle = base.animationsTitle
            s.animFast = base.animFast
            s.animNormal = base.animNormal
            s.animSlow = base.animSlow
            s.sectionGeneral = base.sectionGeneral
            s.soundEffectsTitle = base.soundEffectsTitle
            s.soundEffectsSubtitle = base.soundEffectsSubtitle
            s.languageTitle = base.languageTitle
            s.languageSubtitle = base.languageSubtitle
            s.languageSystem = base.languageSystem
            s.sectionDataBackup = base.sectionDataBackup
            s.exportBackupTitle = base.exportBackupTitle
            s.exportBackupSubtitle = base.exportBackupSubtitle
            s.restoreBackupTitle = base.restoreBackupTitle
            s.restoreBackupSubtitle = base.restoreBackupSubtitle
            s.clearHistoryTitle = base.clearHistoryTitle
            s.clearHistorySubtitle = base.clearHistorySubtitle
            s.clearHistoryDialogTitle = base.clearHistoryDialogTitle
            s.clearHistoryDialogBody = base.clearHistoryDialogBody
            s.clearAction = base.clearAction
            s.cancelAction = base.cancelAction
            s.backupSaved = base.backupSaved
            s.backupRestoredFmt = base.backupRestoredFmt
            s.historyCleared = base.historyCleared
            s.exportFailed = base.exportFailed
            s.restoreFailed = base.restoreFailed
            s.sectionApp = base.sectionApp
            s.aboutTitle = base.aboutTitle
            s.aboutSubtitleFmt = base.aboutSubtitleFmt
            s.themeModeLabel = base.themeModeLabel
            s.themeSystem = base.themeSystem
            s.themeLight = base.themeLight
            s.themeDark = base.themeDark
            s.amoledTitle = base.amoledTitle
            s.amoledSubtitle = base.amoledSubtitle
            s.colorsLabel = base.colorsLabel
            s.defaultColorsChip = base.defaultColorsChip
            s.customColorsTitle = base.customColorsTitle
            s.customColorsActive = base.customColorsActive
            s.customColorsHint = base.customColorsHint
            s.backToPresets = base.backToPresets
            s.applyCustomPalette = base.applyCustomPalette
            s.rolePrimary = base.rolePrimary
            s.roleSecondary = base.roleSecondary
            s.roleTertiary = base.roleTertiary
            s.hueLabel = base.hueLabel
            s.saturationLabel = base.saturationLabel
            s.brightnessLabel = base.brightnessLabel
            s.addLabel = base.addLabel
            s.deleteLabel = base.deleteLabel
            s.typographyNavLabel = base.typographyNavLabel
            s.defaultFontTitle = base.defaultFontTitle
            s.defaultFontSubtitle = base.defaultFontSubtitle
            s.compactBarTitle = base.compactBarTitle
            s.compactBarSubtitle = base.compactBarSubtitle
            s.updatesSourceLabel = base.updatesSourceLabel
            s.checkUpdatesTitle = base.checkUpdatesTitle
            s.checkUpdatesIdle = base.checkUpdatesIdle
            s.checkUpdatesChecking = base.checkUpdatesChecking
            s.checkUpdatesUpToDateFmt = base.checkUpdatesUpToDateFmt
            s.checkUpdatesAvailableFmt = base.checkUpdatesAvailableFmt
            s.checkUpdatesReadyFmt = base.checkUpdatesReadyFmt
            s.downloadingFmt = base.downloadingFmt
            s.updateAction = base.updateAction
            s.installAction = base.installAction
            s.githubRepoTitle = base.githubRepoTitle
            s.githubRepoSubtitle = base.githubRepoSubtitle
            s.versionBuildFmt = base.versionBuildFmt
            s.onboardingContinue = base.onboardingContinue
            s.onboardingStart = base.onboardingStart
            s.statsTitle = base.statsTitle
            s.statsSubtitle = base.statsSubtitle
            s.homeReadySubtitle = base.homeReadySubtitle
            s.homeFirstGame = base.homeFirstGame
            s.homeGamesPlayedFmt = base.homeGamesPlayedFmt
            s.homeReadyBadge = base.homeReadyBadge
            s.homeNextTable = base.homeNextTable
            s.homeTableDesc = base.homeTableDesc
            s.playersFmt = base.playersFmt
            s.cardsFmt = base.cardsFmt
            s.standardDeck = base.standardDeck
            s.modeClassic = base.modeClassic
            s.modeTransfer = base.modeTransfer
            s.modeStandard = base.modeStandard
            s.modeNoTrump = base.modeNoTrump
            s.dealingCards = base.dealingCards
            s.leaveMatchTitle = base.leaveMatchTitle
            s.leaveMatchBody = base.leaveMatchBody
            s.leaveMatchConfirm = base.leaveMatchConfirm
            s.leaveMatchDismiss = base.leaveMatchDismiss
            s.roundFmt = base.roundFmt
            s.noTrump = base.noTrump
            s.tableReady = base.tableReady
            s.tableReadyHint = base.tableReadyHint
            s.defendTable = base.defendTable
            s.throwInWindow = base.throwInWindow
            s.yourAttack = base.yourAttack
            s.chooseDefend = base.chooseDefend
            s.defendSelected = base.defendSelected
            s.transferNext = base.transferNext
            s.takeTable = base.takeTable
            s.chooseAttack = base.chooseAttack
            s.playAttack = base.playAttack
            s.chooseMatching = base.chooseMatching
            s.throwInSelected = base.throwInSelected
            s.passThrowIn = base.passThrowIn
            s.clearTable = base.clearTable
            s.yourHand = base.yourHand
            s.yourHandWaiting = base.yourHandWaiting
            s.tapCardHint = base.tapCardHint
            s.selectedSuffix = base.selectedSuffix
            s.sortSuit = base.sortSuit
            s.sortRank = base.sortRank
            s.matchComplete = base.matchComplete
            s.backToPlay = base.backToPlay
            s.useDefaultColors = base.useDefaultColors
            s.useDefaultColorsSubtitle = base.useDefaultColorsSubtitle
            s.navLeaderboard = base.navLeaderboard
            s.leaderboardTitle = base.leaderboardTitle
            s.leaderboardSubtitle = base.leaderboardSubtitle
            s.leaderboardNoData = base.leaderboardNoData
            s.leaderboardBestStreak = base.leaderboardBestStreak
            s.leaderboardWins = base.leaderboardWins
            s.leaderboardWinRate = base.leaderboardWinRate
            s.leaderboardByGame = base.leaderboardByGame
            s.submitScoreTitle = base.submitScoreTitle
            s.submitScoreDesc = base.submitScoreDesc
            s.submitScoreAction = base.submitScoreAction
            s.nicknameLabel = base.nicknameLabel
            s.globalPlayersLabel = base.globalPlayersLabel
            s.leaderboardOffline = base.leaderboardOffline
            s.onboardingWelcomeTitle = base.onboardingWelcomeTitle
            s.onboardingWelcomeSubtitle = base.onboardingWelcomeSubtitle
            s.onboardingPillGames = base.onboardingPillGames
            s.onboardingPillBots = base.onboardingPillBots
            s.onboardingPillColors = base.onboardingPillColors
            s.onboardingLanguageTitle = base.onboardingLanguageTitle
            s.onboardingLanguageSubtitle = base.onboardingLanguageSubtitle
            s.onboardingCustomizeTitle = base.onboardingCustomizeTitle
            s.onboardingCustomizeSubtitle = base.onboardingCustomizeSubtitle
            s.onboardingStartPlaying = base.onboardingStartPlaying
            s.onboardingBack = base.onboardingBack
            s.statsKicker = base.statsKicker
            s.statsAllGames = base.statsAllGames
            s.statsFirstMatchHint = base.statsFirstMatchHint
            s.statsAllInOneHint = base.statsAllInOneHint
            s.statsWinRate = base.statsWinRate
            s.statsOfFmt = base.statsOfFmt
            s.statsGames = base.statsGames
            s.statsWins = base.statsWins
            s.statsDurakLosses = base.statsDurakLosses
            s.statsStreak = base.statsStreak
            s.statsBestStreak = base.statsBestStreak
            s.statsByGame = base.statsByGame
            s.statsRecentMatches = base.statsRecentMatches
            s.statsNoMatchesTitle = base.statsNoMatchesTitle
            s.statsNoMatchesSubtitle = base.statsNoMatchesSubtitle
            s.statsResultWin = base.statsResultWin
            s.statsResultDraw = base.statsResultDraw
            s.statsResultLoss = base.statsResultLoss
            s.statsBotSingular = base.statsBotSingular
            s.statsBotPlural = base.statsBotPlural
            s.statsRoundsLabel = base.statsRoundsLabel
            s.sessionYou = base.sessionYou
            s.sessionBotPrefix = base.sessionBotPrefix
            s.sessionCardsFmt = base.sessionCardsFmt
            s.sessionMatchComplete = base.sessionMatchComplete
            s.sessionPlayAgain = base.sessionPlayAgain
            s.sessionLibrary = base.sessionLibrary
            s.sessionBackToLibrary = base.sessionBackToLibrary
            s.sessionChooseSuit = base.sessionChooseSuit
            s.sessionLeaveMatch = base.sessionLeaveMatch
            s.mpTitle = base.mpTitle
            s.mpSubtitle = base.mpSubtitle
            s.mpWifiDirect = base.mpWifiDirect
            s.mpBluetooth = base.mpBluetooth
            s.mpNearby = base.mpNearby
            s.mpHostRoom = base.mpHostRoom
            s.mpJoinRoom = base.mpJoinRoom
            s.mpRoomCode = base.mpRoomCode
            s.mpDisconnect = base.mpDisconnect
            s.mpPairedDevices = base.mpPairedDevices
            s.mpNoDevices = base.mpNoDevices
            s.trumpLabel = base.trumpLabel
            s.deckLabel = base.deckLabel
            s.deckFmt = base.deckFmt
            s.swipeToBrowseFmt = base.swipeToBrowseFmt
            s.roleAttack = base.roleAttack
            s.roleDefend = base.roleDefend
            s.durakDrawResult = base.durakDrawResult
            s.durakYouLost = base.durakYouLost
            s.durakOtherLostFmt = base.durakOtherLostFmt
            s.durakVictory = base.durakVictory
            s.durakDefeat = base.durakDefeat
            s.durakDrawTitle = base.durakDrawTitle
            s.reviewStepSummary = base.reviewStepSummary
            s.reviewStepMoves = base.reviewStepMoves
            s.reviewAccuracyLabel = base.reviewAccuracyLabel
            s.reviewGoodMoves = base.reviewGoodMoves
            s.reviewRiskyMoves = base.reviewRiskyMoves
            s.reviewTotalMoves = base.reviewTotalMoves
            s.reviewNextAction = base.reviewNextAction
            s.reviewCoachTitle = base.reviewCoachTitle
            s.reviewCoachSubtitle = base.reviewCoachSubtitle
            s.reviewCoachDisabled = base.reviewCoachDisabled
            s.reviewNoMoves = base.reviewNoMoves
            s.coachTransfer = base.coachTransfer
            s.coachTrumpEarly = base.coachTrumpEarly
            s.coachSolidAttack = base.coachSolidAttack
            s.coachCleanDefense = base.coachCleanDefense
            s.coachTrumpSave = base.coachTrumpSave
            s.coachTakeTable = base.coachTakeTable
            s.coachTagGood = base.coachTagGood
            s.coachTagOkay = base.coachTagOkay
            s.coachTagRisky = base.coachTagRisky
            s.turnFmt = base.turnFmt
            s.yourTurnLabel = base.yourTurnLabel
            s.thinkingFmt = base.thinkingFmt
            s.handOfFmt = base.handOfFmt
            s.yourHandUpper = base.yourHandUpper
            s.discardLabel = base.discardLabel
            s.activeSuitLabel = base.activeSuitLabel
            s.tapDeckToDraw = base.tapDeckToDraw
            s.drawAction = base.drawAction
            s.drawPenaltyFmt = base.drawPenaltyFmt
            s.drawPenaltySubFmt = base.drawPenaltySubFmt
            s.passAction = base.passAction
            s.dealerTurn = base.dealerTurn
            s.dealerLabel = base.dealerLabel
            s.dealerPlays = base.dealerPlays
            s.hitAction = base.hitAction
            s.standAction = base.standAction
            s.pondFmt = base.pondFmt
            s.askFmt = base.askFmt
            s.solitaireWonFmt = base.solitaireWonFmt
            s.suitSpades = base.suitSpades
            s.suitHearts = base.suitHearts
            s.suitDiamonds = base.suitDiamonds
            s.suitClubs = base.suitClubs
            s.drewCardFmt = base.drewCardFmt
            s.passedFmt = base.passedFmt
            s.playedFmt = base.playedFmt
            s.choseSuitFmt = base.choseSuitFmt
            s.lbProfileTitle = base.lbProfileTitle
            s.lbProfileSubtitle = base.lbProfileSubtitle
            s.lbProfileSavedFmt = base.lbProfileSavedFmt
            s.lbPasswordLabel = base.lbPasswordLabel
            s.lbSaveProfile = base.lbSaveProfile
            s.lbChangeProfile = base.lbChangeProfile
            s.lbGoogleComingSoon = base.lbGoogleComingSoon
            s.lbGithubSubmitTitle = base.lbGithubSubmitTitle
            s.lbGithubSubmitExplainer = base.lbGithubSubmitExplainer
            s.lbContinueToGithub = base.lbContinueToGithub
            s.lbSyncQueued = base.lbSyncQueued
            s.coachRatingLabel = base.coachRatingLabel
            s.coachRankGrandmaster = base.coachRankGrandmaster
            s.coachRankMaster = base.coachRankMaster
            s.coachRankStrategist = base.coachRankStrategist
            s.coachRankTactician = base.coachRankTactician
            s.coachRankNovice = base.coachRankNovice
            s.aiPackTitle = base.aiPackTitle
            s.aiPackNotInstalled = base.aiPackNotInstalled
            s.aiPackInstalledFmt = base.aiPackInstalledFmt
            s.aiPackDownload = base.aiPackDownload
            s.aiPackDownloading = base.aiPackDownloading
            s.aiPackDelete = base.aiPackDelete
            s.aiPackLowStorage = base.aiPackLowStorage
            s.aiPackLowRam = base.aiPackLowRam
            s.aiPackError = base.aiPackError
            s.aiPackDownloadHint = base.aiPackDownloadHint
            s.lbGateTitle = base.lbGateTitle
            s.lbGateSubtitle = base.lbGateSubtitle
            s.lbSignIn = base.lbSignIn
            s.lbRegister = base.lbRegister
            s.lbSignOut = base.lbSignOut
            s.lbAuthWrongCreds = base.lbAuthWrongCreds
            s.lbAuthNickEmpty = base.lbAuthNickEmpty
            s.lbAuthPinShort = base.lbAuthPinShort
            s.lbSyncNow = base.lbSyncNow
            s.lbSyncSentNote = base.lbSyncSentNote
            s.lbAboutGithubNote = base.lbAboutGithubNote
            s.navLearnAi = base.navLearnAi
            s.learnAiTitle = base.learnAiTitle
            s.learnAiNoModel = base.learnAiNoModel
            s.learnAiModelReadyFmt = base.learnAiModelReadyFmt
            s.learnAiWelcome = base.learnAiWelcome
            s.learnAiSetupTitle = base.learnAiSetupTitle
            s.learnAiSetupDesc = base.learnAiSetupDesc
            s.learnAiImportBtn = base.learnAiImportBtn
            s.learnAiGetModelBtn = base.learnAiGetModelBtn
            s.learnAiImportedFmt = base.learnAiImportedFmt
            s.learnAiImportFailed = base.learnAiImportFailed
            s.learnAiInputHint = base.learnAiInputHint
            s.learnAiNoMatchYet = base.learnAiNoMatchYet
            s.learnAiQuickLast = base.learnAiQuickLast
            s.learnAiQuickMistake = base.learnAiQuickMistake
            s.learnAiQuickTrump = base.learnAiQuickTrump
            s.learnAiQuickOpening = base.learnAiQuickOpening
            s.askAiAction = base.askAiAction
            s.trainingModeLabel = base.trainingModeLabel
            s.trainingAttackLowFmt = base.trainingAttackLowFmt
            s.trainingAttackWarnTrump = base.trainingAttackWarnTrump
            s.trainingDefendCleanFmt = base.trainingDefendCleanFmt
            s.trainingDefendTrumpFmt = base.trainingDefendTrumpFmt
            s.trainingDefendTake = base.trainingDefendTake
            s.trainingTransferTipFmt = base.trainingTransferTipFmt
            s.trainingSelectedSmart = base.trainingSelectedSmart
            s.trainingSelectedRisky = base.trainingSelectedRisky
            s.coachTopTipTitle = base.coachTopTipTitle
            s.warBattlefield = base.warBattlefield
            s.warRevealBattle = base.warRevealBattle
            s.solitaireMovesFmt = base.solitaireMovesFmt
            s.solitaireWaste = base.solitaireWaste
            s.solitaireUndo = base.solitaireUndo
            s.solitaireNewDeal = base.solitaireNewDeal
            s.lastCardChooseSuit8 = base.lastCardChooseSuit8
            s.lastCardNew = base.lastCardNew
            s.hubBuildTable = base.hubBuildTable
            s.hubOnDeviceHint = base.hubOnDeviceHint
            s.hubStartMatch = base.hubStartMatch
            s.dailyTitle = base.dailyTitle
            s.dailyDone = base.dailyDone
            s.dailyPlay2 = base.dailyPlay2
            s.dailyWinDurak = base.dailyWinDurak
            s.dailyTryNew = base.dailyTryNew
            s.achievementsTitle = base.achievementsTitle
            s.achFirstWin = base.achFirstWin
            s.achFirstWinDesc = base.achFirstWinDesc
            s.achStreak3 = base.achStreak3
            s.achStreak3Desc = base.achStreak3Desc
            s.achStreak5 = base.achStreak5
            s.achStreak5Desc = base.achStreak5Desc
            s.achGames10 = base.achGames10
            s.achGames10Desc = base.achGames10Desc
            s.achWins25 = base.achWins25
            s.achWins25Desc = base.achWins25Desc
            s.achAllRounder = base.achAllRounder
            s.achAllRounderDesc = base.achAllRounderDesc
            s.questsTitle = base.questsTitle
            s.questsFilterAll = base.questsFilterAll
            s.questsFilterDaily = base.questsFilterDaily
            s.questsFilterWeekly = base.questsFilterWeekly
            s.questsFilterCareer = base.questsFilterCareer
            s.levelFmt = base.levelFmt
            s.xpProgressFmt = base.xpProgressFmt
            s.questsCompletedFmt = base.questsCompletedFmt
            s.qDailyPlay2 = base.qDailyPlay2
            s.qDailyPlay2Desc = base.qDailyPlay2Desc
            s.qDailyWin1 = base.qDailyWin1
            s.qDailyWin1Desc = base.qDailyWin1Desc
            s.qDailyDurak = base.qDailyDurak
            s.qDailyDurakDesc = base.qDailyDurakDesc
            s.qDailyOther = base.qDailyOther
            s.qDailyOtherDesc = base.qDailyOtherDesc
            s.qDailyTough = base.qDailyTough
            s.qDailyToughDesc = base.qDailyToughDesc
            s.qWeekPlay5 = base.qWeekPlay5
            s.qWeekPlay5Desc = base.qWeekPlay5Desc
            s.qWeekWin3 = base.qWeekWin3
            s.qWeekWin3Desc = base.qWeekWin3Desc
            s.qWeekVariety2 = base.qWeekVariety2
            s.qWeekVariety2Desc = base.qWeekVariety2Desc
            s.qWeekDurak2 = base.qWeekDurak2
            s.qWeekDurak2Desc = base.qWeekDurak2Desc
            s.qWeekRounds10 = base.qWeekRounds10
            s.qWeekRounds10Desc = base.qWeekRounds10Desc
            s.qWeekMulti2 = base.qWeekMulti2
            s.qWeekMulti2Desc = base.qWeekMulti2Desc
            s.qCareerGames5 = base.qCareerGames5
            s.qCareerGames5Desc = base.qCareerGames5Desc
            s.qCareerGames25 = base.qCareerGames25
            s.qCareerGames25Desc = base.qCareerGames25Desc
            s.qCareerWins10 = base.qCareerWins10
            s.qCareerWins10Desc = base.qCareerWins10Desc
            s.qCareerExplorer5 = base.qCareerExplorer5
            s.qCareerExplorer5Desc = base.qCareerExplorer5Desc
            s.qCareerHard1 = base.qCareerHard1
            s.qCareerHard1Desc = base.qCareerHard1Desc
            s.qCareerRounds30 = base.qCareerRounds30
            s.qCareerRounds30Desc = base.qCareerRounds30Desc
            s.autoFoundationAction = base.autoFoundationAction
            s.freeCellWinMsg = base.freeCellWinMsg
            s.spiderRunsLabel = base.spiderRunsLabel
            s.spiderDealRow = base.spiderDealRow
            s.spiderWinMsg = base.spiderWinMsg
            s.onlineRoomBtn = base.onlineRoomBtn
            s.onlineRoomTitle = base.onlineRoomTitle
            s.onlineRoomDesc = base.onlineRoomDesc
            s.onlineHostBtn = base.onlineHostBtn
            s.onlineJoinBtn = base.onlineJoinBtn
            s.onlineLeaveBtn = base.onlineLeaveBtn
            s.onlineCodeLabel = base.onlineCodeLabel
            s.onlineEndpointLabel = base.onlineEndpointLabel
            s.onlineSyncedFmt = base.onlineSyncedFmt
            s.debertzTakeTrump = base.debertzTakeTrump
            s.debertzPassTrump = base.debertzPassTrump
            s.debertzNextRound = base.debertzNextRound
            s.thousandBid100 = base.thousandBid100
            s.thousandBid110 = base.thousandBid110
            s.thousandBid120 = base.thousandBid120
            s.gameLabel = base.gameLabel
            s.typeLabel = base.typeLabel
            s.playersLabel = base.playersLabel
            s.playersCountFmt = base.playersCountFmt
            s.botDifficultyLabel = base.botDifficultyLabel
            s.winnerGameFmt = base.winnerGameFmt
            s.winnerBooksFmt = base.winnerBooksFmt
            s.winnerLowestFmt = base.winnerLowestFmt
            s.tieBetweenFmt = base.tieBetweenFmt
            s.selectRankAndPlayer = base.selectRankAndPlayer
            s.blackjackPush = base.blackjackPush
            s.selectedLabel = base.selectedLabel
            }
            s.block()
            return s
        }

        val EN = build {
            navPlay = "Play"
            navStats = "Stats"
            navSettings = "Settings"
            settingsTitle = "Settings"
            settingsSubtitle = "Appearance, general, backup & app info"
            sectionCustomization = "APPEARANCE"
            designTitle = "Design"
            vibrationTitle = "Vibration"
            vibrationOff = "Off"
            vibrationLight = "Light"
            vibrationMed = "Med"
            vibrationStrong = "Strong"
            animationsTitle = "Animations"
            animFast = "Fast"
            animNormal = "Normal"
            animSlow = "Slow"
            sectionGeneral = "GENERAL"
            soundEffectsTitle = "Sound effects"
            soundEffectsSubtitle = "Card deal and round feedback audio"
            languageTitle = "Language"
            languageSubtitle = "Choose app language"
            languageSystem = "System"
            sectionDataBackup = "DATA & BACKUP"
            exportBackupTitle = "Export backup"
            exportBackupSubtitle = "Save settings to a .cghbackup file"
            restoreBackupTitle = "Restore backup"
            restoreBackupSubtitle = "Restore settings from a .cghbackup file"
            clearHistoryTitle = "Clear match history"
            clearHistorySubtitle = "Remove all saved match records"
            clearHistoryDialogTitle = "Clear match history?"
            clearHistoryDialogBody = "All saved match records will be permanently removed from this device."
            clearAction = "Clear"
            cancelAction = "Cancel"
            backupSaved = "Backup saved (.cghbackup)"
            backupRestoredFmt = "Restored %d settings"
            historyCleared = "Match history cleared"
            exportFailed = "Export failed"
            restoreFailed = "Restore failed"
            sectionApp = "APP"
            aboutTitle = "About"
            aboutSubtitleFmt = "Version %s · Updates & source"
            themeModeLabel = "THEME MODE"
            themeSystem = "System"
            themeLight = "Light"
            themeDark = "Dark"
            amoledTitle = "AMOLED pure black"
            amoledSubtitle = "True #000000 surfaces in dark mode"
            colorsLabel = "COLORS"
            defaultColorsChip = "Default"
            customColorsTitle = "Custom colors"
            customColorsActive = "Custom colors active · Tap to edit"
            customColorsHint = "Pick exact colors with visual sliders"
            backToPresets = "Back to presets"
            applyCustomPalette = "Apply custom palette"
            rolePrimary = "Primary"
            roleSecondary = "Secondary"
            roleTertiary = "Tertiary"
            hueLabel = "Hue"
            saturationLabel = "Saturation"
            brightnessLabel = "Brightness"
            addLabel = "Add"
            deleteLabel = "Delete"
            typographyNavLabel = "TYPOGRAPHY & NAVIGATION"
            defaultFontTitle = "Use default font"
            defaultFontSubtitle = "Off uses the bold M3 Expressive display font"
            compactBarTitle = "Compact bottom bar"
            compactBarSubtitle = "Hide labels on the bottom navigation bar"
            updatesSourceLabel = "UPDATES & SOURCE"
            checkUpdatesTitle = "Check for updates"
            checkUpdatesIdle = "Check for a newer version"
            checkUpdatesChecking = "Checking for updates…"
            checkUpdatesUpToDateFmt = "You're up to date (%s)"
            checkUpdatesAvailableFmt = "Version %s available"
            checkUpdatesReadyFmt = "Version %s ready to install"
            downloadingFmt = "Downloading %s…"
            updateAction = "Update"
            installAction = "Install"
            githubRepoTitle = "GitHub repository"
            githubRepoSubtitle = "Source code & issue tracker"
            versionBuildFmt = "Version %s · Build %d"
            onboardingContinue = "Continue"
            onboardingStart = "Start playing"
            statsTitle = "Statistics"
            statsSubtitle = "Local match history and results"
            homeReadySubtitle = "%s,\nready when you are."
            homeFirstGame = "Play your first local game."
            homeGamesPlayedFmt = "%d local games played. Your table is ready."
            homeReadyBadge = "READY TO PLAY"
            homeNextTable = "Your next table is waiting"
            homeTableDesc = "A private local table with bots. Start now or tune the rules before you deal."
            playersFmt = "%d players"
            cardsFmt = "%d cards"
            standardDeck = "Standard deck"
            modeClassic = "Classic"
            modeTransfer = "Transfer"
            modeStandard = "Standard"
            modeNoTrump = "No Trump"
            dealingCards = "Dealing cards…"
            leaveMatchTitle = "Leave this match?"
            leaveMatchBody = "Your current table will be closed and won't be saved to statistics."
            leaveMatchConfirm = "Leave"
            leaveMatchDismiss = "Keep playing"
            roundFmt = "Round %d"
            noTrump = "No Trump"
            tableReady = "The table is ready"
            tableReadyHint = "Choose a card from your hand to start the next move."
            defendTable = "DEFEND THE TABLE"
            throwInWindow = "THROW-IN WINDOW"
            yourAttack = "YOUR ATTACK"
            chooseDefend = "Choose a card to defend"
            defendSelected = "Defend selected card"
            transferNext = "Transfer to next player"
            takeTable = "Take the table"
            chooseAttack = "Choose a card to attack"
            playAttack = "Play attack"
            chooseMatching = "Choose a matching card"
            throwInSelected = "Throw in selected card"
            passThrowIn = "Pass throw-in"
            clearTable = "Clear the table"
            yourHand = "YOUR HAND"
            yourHandWaiting = "YOUR HAND · WAITING"
            tapCardHint = "Tap a card to select it"
            selectedSuffix = "selected"
            sortSuit = "Sort: Suit"
            sortRank = "Sort: Rank"
            matchComplete = "Match complete"
            backToPlay = "Back to Play"
        }

        val UK = build(EN) {
            navPlay = "Грати"
            navStats = "Статистика"
            navSettings = "Налаштування"
            settingsTitle = "Налаштування"
            settingsSubtitle = "Оформлення, загальні, резервна копія та про додаток"
            sectionCustomization = "ОФОРМЛЕННЯ"
            designTitle = "Дизайн"
            vibrationTitle = "Вібрація"
            vibrationOff = "Вимк"
            vibrationLight = "Легка"
            vibrationMed = "Серед."
            vibrationStrong = "Сильна"
            animationsTitle = "Анімації"
            animFast = "Швидко"
            animNormal = "Звичайно"
            animSlow = "Повільно"
            sectionGeneral = "ЗАГАЛЬНІ"
            soundEffectsTitle = "Звукові ефекти"
            soundEffectsSubtitle = "Звук роздачі карт і завершення раунду"
            languageTitle = "Мова"
            languageSubtitle = "Виберіть мову додатку"
            languageSystem = "Системна"
            sectionDataBackup = "ДАНІ ТА РЕЗЕРВНА КОПІЯ"
            exportBackupTitle = "Експорт копії"
            exportBackupSubtitle = "Зберегти налаштування у файл .cghbackup"
            restoreBackupTitle = "Відновити копію"
            restoreBackupSubtitle = "Відновити налаштування з файлу .cghbackup"
            clearHistoryTitle = "Очистити історію"
            clearHistorySubtitle = "Видалити всі збережені результати матчів"
            clearHistoryDialogTitle = "Очистити історію матчів?"
            clearHistoryDialogBody = "Усі збережені записи матчів буде назавжди видалено з цього пристрою."
            clearAction = "Очистити"
            cancelAction = "Скасувати"
            backupSaved = "Копію збережено (.cghbackup)"
            backupRestoredFmt = "Відновлено налаштувань: %d"
            historyCleared = "Історію матчів очищено"
            exportFailed = "Не вдалося експортувати"
            restoreFailed = "Не вдалося відновити"
            sectionApp = "ДОДАТОК"
            aboutTitle = "Про додаток"
            aboutSubtitleFmt = "Версія %s · Оновлення та код"
            themeModeLabel = "РЕЖИМ ТЕМИ"
            themeSystem = "Система"
            themeLight = "Світла"
            themeDark = "Темна"
            amoledTitle = "AMOLED чорний"
            amoledSubtitle = "Чистий #000000 фон у темному режимі"
            colorsLabel = "КОЛЬОРИ"
            defaultColorsChip = "Стандарт"
            customColorsTitle = "Свої кольори"
            customColorsActive = "Власна палітра · Натисніть для зміни"
            customColorsHint = "Підберіть точні кольори повзунками"
            backToPresets = "Назад до пресетів"
            applyCustomPalette = "Застосувати палітру"
            rolePrimary = "Основний"
            roleSecondary = "Додатк."
            roleTertiary = "Акцент"
            hueLabel = "Відтінок"
            saturationLabel = "Насиченість"
            brightnessLabel = "Яскравість"
            addLabel = "Додати"
            deleteLabel = "Видалити"
            typographyNavLabel = "ШРИФТ І НАВІГАЦІЯ"
            defaultFontTitle = "Стандартний шрифт"
            defaultFontSubtitle = "Вимкнено — виразний шрифт M3 Expressive"
            compactBarTitle = "Компактна панель"
            compactBarSubtitle = "Приховати підписи на нижній панелі"
            updatesSourceLabel = "ОНОВЛЕННЯ ТА КОД"
            checkUpdatesTitle = "Перевірити оновлення"
            checkUpdatesIdle = "Перевірити наявність нової версії"
            checkUpdatesChecking = "Перевірка оновлень…"
            checkUpdatesUpToDateFmt = "Встановлено останню версію (%s)"
            checkUpdatesAvailableFmt = "Доступна версія %s"
            checkUpdatesReadyFmt = "Версія %s готова до встановлення"
            downloadingFmt = "Завантаження %s…"
            updateAction = "Оновити"
            installAction = "Встановити"
            githubRepoTitle = "Репозиторій GitHub"
            githubRepoSubtitle = "Вихідний код і баг-трекер"
            versionBuildFmt = "Версія %s · Збірка %d"
            onboardingContinue = "Далі"
            onboardingStart = "Почати гру"
            statsTitle = "Статистика"
            statsSubtitle = "Історія матчів і результати"
            homeReadySubtitle = "%s,\nстіл готовий."
            homeFirstGame = "Зіграйте свою першу локальну партію."
            homeGamesPlayedFmt = "Зіграно партій: %d. Ваш стіл готовий."
            homeReadyBadge = "ГОТОВО ДО ГРИ"
            homeNextTable = "Ваш наступний стіл чекає"
            homeTableDesc = "Приватний локальний стіл із ботами. Почніть зараз або налаштуйте правила."
            playersFmt = "%d гравців"
            cardsFmt = "%d карт"
            standardDeck = "Стандартна колода"
            modeClassic = "Класика"
            modeTransfer = "Перевідний"
            modeStandard = "Підкидний"
            modeNoTrump = "Без козиря"
            dealingCards = "Роздаємо карти…"
            leaveMatchTitle = "Вийти з матчу?"
            leaveMatchBody = "Поточну партію буде закрито без збереження у статистику."
            leaveMatchConfirm = "Вийти"
            leaveMatchDismiss = "Грати далі"
            roundFmt = "Раунд %d"
            noTrump = "Без козиря"
            tableReady = "Стіл готовий"
            tableReadyHint = "Оберіть карту з руки, щоб зробити хід."
            defendTable = "ВІДБИЙТЕ АТАКУ"
            throwInWindow = "ПІДКИНУТИ КАРТИ"
            yourAttack = "ВАША АТАКА"
            chooseDefend = "Оберіть карту для захисту"
            defendSelected = "Відбити обраною картою"
            transferNext = "Перевести наступному"
            takeTable = "Взяти карти"
            chooseAttack = "Оберіть карту для атаки"
            playAttack = "Атакувати"
            chooseMatching = "Оберіть карту тієї ж гідності"
            throwInSelected = "Підкинути обрану карту"
            passThrowIn = "Пас"
            clearTable = "Бито"
            yourHand = "ВАШІ КАРТИ"
            yourHandWaiting = "ВАШІ КАРТИ · ОЧІКУВАННЯ"
            tapCardHint = "Натисніть на карту для вибору"
            selectedSuffix = "обрано"
            sortSuit = "Масть"
            sortRank = "Ранг"
            matchComplete = "Матч завершено"
            backToPlay = "До меню гри"
            useDefaultColors = "Стандартні кольори"
            useDefaultColorsSubtitle = "Динамічні кольори шпалер (Android 12+)"
            navLeaderboard = "Рейтинг"
            leaderboardTitle = "Лідерборд"
            leaderboardSubtitle = "Твій рейтинг, відсоток перемог і серії"
            leaderboardNoData = "Зіграй матч, щоб побачити свій рейтинг."
            leaderboardBestStreak = "Макс. серія"
            leaderboardWins = "Перемоги"
            leaderboardWinRate = "Вінрейт"
            leaderboardByGame = "ЗА ІГРАМИ"
            submitScoreTitle = "Надіслати результат"
            submitScoreDesc = "Поділися статистикою у глобальному рейтингу на GitHub. Відкриється готова заявка (Issue)."
            submitScoreAction = "У глобальний рейтинг"
            nicknameLabel = "Нікнейм"
            globalPlayersLabel = "ГРАВЦІ СВІТУ"
            leaderboardOffline = "Не вдалося завантажити рейтинг. Натисни оновлення."
            trumpLabel = "Козир"
            deckLabel = "Колода"
            deckFmt = "Колода (%d)"
            swipeToBrowseFmt = "%d карт · гортайте"
            roleAttack = "Атака"
            roleDefend = "Захист"
            durakDrawResult = "Усі гравці вийшли з карт."
            durakYouLost = "Ти залишився дураком у цьому раунді."
            durakOtherLostFmt = "%s — дурак цього раунду."
            durakVictory = "Перемога!"
            durakDefeat = "Поразка"
            durakDrawTitle = "Нічия"
            reviewStepSummary = "Підсумок"
            reviewStepMoves = "Розбір ходів"
            reviewAccuracyLabel = "Точність ходів"
            reviewGoodMoves = "Грамотні"
            reviewRiskyMoves = "Ризиковані"
            reviewTotalMoves = "Ходів"
            reviewNextAction = "Далі"
            reviewCoachTitle = "ШІ-розбір ходів"
            reviewCoachSubtitle = "Оцінка грамотних та ризикованих ходів у підсумку Дурака"
            reviewCoachDisabled = "ШІ-розбір вимкнено в Налаштуваннях."
            reviewNoMoves = "Немає записаних ходів для цього матчу."
            coachTransfer = "Сильне переведення — тиск перейшов на суперника"
            coachTrumpEarly = "Козир на початку — краще берегти старші козирі на фінал"
            coachSolidAttack = "Впевнена атака, тримаєш темп"
            coachCleanDefense = "Чистий захист без витрати козиря"
            coachTrumpSave = "Захист козирем, щоб не брати стіл"
            coachTakeTable = "Взяв карти, щоб зберегти ініціативу"
            coachTagGood = "Грамотно"
            coachTagOkay = "Норм"
            coachTagRisky = "Ризиковано"
            turnFmt = "Хід: %s"
            yourTurnLabel = "Твій хід"
            thinkingFmt = "%s думає…"
            handOfFmt = "КАРТИ: %s"
            yourHandUpper = "ТВОЇ КАРТИ"
            discardLabel = "Відбій"
            activeSuitLabel = "Активна масть"
            tapDeckToDraw = "Натисни колоду, щоб взяти"
            drawAction = "Взяти"
            drawPenaltyFmt = "Взяти %d"
            drawPenaltySubFmt = "Штраф +%d карт"
            passAction = "Пас"
            dealerTurn = "Хід дилера"
            dealerLabel = "ДИЛЕР"
            dealerPlays = "Хід дилера"
            hitAction = "Ще"
            standAction = "Стоп"
            pondFmt = "Колода %d"
            askFmt = "Попросити у %1\$s карту %2\$s"
            solitaireWonFmt = "Ти склав усі 4 стоси за %d ходів!"
            suitSpades = "Піки"
            suitHearts = "Черви"
            suitDiamonds = "Бубни"
            suitClubs = "Хрести"
            drewCardFmt = "%s взяв карту"
            passedFmt = "%s пасував"
            playedFmt = "%1\$s зіграв %2\$s"
            choseSuitFmt = "%1\$s обрав %2\$s"
            lbProfileTitle = "Профіль гравця"
            lbProfileSubtitle = "Збережи нікнейм і пароль для синхронізації (Google незабаром)"
            lbProfileSavedFmt = "Профіль: %s · Готово до синхронізації"
            lbPasswordLabel = "Пароль / PIN"
            lbSaveProfile = "Зберегти профіль"
            lbChangeProfile = "Змінити профіль"
            lbGoogleComingSoon = "Вхід через Google буде додано в наступному оновленні."
            lbGithubSubmitTitle = "Опублікувати в глобальний рейтинг?"
            lbGithubSubmitExplainer = "Глобальний рейтинг працює через GitHub. Кнопка «Далі» відкриє готову заявку — просто натисни кнопку відправки, і бот автоматично додасть твій результат."
            lbContinueToGithub = "Продовжити в GitHub"
            lbSyncQueued = "Статистику збережено локально. Готово до публікації."
            coachRatingLabel = "Рейтинг гри"
            coachRankGrandmaster = "Гросмейстер"
            coachRankMaster = "Майстер"
            coachRankStrategist = "Стратег"
            coachRankTactician = "Тактик"
            coachRankNovice = "Новачок"
            aiPackTitle = "Пакет ШІ-тренера (GitHub)"
            aiPackNotInstalled = "Не завантажено · економить місце"
            aiPackInstalledFmt = "Встановлено v%1\$s (%2\$d КБ) · На телефоні"
            aiPackDownload = "Завантажити"
            aiPackDownloading = "Завантаження…"
            aiPackDelete = "Видалити"
            aiPackLowStorage = "Замало вільного місця для пакету ШІ."
            aiPackLowRam = "Слабкий пристрій — завантаження ШІ необов'язкове."
            aiPackError = "Не вдалося завантажити пакет ШІ. Перевір інтернет."
            aiPackDownloadHint = "Завантаж необов'язковий пакет ШІ-тренера з GitHub у Налаштуваннях, щоб отримувати повний розбір ходів та рейтинг прямо на телефоні."
            lbGateTitle = "Увійди до рейтингу"
            lbGateSubtitle = "Увійди або зареєструйся, щоб бачити глобальний рейтинг і автоматично оновлювати свої результати."
            lbSignIn = "Увійти"
            lbRegister = "Зареєструватися"
            lbSignOut = "Вийти"
            lbAuthWrongCreds = "Невірний нікнейм або пароль/PIN."
            lbAuthNickEmpty = "Введи нікнейм (мінімум 2 символи)."
            lbAuthPinShort = "Пароль / PIN має бути від 4 символів."
            lbSyncNow = "Оновити рейтинг"
            lbSyncSentNote = "Статистику підготовлено прямо в додатку."
            lbAboutGithubNote = "Глобальний рейтинг і пакет ШІ працюють через GitHub (деталі в Про додаток)."
            navLearnAi = "ШІ"
            learnAiTitle = "Навчайся з ШІ"
            learnAiNoModel = "Режим протоколу · додай Gemma 3 1B (.task) для чату"
            learnAiModelReadyFmt = "Gemma 3 1B готова (%d МБ) · 100%% на телефоні"
            learnAiWelcome = "Зіграй партію в Дурака або запитай пораду по стратегії нижче."
            learnAiSetupTitle = "Підключи локальну Gemma 3 1B (~554 МБ)"
            learnAiSetupDesc = "Завантаж файл gemma3-1b-it-int4.task з Hugging Face (один раз прийми ліцензію), а потім обери його тут. Працює 100% офлайн тільки про карти."
            learnAiImportBtn = "Обрати .task"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Модель підключено (%d МБ). Готово до роботи на телефоні!"
            learnAiImportFailed = "Не вдалося імпортувати файл моделі."
            learnAiInputHint = "Запитай про партію або хід…"
            learnAiNoMatchYet = "Спочатку зіграй партію в Дурака, щоб створився файл протоколу."
            learnAiQuickLast = "Оціни останню гру"
            learnAiQuickMistake = "Головна помилка"
            learnAiQuickTrump = "Коли грати козир"
            learnAiQuickOpening = "Кращий дебют"
            askAiAction = "Запитати ШІ"
            trainingModeLabel = "Тренування"
            trainingAttackLowFmt = "Кращий хід: починай з %s (бережеш козирі та старші карти)."
            trainingAttackWarnTrump = "Обережно: обрано козир на початку — краще спершу іншу масть."
            trainingDefendCleanFmt = "Грамотний захист: бий картою %s (без витрати козиря)."
            trainingDefendTrumpFmt = "Можна лише козирем %s — або забери карти, якщо стіл малий."
            trainingDefendTake = "Немає чим відбити атаку — потрібно брати карти."
            trainingTransferTipFmt = "Сильне переведення! Карта %s перекладає тиск на суперника."
            trainingSelectedSmart = "Гарний вибір — ефективний хід із економією козирів."
            trainingSelectedRisky = "Ризиковано — ранній козир або надто висока карта."
            coachTopTipTitle = "Порада, що покращити"
            warBattlefield = "Поле бою"
            warRevealBattle = "Відкрити бій"
            solitaireMovesFmt = "Ходів %1\$d · %2\$d/52"
            solitaireWaste = "Скид"
            solitaireUndo = "Скасувати"
            solitaireNewDeal = "Нова роздача"
            lastCardChooseSuit8 = "Обери масть для 8"
            lastCardNew = "Нова"
            hubBuildTable = "Налаштуй свій стіл"
            hubOnDeviceHint = "Усе зберігається на цьому пристрої."
            hubStartMatch = "Почати матч"
            dailyTitle = "Щоденний челендж"
            dailyDone = "Готово"
            dailyPlay2 = "Зіграй 2 партії сьогодні"
            dailyWinDurak = "Виграй 1 партію в Дурака сьогодні"
            dailyTryNew = "Виграй 1 партію в будь-яку гру сьогодні"
            achievementsTitle = "Досягнення"
            achFirstWin = "Перша перемога"
            achFirstWinDesc = "Виграй свій перший матч"
            achStreak3 = "Гаряча рука"
            achStreak3Desc = "Серія з 3 перемог поспіль"
            achStreak5 = "Незупинний"
            achStreak5Desc = "Серія з 5 перемог поспіль"
            achGames10 = "Свій за столом"
            achGames10Desc = "Заверши 10 матчів"
            achWins25 = "Майстер карт"
            achWins25Desc = "Здобудь 25 перемог"
            achAllRounder = "Універсал"
            achAllRounderDesc = "Зіграй у 3 різні гри"
            questsTitle = "Квести та досвід"
            questsFilterAll = "Усі"
            questsFilterDaily = "Щоденні"
            questsFilterWeekly = "Тижневі"
            questsFilterCareer = "Кар'єра"
            levelFmt = "Рівень %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d вик."
            qDailyPlay2 = "Подвійний стіл"
            qDailyPlay2Desc = "Зіграй 2 матчі сьогодні"
            qDailyWin1 = "Перемога дня"
            qDailyWin1Desc = "Виграй 1 матч сьогодні"
            qDailyDurak = "Тренування в Дурака"
            qDailyDurakDesc = "Зіграй 1 матч у Дурака сьогодні"
            qDailyOther = "Зміна обстановки"
            qDailyOtherDesc = "Зіграй у будь-яку гру крім Дурака сьогодні"
            qDailyTough = "Виклик дня"
            qDailyToughDesc = "Переможи середніх або складних ботів сьогодні"
            qWeekPlay5 = "Постійний гравець"
            qWeekPlay5Desc = "Зіграй 5 матчів за тиждень"
            qWeekWin3 = "Вдалий тиждень"
            qWeekWin3Desc = "Виграй 3 матчі за тиждень"
            qWeekVariety2 = "Різноманіття тижня"
            qWeekVariety2Desc = "Зіграй у 2 різні гри за тиждень"
            qWeekDurak2 = "Чемпіон Дурака"
            qWeekDurak2Desc = "Виграй 2 матчі в Дурака за тиждень"
            qWeekRounds10 = "Марафон"
            qWeekRounds10Desc = "Пройди 10 раундів за тиждень"
            qWeekMulti2 = "Повний стіл"
            qWeekMulti2Desc = "Зіграй 2 матчі проти 2+ ботів за тиждень"
            qCareerGames5 = "Розминка"
            qCareerGames5Desc = "Зіграй 5 матчів загалом"
            qCareerGames25 = "Ветеран столу"
            qCareerGames25Desc = "Зіграй 25 матчів загалом"
            qCareerWins10 = "Картярська акула"
            qCareerWins10Desc = "Виграй 10 матчів загалом"
            qCareerExplorer5 = "Великий дослідник"
            qCareerExplorer5Desc = "Зіграй у 5 різних ігор"
            qCareerHard1 = "Гроза ботів"
            qCareerHard1Desc = "Переможи складних ботів хоча б раз"
            qCareerRounds30 = "Досвідчений гравець"
            qCareerRounds30Desc = "Заверши 30 раундів загалом"
            autoFoundationAction = "Авто"
            freeCellWinMsg = "Перемога! Усі 52 карти на базах."
            spiderRunsLabel = "Серії"
            spiderDealRow = "Роздати 10"
            spiderWinMsg = "Перемога! Усі 8 серій Павука зібрано."
            onlineRoomBtn = "Онлайн"
            onlineRoomTitle = "Онлайн-кімната"
            onlineRoomDesc = "Створи кімнату або підключись за кодом і IP:Port (Wi-Fi / роздача / Інтернет)."
            onlineHostBtn = "Створити"
            onlineJoinBtn = "Увійти"
            onlineLeaveBtn = "Вийти з кімнати"
            onlineCodeLabel = "Код кімнати"
            onlineEndpointLabel = "IP:Port хоста"
            onlineSyncedFmt = "Синхр. ходів: %d"
            debertzTakeTrump = "Взяти козир"
            debertzPassTrump = "Пас"
            debertzNextRound = "Наступний раунд"
            thousandBid100 = "Замовити 100"
            thousandBid110 = "Замовити 110"
            thousandBid120 = "Замовити 120"
            gameLabel = "Гра"
            typeLabel = "Режим"
            playersLabel = "Гравці"
            playersCountFmt = "%d гравців"
            botDifficultyLabel = "Складність ботів"
            winnerGameFmt = "%1\$s перемагає в %2\$s!"
            winnerBooksFmt = "%1\$s перемагає (%2\$d книжок)!"
            winnerLowestFmt = "%1\$s перемагає з найменшим рахунком!"
            tieBetweenFmt = "Нічия: %s."
            selectRankAndPlayer = "Обери ранг і гравця"
            blackjackPush = "Нічия"
            selectedLabel = "Вибрано"
            onboardingWelcomeTitle = "Твій стіл\nготовий."
            onboardingWelcomeSubtitle = "Дурак, Черви, Піки, Блекджек та інші — офлайн, чітко і в стилі Material 3 Expressive."
            onboardingPillGames = "9 ігор"
            onboardingPillBots = "Розумні боти"
            onboardingPillColors = "Твої кольори"
            onboardingLanguageTitle = "Обери мову"
            onboardingLanguageSubtitle = "Мову можна змінити будь-коли в налаштуваннях."
            onboardingCustomizeTitle = "Налаштуй під себе"
            onboardingCustomizeSubtitle = "Режим теми й кольори окремо — змінюй у налаштуваннях."
            onboardingStartPlaying = "Почати гру"
            onboardingBack = "Назад"
            statsKicker = "ТВОЯ АКТИВНІСТЬ"
            statsAllGames = "Усі ігри"
            statsFirstMatchHint = "Перший матч почне твою статистику."
            statsAllInOneHint = "Усі твої матчі разом в одному місці."
            statsWinRate = "Вінрейт"
            statsOfFmt = "%1\$d з %2\$d"
            statsGames = "Ігор"
            statsWins = "Перемог"
            statsDurakLosses = "Програшів"
            statsStreak = "Серія"
            statsBestStreak = "Найкраща"
            statsByGame = "За іграми"
            statsRecentMatches = "Останні матчі"
            statsNoMatchesTitle = "Ще немає матчів"
            statsNoMatchesSubtitle = "Зіграй у карткову гру, і результати з'являться тут."
            statsResultWin = "ПЕРЕМОГА"
            statsResultDraw = "НІЧИЯ"
            statsResultLoss = "ПОРАЗКА"
            statsBotSingular = "бот"
            statsBotPlural = "боти"
            statsRoundsLabel = "раундів"
            sessionYou = "Ти"
            sessionBotPrefix = "Бот"
            sessionCardsFmt = "%d карт"
            sessionMatchComplete = "Матч завершено"
            sessionPlayAgain = "Грати ще"
            sessionLibrary = "Бібліотека"
            sessionBackToLibrary = "До бібліотеки"
            sessionChooseSuit = "Обери масть"
            sessionLeaveMatch = "Вийти з матчу"
            mpTitle = "Локальний мультиплеєр"
            mpSubtitle = "Wi-Fi Direct, Bluetooth або Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Створити кімнату"
            mpJoinRoom = "Приєднатися"
            mpRoomCode = "Код кімнати"
            mpDisconnect = "Відключитися"
            mpPairedDevices = "Сполучені пристрої"
            mpNoDevices = "Сполучених пристроїв поки не знайдено."
        }

        val PL = build(EN) {
            navPlay = "Graj"
            navStats = "Statystyki"
            navSettings = "Ustawienia"
            settingsTitle = "Ustawienia"
            settingsSubtitle = "Wygląd, ogólne, kopia zapasowa i aplikacja"
            sectionCustomization = "WYGLĄD"
            designTitle = "Motyw"
            vibrationTitle = "Wibracje"
            vibrationOff = "Wył."
            vibrationLight = "Lekkie"
            vibrationMed = "Śred."
            vibrationStrong = "Silne"
            animationsTitle = "Animacje"
            animFast = "Szybkie"
            animNormal = "Normalne"
            animSlow = "Wolne"
            sectionGeneral = "OGÓLNE"
            soundEffectsTitle = "Efekty dźwiękowe"
            soundEffectsSubtitle = "Dźwięki rozdania kart i rundy"
            languageTitle = "Język"
            languageSubtitle = "Wybierz język aplikacji"
            languageSystem = "Systemowy"
            sectionDataBackup = "DANE I KOPIA"
            exportBackupTitle = "Eksportuj kopię"
            exportBackupSubtitle = "Zapisz ustawienia w pliku .cghbackup"
            restoreBackupTitle = "Przywróć kopię"
            restoreBackupSubtitle = "Przywróć ustawienia z pliku .cghbackup"
            clearHistoryTitle = "Wyczyść historię"
            clearHistorySubtitle = "Usuń wszystkie zapisane mecze"
            clearHistoryDialogTitle = "Wyczyścić historię meczów?"
            clearHistoryDialogBody = "Wszystkie zapisane wyniki zostaną trwale usunięte z tego urządzenia."
            clearAction = "Wyczyść"
            cancelAction = "Anuluj"
            backupSaved = "Zapisano kopię (.cghbackup)"
            backupRestoredFmt = "Przywrócono ustawień: %d"
            historyCleared = "Historia została wyczyszczona"
            exportFailed = "Eksport nie powiódł się"
            restoreFailed = "Przywracanie nie powiodło się"
            sectionApp = "APLIKACJA"
            aboutTitle = "O aplikacji"
            aboutSubtitleFmt = "Wersja %s · Aktualizacje i kod"
            themeModeLabel = "TRYB MOTYWU"
            themeSystem = "System"
            themeLight = "Jasny"
            themeDark = "Ciemny"
            amoledTitle = "Czerń AMOLED"
            amoledSubtitle = "Czyste #000000 w trybie ciemnym"
            colorsLabel = "KOLORY"
            defaultColorsChip = "Domyślne"
            customColorsTitle = "Własne kolory"
            customColorsActive = "Własna paleta · Dotknij, aby edytować"
            customColorsHint = "Wybierz dokładne kolory suwakami"
            backToPresets = "Powrót do palet"
            applyCustomPalette = "Zastosuj paletę"
            rolePrimary = "Główny"
            roleSecondary = "Dodatk."
            roleTertiary = "Akcent"
            hueLabel = "Odcień"
            saturationLabel = "Nasycenie"
            brightnessLabel = "Jasność"
            addLabel = "Dodaj"
            deleteLabel = "Usuń"
            typographyNavLabel = "CZCIONKA I NAWIGACJA"
            defaultFontTitle = "Domyślna czcionka"
            defaultFontSubtitle = "Wył. używa czcionki M3 Expressive"
            compactBarTitle = "Kompaktowy pasek"
            compactBarSubtitle = "Ukryj etykiety na dolnym pasku"
            updatesSourceLabel = "AKTUALIZACJE I KOD"
            checkUpdatesTitle = "Sprawdź aktualizacje"
            checkUpdatesIdle = "Sprawdź dostępność nowej wersji"
            checkUpdatesChecking = "Sprawdzanie aktualizacji…"
            checkUpdatesUpToDateFmt = "Masz najnowszą wersję (%s)"
            checkUpdatesAvailableFmt = "Dostępna wersja %s"
            checkUpdatesReadyFmt = "Wersja %s gotowa do instalacji"
            downloadingFmt = "Pobieranie %s…"
            updateAction = "Aktualizuj"
            installAction = "Zainstaluj"
            githubRepoTitle = "Repozytorium GitHub"
            githubRepoSubtitle = "Kod źródłowy i zgłoszenia"
            versionBuildFmt = "Wersja %s · Kompilacja %d"
            onboardingContinue = "Dalej"
            onboardingStart = "Zacznij grać"
            statsTitle = "Statystyki"
            statsSubtitle = "Historia meczów i wyniki"
            homeReadySubtitle = "%s,\ngotowe do gry."
            homeFirstGame = "Zagraj swoją pierwszą lokalną grę."
            homeGamesPlayedFmt = "Rozegranych gier: %d. Stół jest gotowy."
            homeReadyBadge = "GOTOWE DO GRY"
            homeNextTable = "Twój następny stół czeka"
            homeTableDesc = "Prywatny stół z botami. Zacznij teraz lub zmień zasady."
            playersFmt = "%d graczy"
            cardsFmt = "%d kart"
            standardDeck = "Standardowa talia"
            modeClassic = "Klasyk"
            modeTransfer = "Przerzut"
            modeStandard = "Standard"
            modeNoTrump = "Bez atutu"
            dealingCards = "Rozdawanie kart…"
            leaveMatchTitle = "Opuścić mecz?"
            leaveMatchBody = "Obecna gra zostanie zamknięta bez zapisu w statystykach."
            leaveMatchConfirm = "Wyjdź"
            leaveMatchDismiss = "Graj dalej"
            roundFmt = "Runda %d"
            noTrump = "Bez atutu"
            tableReady = "Stół jest gotowy"
            tableReadyHint = "Wybierz kartę z ręki, aby rozpocząć ruch."
            defendTable = "BROŃ STOŁU"
            throwInWindow = "DOŁÓŻ KARTY"
            yourAttack = "TWÓJ ATAK"
            chooseDefend = "Wybierz kartę do obrony"
            defendSelected = "Broń wybraną kartą"
            transferNext = "Prześlij dalej"
            takeTable = "Zabierz stół"
            chooseAttack = "Wybierz kartę do ataku"
            playAttack = "Atakuj"
            chooseMatching = "Wybierz pasującą kartę"
            throwInSelected = "Dołóż wybraną kartę"
            passThrowIn = "Pas"
            clearTable = "Wyczyść stół"
            yourHand = "TWOJE KARTY"
            yourHandWaiting = "TWOJE KARTY · CZEKAJ"
            tapCardHint = "Dotknij karty, aby ją wybrać"
            selectedSuffix = "wybrano"
            sortSuit = "Kolor"
            sortRank = "Figura"
            matchComplete = "Mecz zakończony"
            backToPlay = "Wróć do gry"
            useDefaultColors = "Domyślne kolory"
            useDefaultColorsSubtitle = "Dynamiczne kolory tapety (Android 12+)"
            navLeaderboard = "Ranking"
            leaderboardTitle = "Ranking"
            leaderboardSubtitle = "Twoje wyniki, wygrane i serie"
            leaderboardNoData = "Zagraj mecz, aby zobaczyć ranking."
            leaderboardBestStreak = "Naj. seria"
            leaderboardWins = "Wygrane"
            leaderboardWinRate = "Skutecz."
            leaderboardByGame = "WEDŁUG GRY"
            submitScoreTitle = "Wyślij wynik"
            submitScoreDesc = "Udostępnij statystyki w globalnym rankingu na GitHubie."
            submitScoreAction = "Wyślij do rankingu"
            nicknameLabel = "Pseudonim"
            globalPlayersLabel = "GRACZE GLOBALNI"
            leaderboardOffline = "Nie udało się pobrać rankingu. Odśwież."
            trumpLabel = "Atut"
            deckLabel = "Talia"
            deckFmt = "Talia (%d)"
            swipeToBrowseFmt = "%d kart · przesuwaj"
            roleAttack = "Atak"
            roleDefend = "Obrona"
            durakDrawResult = "Wszyscy pozbyli się kart."
            durakYouLost = "Zostałeś Durakiem w tej rundzie."
            durakOtherLostFmt = "%s zostaje Durakiem."
            durakVictory = "Zwycięstwo!"
            durakDefeat = "Porażka"
            durakDrawTitle = "Remis"
            reviewStepSummary = "Podsumowanie"
            reviewStepMoves = "Analiza ruchów"
            reviewAccuracyLabel = "Celność ruchów"
            reviewGoodMoves = "Dobre"
            reviewRiskyMoves = "Ryzykowne"
            reviewTotalMoves = "Ruchy"
            reviewNextAction = "Dalej"
            reviewCoachTitle = "Trener AI"
            reviewCoachSubtitle = "Ocenia dobre i ryzykowne ruchy w Duraku"
            reviewCoachDisabled = "Trener AI jest wyłączony w Ustawieniach."
            reviewNoMoves = "Brak zapisanych ruchów."
            coachTransfer = "Mocne przełożenie presji"
            coachTrumpEarly = "Wczesny atut — zachowaj wysokie na końcówkę"
            coachSolidAttack = "Solidny atak utrzymujący tempo"
            coachCleanDefense = "Czysta obrona bez atutu"
            coachTrumpSave = "Obrona atutem, by nie brać kart"
            coachTakeTable = "Pobranie kart dla zachowania inicjatywy"
            coachTagGood = "Dobrze"
            coachTagOkay = "OK"
            coachTagRisky = "Ryzyko"
            turnFmt = "Tura: %s"
            yourTurnLabel = "Twoja tura"
            thinkingFmt = "%s myśli…"
            handOfFmt = "KARTY: %s"
            yourHandUpper = "TWOJE KARTY"
            discardLabel = "Stos"
            activeSuitLabel = "Aktywny kolor"
            tapDeckToDraw = "Dotknij talii, aby dobrać"
            drawAction = "Dobierz"
            drawPenaltyFmt = "Dobierz %d"
            drawPenaltySubFmt = "Kara +%d kart"
            passAction = "Pas"
            dealerTurn = "Tura krupiera"
            dealerLabel = "KRUPIER"
            dealerPlays = "Ruch krupiera"
            hitAction = "Dobierz"
            standAction = "Pasuj"
            pondFmt = "Talia %d"
            askFmt = "Zapytaj %1\$s o %2\$s"
            solitaireWonFmt = "Ułożyłeś wszystkie 4 stosy w %d ruchach!"
            suitSpades = "Pik"
            suitHearts = "Kier"
            suitDiamonds = "Karo"
            suitClubs = "Trefl"
            drewCardFmt = "%s dobrał kartę"
            passedFmt = "%s spasował"
            playedFmt = "%1\$s zagrał %2\$s"
            choseSuitFmt = "%1\$s wybrał %2\$s"
            lbProfileTitle = "Profil gracza"
            lbProfileSubtitle = "Zapisz nick i PIN (logowanie Google wkrótce)"
            lbProfileSavedFmt = "Profil: %s · Gotowy do synchronizacji"
            lbPasswordLabel = "Hasło / PIN"
            lbSaveProfile = "Zapisz profil"
            lbChangeProfile = "Edytuj profil"
            lbGoogleComingSoon = "Logowanie Google pojawi się w przyszłej aktualizacji."
            lbGithubSubmitTitle = "Opublikować w rankingu GitHub?"
            lbGithubSubmitExplainer = "Ranking działa przez GitHub. Kontynuuj otworzy gotowe zgłoszenie — wystarczy je wysłać."
            lbContinueToGithub = "Przejdź do GitHub"
            lbSyncQueued = "Statystyki zapisane lokalnie."
            coachRatingLabel = "Ocena gry"
            coachRankGrandmaster = "Arcymistrz"
            coachRankMaster = "Mistrz"
            coachRankStrategist = "Strateg"
            coachRankTactician = "Taktyk"
            coachRankNovice = "Początkujący"
            aiPackTitle = "Pakiet trenera AI (GitHub)"
            aiPackNotInstalled = "Nie pobrano · oszczędza miejsce"
            aiPackInstalledFmt = "Zainstalowano v%1\$s (%2\$d KB) · Lokalnie"
            aiPackDownload = "Pobierz"
            aiPackDownloading = "Pobieranie…"
            aiPackDelete = "Usuń"
            aiPackLowStorage = "Za mało wolnego miejsca na pakiet AI."
            aiPackLowRam = "Mało pamięci RAM — pobieranie opcjonalne."
            aiPackError = "Nie udało się pobrać pakietu AI."
            aiPackDownloadHint = "Pobierz opcjonalny pakiet AI z GitHub w Ustawieniach."
            lbGateTitle = "Zaloguj się do rankingu"
            lbGateSubtitle = "Zarejestruj się lub zaloguj, aby zobaczyć ranking globalny."
            lbSignIn = "Zaloguj się"
            lbRegister = "Zarejestruj się"
            lbSignOut = "Wyloguj"
            lbAuthWrongCreds = "Nieprawidłowy nick lub PIN."
            lbAuthNickEmpty = "Wpisz nick (min. 2 znaki)."
            lbAuthPinShort = "PIN musi mieć min. 4 znaki."
            lbSyncNow = "Synchronizuj"
            lbSyncSentNote = "Statystyki gotowe w aplikacji."
            lbAboutGithubNote = "Ranking i pakiet AI korzystają z GitHub."
            navLearnAi = "AI"
            learnAiTitle = "Ucz się z AI"
            learnAiNoModel = "Tryb protokołu · dodaj Gemma 3 1B (.task)"
            learnAiModelReadyFmt = "Gemma 3 1B gotowa (%d MB) · lokalnie"
            learnAiWelcome = "Zagraj partię w Duraka lub zapytaj o strategię."
            learnAiSetupTitle = "Podłącz lokalny Gemma 3 1B (~554 MB)"
            learnAiSetupDesc = "Pobierz gemma3-1b-it-int4.task z Hugging Face i zaimportuj tutaj."
            learnAiImportBtn = "Importuj .task"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Model zaimportowano (%d MB)."
            learnAiImportFailed = "Błąd importu modelu."
            learnAiInputHint = "Zapytaj o ruch lub partię…"
            learnAiNoMatchYet = "Najpierw zagraj partię w Duraka."
            learnAiQuickLast = "Oceń ostatnią grę"
            learnAiQuickMistake = "Główny błąd"
            learnAiQuickTrump = "Kiedy grać atut"
            learnAiQuickOpening = "Najlepsze otwarcie"
            askAiAction = "Zapytaj AI"
            trainingModeLabel = "Trening"
            trainingAttackLowFmt = "Najlepszy ruch: zagraj %s (oszczędzasz atuty)."
            trainingAttackWarnTrump = "Uwaga: wczesny atut — spróbuj najpierw inny kolor."
            trainingDefendCleanFmt = "Dobra obrona: przebij %s bez atutu."
            trainingDefendTrumpFmt = "Tylko atut %s — albo weź karty."
            trainingDefendTake = "Brak karty do obrony — musisz wziąć stół."
            trainingTransferTipFmt = "Mocne przełożenie! %s przerzuca presję."
            trainingSelectedSmart = "Dobry wybór — oszczędzasz atuty."
            trainingSelectedRisky = "Ryzykowny wybór — wczesny atut."
            coachTopTipTitle = "Wskazówka do poprawy"
            warBattlefield = "Pole bitwy"
            warRevealBattle = "Odsłoń bitwę"
            solitaireMovesFmt = "Ruchy %1\$d · %2\$d/52"
            solitaireWaste = "Odrzut"
            solitaireUndo = "Cofnij"
            solitaireNewDeal = "Nowe rozdanie"
            lastCardChooseSuit8 = "Wybierz kolor dla 8"
            lastCardNew = "Nowa"
            hubBuildTable = "Ustaw swój stół"
            hubOnDeviceHint = "Wszystko zostaje na tym urządzeniu."
            hubStartMatch = "Rozpocznij mecz"
            dailyTitle = "Wyzwanie dnia"
            dailyDone = "Gotowe"
            dailyPlay2 = "Zagraj 2 mecze dzisiaj"
            dailyWinDurak = "Wygraj 1 mecz w Duraka dzisiaj"
            dailyTryNew = "Wygraj 1 dowolny mecz dzisiaj"
            achievementsTitle = "Osiągnięcia"
            achFirstWin = "Pierwsze zwycięstwo"
            achFirstWinDesc = "Wygraj swój pierwszy mecz"
            achStreak3 = "Gorąca ręka"
            achStreak3Desc = "Seria 3 wygranych"
            achStreak5 = "Nie do zatrzymania"
            achStreak5Desc = "Seria 5 wygranych"
            achGames10 = "Stały gracz"
            achGames10Desc = "Rozegraj 10 meczów"
            achWins25 = "Mistrz kart"
            achWins25Desc = "Wygraj 25 meczów"
            achAllRounder = "Wszechstronny"
            achAllRounderDesc = "Zagraj w 3 różne gry"
            questsTitle = "Zadania i XP"
            questsFilterAll = "Wszystkie"
            questsFilterDaily = "Dzienne"
            questsFilterWeekly = "Tygodniowe"
            questsFilterCareer = "Kariera"
            levelFmt = "Poziom %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d got."
            qDailyPlay2 = "Podwójny stół"
            qDailyPlay2Desc = "Rozegraj dziś 2 mecze"
            qDailyWin1 = "Zwycięzca dnia"
            qDailyWin1Desc = "Wygraj dziś 1 mecz"
            qDailyDurak = "Trening Durnia"
            qDailyDurakDesc = "Rozegraj dziś 1 mecz w Durnia"
            qDailyOther = "Odmiana"
            qDailyOtherDesc = "Zagraj dziś w inną grę niż Dureń"
            qDailyTough = "Trudne wyzwanie"
            qDailyToughDesc = "Pokonaj dziś średnie lub trudne boty"
            qWeekPlay5 = "Stały gracz"
            qWeekPlay5Desc = "Rozegraj 5 meczów w tym tygodniu"
            qWeekWin3 = "Dobry tydzień"
            qWeekWin3Desc = "Wygraj 3 mecze w tym tygodniu"
            qWeekVariety2 = "Różnorodność"
            qWeekVariety2Desc = "Zagraj w 2 różne gry w tym tygodniu"
            qWeekDurak2 = "Mistrz Durnia"
            qWeekDurak2Desc = "Wygraj 2 mecze w Durnia w tym tygodniu"
            qWeekRounds10 = "Maraton"
            qWeekRounds10Desc = "Ukończ 10 rund w tym tygodniu"
            qWeekMulti2 = "Pełny stół"
            qWeekMulti2Desc = "Rozegraj 2 mecze przeciwko 2+ botom"
            qCareerGames5 = "Rozgrzewka"
            qCareerGames5Desc = "Rozegraj 5 meczów łącznie"
            qCareerGames25 = "Weteran stołu"
            qCareerGames25Desc = "Rozegraj 25 meczów łącznie"
            qCareerWins10 = "Rekin karciany"
            qCareerWins10Desc = "Wygraj 10 meczów łącznie"
            qCareerExplorer5 = "Odkrywca"
            qCareerExplorer5Desc = "Zagraj w 5 różnych gier"
            qCareerHard1 = "Pogromca botów"
            qCareerHard1Desc = "Pokonaj trudne boty przynajmniej raz"
            qCareerRounds30 = "Weteran rund"
            qCareerRounds30Desc = "Ukończ 30 rund łącznie"
            autoFoundationAction = "Auto"
            freeCellWinMsg = "Zwycięstwo! Wszystkie 52 karty ułożone."
            spiderRunsLabel = "Serie"
            spiderDealRow = "Rozdaj 10"
            spiderWinMsg = "Zwycięstwo! Wszystkie 8 serii Pająka gotowe."
            onlineRoomBtn = "Online"
            onlineRoomTitle = "Pokój online"
            onlineRoomDesc = "Utwórz pokój lub dołącz przez kod i IP:Port (Wi-Fi / hotspot / Internet)."
            onlineHostBtn = "Utwórz"
            onlineJoinBtn = "Dołącz"
            onlineLeaveBtn = "Opuść pokój"
            onlineCodeLabel = "Kod pokoju"
            onlineEndpointLabel = "IP:Port hosta"
            onlineSyncedFmt = "Zsynchr. ruchy: %d"
            debertzTakeTrump = "Weź atut"
            debertzPassTrump = "Pas"
            debertzNextRound = "Następna runda"
            thousandBid100 = "Licytuj 100"
            thousandBid110 = "Licytuj 110"
            thousandBid120 = "Licytuj 120"
            gameLabel = "Gra"
            typeLabel = "Tryb"
            playersLabel = "Gracze"
            playersCountFmt = "%d graczy"
            botDifficultyLabel = "Poziom botów"
            winnerGameFmt = "%1\$s wygrywa %2\$s!"
            winnerBooksFmt = "%1\$s wygrywa (%2\$d kompletów)!"
            winnerLowestFmt = "%1\$s wygrywa z najmniejszą liczbą punktów!"
            tieBetweenFmt = "Remis: %s."
            selectRankAndPlayer = "Wybierz rangę i gracza"
            blackjackPush = "Remis"
            selectedLabel = "Wybrano"
            onboardingWelcomeTitle = "Twój stół\njest gotowy."
            onboardingWelcomeSubtitle = "Dureń, Kierki, Piki, Blackjack i inne — offline, wyraźnie i w stylu Material 3 Expressive."
            onboardingPillGames = "9 gier"
            onboardingPillBots = "Mądre boty"
            onboardingPillColors = "Twoje kolory"
            onboardingLanguageTitle = "Wybierz język"
            onboardingLanguageSubtitle = "Możesz to zmienić w dowolnym momencie w Ustawieniach."
            onboardingCustomizeTitle = "Dostosuj do siebie"
            onboardingCustomizeSubtitle = "Tryb motywu i kolory są oddzielne."
            onboardingStartPlaying = "Rozpocznij grę"
            onboardingBack = "Wstecz"
            statsKicker = "TWOJA AKTYWNOŚĆ"
            statsAllGames = "Wszystkie gry"
            statsFirstMatchHint = "Pierwszy mecz rozpocznie historię."
            statsAllInOneHint = "Wszystkie Twoje mecze razem."
            statsWinRate = "Wygrane %"
            statsOfFmt = "%1\$d z %2\$d"
            statsGames = "Gry"
            statsWins = "Wygrane"
            statsDurakLosses = "Przegrane"
            statsStreak = "Seria"
            statsBestStreak = "Najlepsza"
            statsByGame = "Według gry"
            statsRecentMatches = "Ostatnie mecze"
            statsNoMatchesTitle = "Brak meczów"
            statsNoMatchesSubtitle = "Zagraj w grę karcianą, a wyniki pojawią się tutaj."
            statsResultWin = "WYGRANA"
            statsResultDraw = "REMIS"
            statsResultLoss = "PRZEGRANA"
            statsBotSingular = "bot"
            statsBotPlural = "boty"
            statsRoundsLabel = "rund"
            sessionYou = "Ty"
            sessionBotPrefix = "Bot"
            sessionCardsFmt = "%d kart"
            sessionMatchComplete = "Mecz zakończony"
            sessionPlayAgain = "Zagraj ponownie"
            sessionLibrary = "Biblioteka"
            sessionBackToLibrary = "Powrót do biblioteki"
            sessionChooseSuit = "Wybierz kolor"
            sessionLeaveMatch = "Opuść mecz"
            mpTitle = "Multiplayer lokalny"
            mpSubtitle = "Wi-Fi Direct, Bluetooth lub Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Utwórz pokój"
            mpJoinRoom = "Dołącz"
            mpRoomCode = "Kod pokoju"
            mpDisconnect = "Rozłącz"
            mpPairedDevices = "Sparowane urządzenia"
            mpNoDevices = "Nie znaleziono sparowanych urządzeń."
        }

        val DE = build(EN) {
            navPlay = "Spielen"
            navStats = "Statistik"
            navSettings = "Einstellungen"
            settingsTitle = "Einstellungen"
            settingsSubtitle = "Design, Allgemein, Backup & App-Info"
            sectionCustomization = "DESIGN"
            designTitle = "Design"
            vibrationTitle = "Vibration"
            vibrationOff = "Aus"
            vibrationLight = "Leicht"
            vibrationMed = "Mittel"
            vibrationStrong = "Stark"
            animationsTitle = "Animationen"
            animFast = "Schnell"
            animNormal = "Normal"
            animSlow = "Langsam"
            sectionGeneral = "ALLGEMEIN"
            soundEffectsTitle = "Soundeffekte"
            soundEffectsSubtitle = "Ton beim Austeilen und Rundenende"
            languageTitle = "Sprache"
            languageSubtitle = "App-Sprache wählen"
            languageSystem = "System"
            sectionDataBackup = "DATEN & BACKUP"
            exportBackupTitle = "Backup exportieren"
            exportBackupSubtitle = "Einstellungen als .cghbackup speichern"
            restoreBackupTitle = "Backup wiederherstellen"
            restoreBackupSubtitle = "Aus einer .cghbackup-Datei laden"
            clearHistoryTitle = "Verlauf löschen"
            clearHistorySubtitle = "Alle gespeicherten Spiele entfernen"
            clearHistoryDialogTitle = "Spielverlauf löschen?"
            clearHistoryDialogBody = "Alle gespeicherten Ergebnisse werden dauerhaft gelöscht."
            clearAction = "Löschen"
            cancelAction = "Abbrechen"
            backupSaved = "Backup gespeichert (.cghbackup)"
            backupRestoredFmt = "%d Einstellungen wiederhergestellt"
            historyCleared = "Spielverlauf gelöscht"
            exportFailed = "Export fehlgeschlagen"
            restoreFailed = "Wiederherstellung fehlgeschlagen"
            sectionApp = "APP"
            aboutTitle = "Über die App"
            aboutSubtitleFmt = "Version %s · Updates & Quellcode"
            themeModeLabel = "DESIGNMODUS"
            themeSystem = "System"
            themeLight = "Hell"
            themeDark = "Dunkel"
            amoledTitle = "AMOLED-Schwarz"
            amoledSubtitle = "Echtes #000000 im dunklen Modus"
            colorsLabel = "FARBEN"
            defaultColorsChip = "Standard"
            customColorsTitle = "Eigene Farben"
            customColorsActive = "Eigene Palette · Tippen zum Bearbeiten"
            customColorsHint = "Exakte Farben mit Reglern wählen"
            backToPresets = "Zurück zu Vorlagen"
            applyCustomPalette = "Palette anwenden"
            rolePrimary = "Primär"
            roleSecondary = "Sekund."
            roleTertiary = "Tertiär"
            hueLabel = "Farbton"
            saturationLabel = "Sättigung"
            brightnessLabel = "Helligkeit"
            addLabel = "Neu"
            deleteLabel = "Löschen"
            typographyNavLabel = "SCHRIFT & NAVIGATION"
            defaultFontTitle = "Standardschrift"
            defaultFontSubtitle = "Aus nutzt die M3 Expressive Schriftart"
            compactBarTitle = "Kompakte Leiste"
            compactBarSubtitle = "Beschriftungen unten ausblenden"
            updatesSourceLabel = "UPDATES & QUELLCODE"
            checkUpdatesTitle = "Nach Updates suchen"
            checkUpdatesIdle = "Neue Version prüfen"
            checkUpdatesChecking = "Suche nach Updates…"
            checkUpdatesUpToDateFmt = "Aktuell (%s)"
            checkUpdatesAvailableFmt = "Version %s verfügbar"
            checkUpdatesReadyFmt = "Version %s bereit zur Installation"
            downloadingFmt = "Lade %s…"
            updateAction = "Aktualisieren"
            installAction = "Installieren"
            githubRepoTitle = "GitHub-Repository"
            githubRepoSubtitle = "Quellcode & Issue-Tracker"
            versionBuildFmt = "Version %s · Build %d"
            onboardingContinue = "Weiter"
            onboardingStart = "Jetzt spielen"
            statsTitle = "Statistik"
            statsSubtitle = "Lokaler Spielverlauf und Ergebnisse"
            homeReadySubtitle = "%s,\nbereit wenn du es bist."
            homeFirstGame = "Starte dein erstes lokales Spiel."
            homeGamesPlayedFmt = "%d Spiele gespielt. Dein Tisch ist bereit."
            homeReadyBadge = "SPIELBEREIT"
            homeNextTable = "Dein nächster Tisch wartet"
            homeTableDesc = "Ein lokaler Tisch mit Bots. Starte sofort oder passe die Regeln an."
            playersFmt = "%d Spieler"
            cardsFmt = "%d Karten"
            standardDeck = "Standarddeck"
            modeClassic = "Klassisch"
            modeTransfer = "Weitergeben"
            modeStandard = "Standard"
            modeNoTrump = "Ohne Trumpf"
            dealingCards = "Karten werden ausgeteilt…"
            leaveMatchTitle = "Spiel verlassen?"
            leaveMatchBody = "Das aktuelle Spiel wird ohne Speicherung beendet."
            leaveMatchConfirm = "Verlassen"
            leaveMatchDismiss = "Weiterspielen"
            roundFmt = "Runde %d"
            noTrump = "Ohne Trumpf"
            tableReady = "Der Tisch ist bereit"
            tableReadyHint = "Wähle eine Karte aus deiner Hand."
            defendTable = "TISCH VERTEIDIGEN"
            throwInWindow = "NACHLEGEN"
            yourAttack = "DEIN ANGRIFF"
            chooseDefend = "Karte zum Verteidigen wählen"
            defendSelected = "Mit Karte verteidigen"
            transferNext = "Weitergeben"
            takeTable = "Karten aufnehmen"
            chooseAttack = "Karte für Angriff wählen"
            playAttack = "Angreifen"
            chooseMatching = "Passende Karte wählen"
            throwInSelected = "Karte nachlegen"
            passThrowIn = "Passen"
            clearTable = "Tisch räumen"
            yourHand = "DEINE HAND"
            yourHandWaiting = "DEINE HAND · WARTEN"
            tapCardHint = "Tippe auf eine Karte zum Auswählen"
            selectedSuffix = "gewählt"
            sortSuit = "Farbe"
            sortRank = "Wert"
            matchComplete = "Spiel beendet"
            backToPlay = "Zurück"
            useDefaultColors = "Standardfarben"
            useDefaultColorsSubtitle = "Dynamische Hintergrundfarben (Android 12+)"
            navLeaderboard = "Rangliste"
            leaderboardTitle = "Rangliste"
            leaderboardSubtitle = "Deine Platzierungen, Siege & Serien"
            leaderboardNoData = "Spiele ein Spiel für deine Rangliste."
            leaderboardBestStreak = "Beste Serie"
            leaderboardWins = "Siege"
            leaderboardWinRate = "Quote"
            leaderboardByGame = "NACH SPIEL"
            submitScoreTitle = "Ergebnis senden"
            submitScoreDesc = "Teile deine Statistiken in der globalen GitHub-Rangliste."
            submitScoreAction = "In Rangliste eintragen"
            nicknameLabel = "Spitzname"
            globalPlayersLabel = "GLOBALE SPIELER"
            leaderboardOffline = "Rangliste nicht erreichbar. Erneut versuchen."
            trumpLabel = "Trumpf"
            deckLabel = "Deck"
            deckFmt = "Deck (%d)"
            swipeToBrowseFmt = "%d Karten · wischen"
            roleAttack = "Angriff"
            roleDefend = "Abwehr"
            durakDrawResult = "Alle haben ihre Karten abgelegt."
            durakYouLost = "Du bist der Durak dieser Runde."
            durakOtherLostFmt = "%s ist der Durak."
            durakVictory = "Sieg!"
            durakDefeat = "Niederlage"
            durakDrawTitle = "Remis"
            reviewStepSummary = "Überblick"
            reviewStepMoves = "Zuganalyse"
            reviewAccuracyLabel = "Zuggenauigkeit"
            reviewGoodMoves = "Stark"
            reviewRiskyMoves = "Riskant"
            reviewTotalMoves = "Züge"
            reviewNextAction = "Weiter"
            reviewCoachTitle = "KI-Zugcoach"
            reviewCoachSubtitle = "Bewertet starke und riskante Durak-Züge"
            reviewCoachDisabled = "KI-Zugcoach ist in den Einstellungen deaktiviert."
            reviewNoMoves = "Keine Züge aufgezeichnet."
            coachTransfer = "Starker Weitergabe-Zug"
            coachTrumpEarly = "Trumpf früh genutzt — hohe für das Ende sparen"
            coachSolidAttack = "Solider Angriff mit Druck"
            coachCleanDefense = "Saubere Abwehr ohne Trumpf"
            coachTrumpSave = "Trumpf zur Verteidigung genutzt"
            coachTakeTable = "Karten genommen, um Tempo zu sichern"
            coachTagGood = "Stark"
            coachTagOkay = "Okay"
            coachTagRisky = "Riskant"
            turnFmt = "Am Zug: %s"
            yourTurnLabel = "Dein Zug"
            thinkingFmt = "%s überlegt…"
            handOfFmt = "HAND: %s"
            yourHandUpper = "DEINE HAND"
            discardLabel = "Ablage"
            activeSuitLabel = "Aktive Farbe"
            tapDeckToDraw = "Deck antippen zum Ziehen"
            drawAction = "Ziehen"
            drawPenaltyFmt = "%d ziehen"
            drawPenaltySubFmt = "+%d Strafkarten"
            passAction = "Passen"
            dealerTurn = "Dealer am Zug"
            dealerLabel = "DEALER"
            dealerPlays = "Dealer spielt"
            hitAction = "Karte"
            standAction = "Halten"
            pondFmt = "Stapel %d"
            askFmt = "%1\$s nach %2\$s fragen"
            solitaireWonFmt = "Alle 4 Stapel in %d Zügen gelöst!"
            suitSpades = "Pik"
            suitHearts = "Herz"
            suitDiamonds = "Karo"
            suitClubs = "Kreuz"
            drewCardFmt = "%s hat gezogen"
            passedFmt = "%s hat gepasst"
            playedFmt = "%1\$s spielte %2\$s"
            choseSuitFmt = "%1\$s wählte %2\$s"
            lbProfileTitle = "Spielerprofil"
            lbProfileSubtitle = "Nickname & PIN speichern (Google-Login bald)"
            lbProfileSavedFmt = "Profil: %s · Sync bereit"
            lbPasswordLabel = "Passwort / PIN"
            lbSaveProfile = "Profil speichern"
            lbChangeProfile = "Profil ändern"
            lbGoogleComingSoon = "Google-Anmeldung folgt in einem späteren Update."
            lbGithubSubmitTitle = "In GitHub-Rangliste teilen?"
            lbGithubSubmitExplainer = "Die Rangliste läuft über GitHub. Weiter öffnet ein ausgefülltes Issue — einfach absenden."
            lbContinueToGithub = "Weiter zu GitHub"
            lbSyncQueued = "Lokal aktualisiert. Bereit zum Teilen."
            coachRatingLabel = "Spielwertung"
            coachRankGrandmaster = "Großmeister"
            coachRankMaster = "Meister"
            coachRankStrategist = "Stratege"
            coachRankTactician = "Taktiker"
            coachRankNovice = "Anfänger"
            aiPackTitle = "KI-Coach-Paket (GitHub)"
            aiPackNotInstalled = "Nicht geladen · spart Speicher"
            aiPackInstalledFmt = "Installiert v%1\$s (%2\$d KB) · Lokal"
            aiPackDownload = "Laden"
            aiPackDownloading = "Lädt…"
            aiPackDelete = "Löschen"
            aiPackLowStorage = "Zu wenig Speicherplatz für das KI-Paket."
            aiPackLowRam = "Wenig RAM — Download optional."
            aiPackError = "Download fehlgeschlagen."
            aiPackDownloadHint = "Lade das optionale KI-Coach-Paket in den Einstellungen von GitHub."
            lbGateTitle = "Zur Rangliste anmelden"
            lbGateSubtitle = "Melde dich an oder registriere dich für die globale Rangliste."
            lbSignIn = "Anmelden"
            lbRegister = "Registrieren"
            lbSignOut = "Abmelden"
            lbAuthWrongCreds = "Falscher Name oder PIN."
            lbAuthNickEmpty = "Mindestens 2 Zeichen eingeben."
            lbAuthPinShort = "PIN muss mind. 4 Zeichen haben."
            lbSyncNow = "Synchronisieren"
            lbSyncSentNote = "In der App bereit."
            lbAboutGithubNote = "Rangliste und KI-Paket laufen über GitHub."
            navLearnAi = "KI"
            learnAiTitle = "Lernen mit KI"
            learnAiNoModel = "Protokollmodus · Gemma 3 1B (.task) importieren"
            learnAiModelReadyFmt = "Gemma 3 1B bereit (%d MB) · lokal"
            learnAiWelcome = "Spiele eine Runde Durak oder frage nach Strategie."
            learnAiSetupTitle = "Lokales Gemma 3 1B (~554 MB) verbinden"
            learnAiSetupDesc = "Lade gemma3-1b-it-int4.task von Hugging Face herunter und importiere es hier."
            learnAiImportBtn = ".task wählen"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Modell importiert (%d MB)."
            learnAiImportFailed = "Modellimport fehlgeschlagen."
            learnAiInputHint = "Frage zu deinem Zug…"
            learnAiNoMatchYet = "Spiele zuerst eine Partie Durak."
            learnAiQuickLast = "Letzte Partie"
            learnAiQuickMistake = "Hauptfehler"
            learnAiQuickTrump = "Wann Trumpf"
            learnAiQuickOpening = "Beste Eröffnung"
            askAiAction = "KI fragen"
            trainingModeLabel = "Training"
            trainingAttackLowFmt = "Bester Zug: spiele %s (schont Trümpfe)."
            trainingAttackWarnTrump = "Achtung: früher Trumpf — versuche erst eine andere Farbe."
            trainingDefendCleanFmt = "Gute Abwehr: stich mit %s ohne Trumpf."
            trainingDefendTrumpFmt = "Nur Trumpf %s hilft — oder aufnehmen."
            trainingDefendTake = "Keine Karte schlägt den Angriff — aufnehmen."
            trainingTransferTipFmt = "Starke Weitergabe! %s schiebt Druck weiter."
            trainingSelectedSmart = "Gute Wahl — spart Trümpfe."
            trainingSelectedRisky = "Riskant — früher Trumpf oder hohe Karte."
            coachTopTipTitle = "Tipp zur Verbesserung"
            warBattlefield = "Schlachtfeld"
            warRevealBattle = "Kampf zeigen"
            solitaireMovesFmt = "Züge %1\$d · %2\$d/52"
            solitaireWaste = "Ablage"
            solitaireUndo = "Zurück"
            solitaireNewDeal = "Neu geben"
            lastCardChooseSuit8 = "Farbe für 8 wählen"
            lastCardNew = "Neu"
            hubBuildTable = "Tisch einstellen"
            hubOnDeviceHint = "Alles bleibt auf diesem Gerät."
            hubStartMatch = "Match starten"
            dailyTitle = "Tagesaufgabe"
            dailyDone = "Erledigt"
            dailyPlay2 = "Spiele heute 2 Partien"
            dailyWinDurak = "Gewinne heute 1 Durak-Partie"
            dailyTryNew = "Gewinne heute 1 beliebige Partie"
            achievementsTitle = "Erfolge"
            achFirstWin = "Erster Sieg"
            achFirstWinDesc = "Gewinne dein erstes Spiel"
            achStreak3 = "Heiße Hand"
            achStreak3Desc = "3 Siege in Folge"
            achStreak5 = "Unaufhaltsam"
            achStreak5Desc = "5 Siege in Folge"
            achGames10 = "Stammspieler"
            achGames10Desc = "Beende 10 Partien"
            achWins25 = "Kartenmeister"
            achWins25Desc = "Gewinne 25 Partien"
            achAllRounder = "Allrounder"
            achAllRounderDesc = "Spiele 3 verschiedene Spiele"
            questsTitle = "Quests & XP"
            questsFilterAll = "Alle"
            questsFilterDaily = "Täglich"
            questsFilterWeekly = "Wöchentlich"
            questsFilterCareer = "Karriere"
            levelFmt = "Stufe %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d erl."
            qDailyPlay2 = "Doppeltisch"
            qDailyPlay2Desc = "Spiele heute 2 Partien"
            qDailyWin1 = "Tagessieger"
            qDailyWin1Desc = "Gewinne heute 1 Partie"
            qDailyDurak = "Durak-Training"
            qDailyDurakDesc = "Spiele heute 1 Runde Durak"
            qDailyOther = "Abwechslung"
            qDailyOtherDesc = "Spiele heute ein anderes Spiel als Durak"
            qDailyTough = "Harte Probe"
            qDailyToughDesc = "Gewinne heute gegen mittlere oder schwere Bots"
            qWeekPlay5 = "Stammspieler"
            qWeekPlay5Desc = "Spiele diese Woche 5 Partien"
            qWeekWin3 = "Starke Woche"
            qWeekWin3Desc = "Gewinne diese Woche 3 Partien"
            qWeekVariety2 = "Tischwechsel"
            qWeekVariety2Desc = "Spiele diese Woche 2 verschiedene Spiele"
            qWeekDurak2 = "Durak-Meister"
            qWeekDurak2Desc = "Gewinne diese Woche 2 Durak-Partien"
            qWeekRounds10 = "Marathon"
            qWeekRounds10Desc = "Schließe diese Woche 10 Runden ab"
            qWeekMulti2 = "Voller Tisch"
            qWeekMulti2Desc = "Spiele 2 Partien gegen 2+ Bots"
            qCareerGames5 = "Aufwärmen"
            qCareerGames5Desc = "Spiele insgesamt 5 Partien"
            qCareerGames25 = "Tisch-Veteran"
            qCareerGames25Desc = "Spiele insgesamt 25 Partien"
            qCareerWins10 = "Kartenhai"
            qCareerWins10Desc = "Gewinne insgesamt 10 Partien"
            qCareerExplorer5 = "Entdecker"
            qCareerExplorer5Desc = "Spiele 5 verschiedene Spiele"
            qCareerHard1 = "Profi-Bezwinger"
            qCareerHard1Desc = "Besiege schwere Bots mindestens einmal"
            qCareerRounds30 = "Rundensammler"
            qCareerRounds30Desc = "Schließe insgesamt 30 Runden ab"
            autoFoundationAction = "Auto"
            freeCellWinMsg = "Sieg! Alle 52 Karten abgelegt."
            spiderRunsLabel = "Reihen"
            spiderDealRow = "10 geben"
            spiderWinMsg = "Sieg! Alle 8 Spider-Reihen komplett."
            onlineRoomBtn = "Online"
            onlineRoomTitle = "Online-Raum"
            onlineRoomDesc = "Erstelle einen Raum oder tritt per Code & IP:Port bei (WLAN / Hotspot / Internet)."
            onlineHostBtn = "Hosten"
            onlineJoinBtn = "Beitreten"
            onlineLeaveBtn = "Raum verlassen"
            onlineCodeLabel = "Raumcode"
            onlineEndpointLabel = "Host IP:Port"
            onlineSyncedFmt = "Synchr. Züge: %d"
            debertzTakeTrump = "Trumpf nehmen"
            debertzPassTrump = "Passen"
            debertzNextRound = "Nächste Runde"
            thousandBid100 = "100 bieten"
            thousandBid110 = "110 bieten"
            thousandBid120 = "120 bieten"
            gameLabel = "Spiel"
            typeLabel = "Modus"
            playersLabel = "Spieler"
            playersCountFmt = "%d Spieler"
            botDifficultyLabel = "Bot-Schwierigkeit"
            winnerGameFmt = "%1\$s gewinnt %2\$s!"
            winnerBooksFmt = "%1\$s gewinnt mit %2\$d Büchern!"
            winnerLowestFmt = "%1\$s gewinnt mit den wenigsten Punkten!"
            tieBetweenFmt = "Unentschieden: %s."
            selectRankAndPlayer = "Rang und Spieler wählen"
            blackjackPush = "Unentschieden"
            selectedLabel = "Ausgewählt"
            onboardingWelcomeTitle = "Dein Tisch\nist bereit."
            onboardingWelcomeSubtitle = "Durak, Herzen, Pik, Blackjack und mehr — offline, klar und in Material 3 Expressive."
            onboardingPillGames = "9 Spiele"
            onboardingPillBots = "Schlaue Bots"
            onboardingPillColors = "Deine Farben"
            onboardingLanguageTitle = "Sprache wählen"
            onboardingLanguageSubtitle = "Jederzeit in den Einstellungen änderbar."
            onboardingCustomizeTitle = "Mach es zu deinem"
            onboardingCustomizeSubtitle = "Designmodus und Farben bleiben getrennt."
            onboardingStartPlaying = "Jetzt spielen"
            onboardingBack = "Zurück"
            statsKicker = "DEINE AKTIVITÄT"
            statsAllGames = "Alle Spiele"
            statsFirstMatchHint = "Dein erstes Match startet die Bilanz."
            statsAllInOneHint = "Alle deine Matches gesammelt."
            statsWinRate = "Siegquote"
            statsOfFmt = "%1\$d von %2\$d"
            statsGames = "Spiele"
            statsWins = "Siege"
            statsDurakLosses = "Niederlagen"
            statsStreak = "Serie"
            statsBestStreak = "Beste"
            statsByGame = "Nach Spiel"
            statsRecentMatches = "Letzte Matches"
            statsNoMatchesTitle = "Noch keine Matches"
            statsNoMatchesSubtitle = "Spiele ein Kartenspiel, dann erscheinen hier deine Ergebnisse."
            statsResultWin = "SIEG"
            statsResultDraw = "REMIS"
            statsResultLoss = "NIEDERLAGE"
            statsBotSingular = "Bot"
            statsBotPlural = "Bots"
            statsRoundsLabel = "Runden"
            sessionYou = "Du"
            sessionBotPrefix = "Bot"
            sessionCardsFmt = "%d Karten"
            sessionMatchComplete = "Match beendet"
            sessionPlayAgain = "Nochmal spielen"
            sessionLibrary = "Bibliothek"
            sessionBackToLibrary = "Zur Bibliothek"
            sessionChooseSuit = "Farbe wählen"
            sessionLeaveMatch = "Match verlassen"
            mpTitle = "Lokaler Mehrspieler"
            mpSubtitle = "Wi-Fi Direct, Bluetooth oder Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Raum erstellen"
            mpJoinRoom = "Beitreten"
            mpRoomCode = "Raumcode"
            mpDisconnect = "Trennen"
            mpPairedDevices = "Gekoppelte Geräte"
            mpNoDevices = "Keine gekoppelten Geräte gefunden."
        }

        val ES = build(EN) {
            navPlay = "Jugar"
            navStats = "Estadísticas"
            navSettings = "Ajustes"
            settingsTitle = "Ajustes"
            settingsSubtitle = "Apariencia, general, copia e información"
            sectionCustomization = "APARIENCIA"
            designTitle = "Diseño"
            vibrationTitle = "Vibración"
            vibrationOff = "No"
            vibrationLight = "Suave"
            vibrationMed = "Media"
            vibrationStrong = "Fuerte"
            animationsTitle = "Animaciones"
            animFast = "Rápida"
            animNormal = "Normal"
            animSlow = "Lenta"
            sectionGeneral = "GENERAL"
            soundEffectsTitle = "Efectos de sonido"
            soundEffectsSubtitle = "Audio al repartir y al terminar ronda"
            languageTitle = "Idioma"
            languageSubtitle = "Elige el idioma de la app"
            languageSystem = "Sistema"
            sectionDataBackup = "DATOS Y COPIA"
            exportBackupTitle = "Exportar copia"
            exportBackupSubtitle = "Guardar ajustes en un archivo .cghbackup"
            restoreBackupTitle = "Restaurar copia"
            restoreBackupSubtitle = "Cargar ajustes desde .cghbackup"
            clearHistoryTitle = "Borrar historial"
            clearHistorySubtitle = "Eliminar todos los partidos guardados"
            clearHistoryDialogTitle = "¿Borrar historial de partidas?"
            clearHistoryDialogBody = "Todos los registros se eliminarán permanentemente."
            clearAction = "Borrar"
            cancelAction = "Cancelar"
            backupSaved = "Copia guardada (.cghbackup)"
            backupRestoredFmt = "%d ajustes restaurados"
            historyCleared = "Historial borrado"
            exportFailed = "Error al exportar"
            restoreFailed = "Error al restaurar"
            sectionApp = "APLICACIÓN"
            aboutTitle = "Acerca de"
            aboutSubtitleFmt = "Versión %s · Actualizaciones y código"
            themeModeLabel = "MODO DE TEMA"
            themeSystem = "Sistema"
            themeLight = "Claro"
            themeDark = "Oscuro"
            amoledTitle = "Negro AMOLED"
            amoledSubtitle = "Fondo #000000 real en modo oscuro"
            colorsLabel = "COLORES"
            defaultColorsChip = "Predet."
            customColorsTitle = "Colores propios"
            customColorsActive = "Paleta activa · Toca para editar"
            customColorsHint = "Elige colores exactos con controles"
            backToPresets = "Volver a paletas"
            applyCustomPalette = "Aplicar paleta"
            rolePrimary = "Primario"
            roleSecondary = "Secund."
            roleTertiary = "Terciario"
            hueLabel = "Tono"
            saturationLabel = "Saturación"
            brightnessLabel = "Brillo"
            addLabel = "Añadir"
            deleteLabel = "Eliminar"
            typographyNavLabel = "FUENTE Y NAVEGACIÓN"
            defaultFontTitle = "Fuente predeterminada"
            defaultFontSubtitle = "Desactivado usa la fuente M3 Expressive"
            compactBarTitle = "Barra compacta"
            compactBarSubtitle = "Ocultar etiquetas en la barra inferior"
            updatesSourceLabel = "ACTUALIZACIONES Y CÓDIGO"
            checkUpdatesTitle = "Buscar actualizaciones"
            checkUpdatesIdle = "Comprobar si hay nueva versión"
            checkUpdatesChecking = "Buscando actualizaciones…"
            checkUpdatesUpToDateFmt = "Al día (%s)"
            checkUpdatesAvailableFmt = "Versión %s disponible"
            checkUpdatesReadyFmt = "Versión %s lista para instalar"
            downloadingFmt = "Descargando %s…"
            updateAction = "Actualizar"
            installAction = "Instalar"
            githubRepoTitle = "Repositorio GitHub"
            githubRepoSubtitle = "Código fuente e incidencias"
            versionBuildFmt = "Versión %s · Compilación %d"
            onboardingContinue = "Continuar"
            onboardingStart = "Empezar"
            statsTitle = "Estadísticas"
            statsSubtitle = "Historial local y resultados"
            homeReadySubtitle = "%s,\nlisto para jugar."
            homeFirstGame = "Juega tu primera partida local."
            homeGamesPlayedFmt = "%d partidas jugadas. Tu mesa está lista."
            homeReadyBadge = "LISTO PARA JUGAR"
            homeNextTable = "Tu próxima mesa te espera"
            homeTableDesc = "Mesa privada con bots. Empieza ya o ajusta las reglas."
            playersFmt = "%d jugadores"
            cardsFmt = "%d cartas"
            standardDeck = "Baraja estándar"
            modeClassic = "Clásico"
            modeTransfer = "Pasar"
            modeStandard = "Estándar"
            modeNoTrump = "Sin triunfo"
            dealingCards = "Repartiendo cartas…"
            leaveMatchTitle = "¿Salir de la partida?"
            leaveMatchBody = "La partida actual se cerrará sin guardarse en estadísticas."
            leaveMatchConfirm = "Salir"
            leaveMatchDismiss = "Seguir jugando"
            roundFmt = "Ronda %d"
            noTrump = "Sin triunfo"
            tableReady = "La mesa está lista"
            tableReadyHint = "Elige una carta de tu mano para empezar."
            defendTable = "DEFIENDE LA MESA"
            throwInWindow = "AÑADIR CARTAS"
            yourAttack = "TU ATAQUE"
            chooseDefend = "Elige una carta para defender"
            defendSelected = "Defender con carta"
            transferNext = "Pasar al siguiente"
            takeTable = "Tomar la mesa"
            chooseAttack = "Elige una carta para atacar"
            playAttack = "Atacar"
            chooseMatching = "Elige una carta igual"
            throwInSelected = "Añadir carta"
            passThrowIn = "Pasar"
            clearTable = "Limpiar mesa"
            yourHand = "TU MANO"
            yourHandWaiting = "TU MANO · ESPERANDO"
            tapCardHint = "Toca una carta para seleccionarla"
            selectedSuffix = "seleccionada"
            sortSuit = "Palo"
            sortRank = "Valor"
            matchComplete = "Partida terminada"
            backToPlay = "Volver"
            useDefaultColors = "Colores pred."
            useDefaultColorsSubtitle = "Colores dinámicos del fondo (Android 12+)"
            navLeaderboard = "Ranking"
            leaderboardTitle = "Clasificación"
            leaderboardSubtitle = "Tus rangos, victorias y rachas"
            leaderboardNoData = "Juega una partida para ver tu ranking."
            leaderboardBestStreak = "Mejor racha"
            leaderboardWins = "Victorias"
            leaderboardWinRate = "% vic."
            leaderboardByGame = "POR JUEGO"
            submitScoreTitle = "Enviar puntuación"
            submitScoreDesc = "Comparte tus estadísticas en la clasificación global de GitHub."
            submitScoreAction = "Enviar al ranking"
            nicknameLabel = "Apodo"
            globalPlayersLabel = "JUGADORES GLOBALES"
            leaderboardOffline = "No se pudo cargar. Toca actualizar."
            trumpLabel = "Triunfo"
            deckLabel = "Mazo"
            deckFmt = "Mazo (%d)"
            swipeToBrowseFmt = "%d cartas · desliza"
            roleAttack = "Ataque"
            roleDefend = "Defensa"
            durakDrawResult = "Todos se quedaron sin cartas."
            durakYouLost = "Eres el Durak de esta ronda."
            durakOtherLostFmt = "%s es el Durak."
            durakVictory = "¡Victoria!"
            durakDefeat = "Derrota"
            durakDrawTitle = "Empate"
            reviewStepSummary = "Resumen"
            reviewStepMoves = "Revisión"
            reviewAccuracyLabel = "Precisión"
            reviewGoodMoves = "Acertados"
            reviewRiskyMoves = "Arriesgados"
            reviewTotalMoves = "Jugadas"
            reviewNextAction = "Siguiente"
            reviewCoachTitle = "Coach IA"
            reviewCoachSubtitle = "Evalúa jugadas acertadas y arriesgadas en Durak"
            reviewCoachDisabled = "El Coach IA está desactivado en Ajustes."
            reviewNoMoves = "No hay jugadas registradas."
            coachTransfer = "Buen traspaso de presión"
            coachTrumpEarly = "Triunfo temprano — guarda los altos"
            coachSolidAttack = "Ataque sólido manteniendo ritmo"
            coachCleanDefense = "Defensa limpia sin triunfo"
            coachTrumpSave = "Triunfo usado para defender"
            coachTakeTable = "Tomó cartas para conservar tempo"
            coachTagGood = "Bien"
            coachTagOkay = "Normal"
            coachTagRisky = "Riesgo"
            turnFmt = "Turno de %s"
            yourTurnLabel = "Tu turno"
            thinkingFmt = "%s pensando…"
            handOfFmt = "MANO DE %s"
            yourHandUpper = "TU MANO"
            discardLabel = "Descarte"
            activeSuitLabel = "Palo activo"
            tapDeckToDraw = "Toca el mazo para robar"
            drawAction = "Robar"
            drawPenaltyFmt = "Robar %d"
            drawPenaltySubFmt = "Penalización +%d"
            passAction = "Pasar"
            dealerTurn = "Turno del crupier"
            dealerLabel = "CRUPIER"
            dealerPlays = "Juega crupier"
            hitAction = "Pedir"
            standAction = "Plantarse"
            pondFmt = "Mazo %d"
            askFmt = "Pedir %2\$s a %1\$s"
            solitaireWonFmt = "¡Completaste las 4 bases en %d jugadas!"
            suitSpades = "Picas"
            suitHearts = "Corazones"
            suitDiamonds = "Diamantes"
            suitClubs = "Tréboles"
            drewCardFmt = "%s robó carta"
            passedFmt = "%s pasó"
            playedFmt = "%1\$s jugó %2\$s"
            choseSuitFmt = "%1\$s eligió %2\$s"
            lbProfileTitle = "Perfil del jugador"
            lbProfileSubtitle = "Guarda apodo y PIN (Google próximamente)"
            lbProfileSavedFmt = "Perfil: %s · Listo"
            lbPasswordLabel = "Contraseña / PIN"
            lbSaveProfile = "Guardar perfil"
            lbChangeProfile = "Editar perfil"
            lbGoogleComingSoon = "El acceso con Google llegará próximamente."
            lbGithubSubmitTitle = "¿Publicar en el ranking de GitHub?"
            lbGithubSubmitExplainer = "El ranking funciona en GitHub. Continuar abrirá un envío listo para pulsar enviar."
            lbContinueToGithub = "Ir a GitHub"
            lbSyncQueued = "Guardado localmente."
            coachRatingLabel = "Valoración"
            coachRankGrandmaster = "Gran Maestro"
            coachRankMaster = "Maestro"
            coachRankStrategist = "Estratega"
            coachRankTactician = "Táctico"
            coachRankNovice = "Novato"
            aiPackTitle = "Paquete Coach IA (GitHub)"
            aiPackNotInstalled = "No descargado · ahorra espacio"
            aiPackInstalledFmt = "Instalado v%1\$s (%2\$d KB) · En el móvil"
            aiPackDownload = "Descargar"
            aiPackDownloading = "Descargando…"
            aiPackDelete = "Eliminar"
            aiPackLowStorage = "Poco espacio libre para el paquete IA."
            aiPackLowRam = "Poca RAM — descarga opcional."
            aiPackError = "No se pudo descargar el paquete IA."
            aiPackDownloadHint = "Descarga el paquete opcional de Coach IA en Ajustes."
            lbGateTitle = "Inicia sesión en el ranking"
            lbGateSubtitle = "Inicia sesión o regístrate para ver el ranking global."
            lbSignIn = "Iniciar sesión"
            lbRegister = "Registrarse"
            lbSignOut = "Salir"
            lbAuthWrongCreds = "Apodo o PIN incorrecto."
            lbAuthNickEmpty = "Introduce un apodo (mín. 2 caracteres)."
            lbAuthPinShort = "El PIN debe tener al menos 4 caracteres."
            lbSyncNow = "Sincronizar"
            lbSyncSentNote = "Listo en la app."
            lbAboutGithubNote = "El ranking y el paquete IA usan GitHub."
            navLearnAi = "IA"
            learnAiTitle = "Aprende con IA"
            learnAiNoModel = "Modo protocolo · importa Gemma 3 1B (.task)"
            learnAiModelReadyFmt = "Gemma 3 1B lista (%d MB) · local"
            learnAiWelcome = "Juega una partida de Durak o pregunta estrategia."
            learnAiSetupTitle = "Conecta Gemma 3 1B local (~554 MB)"
            learnAiSetupDesc = "Descarga gemma3-1b-it-int4.task de Hugging Face e impórtalo aquí."
            learnAiImportBtn = "Importar .task"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Modelo importado (%d MB)."
            learnAiImportFailed = "No se pudo importar el modelo."
            learnAiInputHint = "Pregunta sobre tu jugada…"
            learnAiNoMatchYet = "Juega una partida de Durak primero."
            learnAiQuickLast = "Última partida"
            learnAiQuickMistake = "Error principal"
            learnAiQuickTrump = "Cuándo usar triunfo"
            learnAiQuickOpening = "Mejor apertura"
            askAiAction = "Preguntar IA"
            trainingModeLabel = "Entreno"
            trainingAttackLowFmt = "Mejor jugada: abre con %s (ahorra triunfos)."
            trainingAttackWarnTrump = "Cuidado: triunfo temprano — prueba otro palo."
            trainingDefendCleanFmt = "Buena defensa: cubre con %s sin triunfo."
            trainingDefendTrumpFmt = "Solo vale triunfo %s — o recoge."
            trainingDefendTake = "Ninguna carta supera el ataque — recoge."
            trainingTransferTipFmt = "¡Buen traspaso! %s pasa la presión."
            trainingSelectedSmart = "Buena elección — ahorras triunfos."
            trainingSelectedRisky = "Arriesgado — triunfo temprano."
            coachTopTipTitle = "Consejo para mejorar"
            warBattlefield = "Campo"
            warRevealBattle = "Revelar batalla"
            solitaireMovesFmt = "Jugadas %1\$d · %2\$d/52"
            solitaireWaste = "Descarte"
            solitaireUndo = "Deshacer"
            solitaireNewDeal = "Nueva mano"
            lastCardChooseSuit8 = "Elige palo para el 8"
            lastCardNew = "Nueva"
            hubBuildTable = "Prepara tu mesa"
            hubOnDeviceHint = "Todo queda en este dispositivo."
            hubStartMatch = "Iniciar partida"
            dailyTitle = "Reto diario"
            dailyDone = "Listo"
            dailyPlay2 = "Juega 2 partidas hoy"
            dailyWinDurak = "Gana 1 partida de Durak hoy"
            dailyTryNew = "Gana 1 partida de cualquier juego hoy"
            achievementsTitle = "Logros"
            achFirstWin = "Primera victoria"
            achFirstWinDesc = "Gana tu primera partida"
            achStreak3 = "Racha caliente"
            achStreak3Desc = "3 victorias seguidas"
            achStreak5 = "Imparable"
            achStreak5Desc = "5 victorias seguidas"
            achGames10 = "Jugador habitual"
            achGames10Desc = "Completa 10 partidas"
            achWins25 = "Maestro de cartas"
            achWins25Desc = "Gana 25 partidas"
            achAllRounder = "Polivalente"
            achAllRounderDesc = "Juega 3 juegos distintos"
            questsTitle = "Misiones y XP"
            questsFilterAll = "Todas"
            questsFilterDaily = "Diarias"
            questsFilterWeekly = "Semanales"
            questsFilterCareer = "Carrera"
            levelFmt = "Nivel %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d comp."
            qDailyPlay2 = "Mesa doble"
            qDailyPlay2Desc = "Juega 2 partidas hoy"
            qDailyWin1 = "Victoria diaria"
            qDailyWin1Desc = "Gana 1 partida hoy"
            qDailyDurak = "Práctica de Durak"
            qDailyDurakDesc = "Juega 1 partida de Durak hoy"
            qDailyOther = "Varía"
            qDailyOtherDesc = "Juega hoy a cualquier juego excepto Durak"
            qDailyTough = "Gran reto"
            qDailyToughDesc = "Gana hoy contra bots medios o difíciles"
            qWeekPlay5 = "Jugador habitual"
            qWeekPlay5Desc = "Juega 5 partidas esta semana"
            qWeekWin3 = "Gran semana"
            qWeekWin3Desc = "Gana 3 partidas esta semana"
            qWeekVariety2 = "Variedad"
            qWeekVariety2Desc = "Juega a 2 juegos distintos esta semana"
            qWeekDurak2 = "Campeón Durak"
            qWeekDurak2Desc = "Gana 2 partidas de Durak esta semana"
            qWeekRounds10 = "Maratón"
            qWeekRounds10Desc = "Completa 10 rondas esta semana"
            qWeekMulti2 = "Mesa llena"
            qWeekMulti2Desc = "Juega 2 partidas contra 2+ bots"
            qCareerGames5 = "Calentamiento"
            qCareerGames5Desc = "Juega 5 partidas en total"
            qCareerGames25 = "Veterano"
            qCareerGames25Desc = "Juega 25 partidas en total"
            qCareerWins10 = "Tiburón"
            qCareerWins10Desc = "Gana 10 partidas en total"
            qCareerExplorer5 = "Explorador"
            qCareerExplorer5Desc = "Juega a 5 juegos distintos"
            qCareerHard1 = "Caza-bots"
            qCareerHard1Desc = "Vence a bots difíciles al menos una vez"
            qCareerRounds30 = "Constancia"
            qCareerRounds30Desc = "Completa 30 rondas en total"
            autoFoundationAction = "Auto"
            freeCellWinMsg = "¡Victoria! Las 52 cartas colocadas."
            spiderRunsLabel = "Series"
            spiderDealRow = "Repartir 10"
            spiderWinMsg = "¡Victoria! Las 8 series de Spider completas."
            onlineRoomBtn = "Online"
            onlineRoomTitle = "Sala online"
            onlineRoomDesc = "Crea una sala o únete con código e IP:Port (Wi-Fi / hotspot / Internet)."
            onlineHostBtn = "Crear sala"
            onlineJoinBtn = "Unirse"
            onlineLeaveBtn = "Salir de sala"
            onlineCodeLabel = "Código de sala"
            onlineEndpointLabel = "IP:Port host"
            onlineSyncedFmt = "Movs. sincr.: %d"
            debertzTakeTrump = "Tomar triunfo"
            debertzPassTrump = "Pasar"
            debertzNextRound = "Siguiente ronda"
            thousandBid100 = "Apostar 100"
            thousandBid110 = "Apostar 110"
            thousandBid120 = "Apostar 120"
            gameLabel = "Juego"
            typeLabel = "Modo"
            playersLabel = "Jugadores"
            playersCountFmt = "%d jugadores"
            botDifficultyLabel = "Dificultad bots"
            winnerGameFmt = "¡%1\$s gana %2\$s!"
            winnerBooksFmt = "¡%1\$s gana con %2\$d libros!"
            winnerLowestFmt = "¡%1\$s gana con menos puntos!"
            tieBetweenFmt = "Empate entre %s."
            selectRankAndPlayer = "Elige rango y jugador"
            blackjackPush = "Empate"
            selectedLabel = "Seleccionado"
            onboardingWelcomeTitle = "Tu mesa\nestá lista."
            onboardingWelcomeSubtitle = "Durak, Corazones, Picas, Blackjack y más — sin conexión y con Material 3 Expressive."
            onboardingPillGames = "9 juegos"
            onboardingPillBots = "Bots listos"
            onboardingPillColors = "Tus colores"
            onboardingLanguageTitle = "Elige tu idioma"
            onboardingLanguageSubtitle = "Puedes cambiarlo cuando quieras en Ajustes."
            onboardingCustomizeTitle = "Hazlo tuyo"
            onboardingCustomizeSubtitle = "El tema y los colores se configuran por separado."
            onboardingStartPlaying = "Empezar a jugar"
            onboardingBack = "Atrás"
            statsKicker = "TU ACTIVIDAD"
            statsAllGames = "Todos los juegos"
            statsFirstMatchHint = "Tu primera partida inicia el registro."
            statsAllInOneHint = "Todas tus partidas juntas."
            statsWinRate = "Victorias %"
            statsOfFmt = "%1\$d de %2\$d"
            statsGames = "Partidas"
            statsWins = "Victorias"
            statsDurakLosses = "Derrotas"
            statsStreak = "Racha"
            statsBestStreak = "Mejor"
            statsByGame = "Por juego"
            statsRecentMatches = "Partidas recientes"
            statsNoMatchesTitle = "Sin partidas aún"
            statsNoMatchesSubtitle = "Juega una partida y tus resultados aparecerán aquí."
            statsResultWin = "VICTORIA"
            statsResultDraw = "EMPATE"
            statsResultLoss = "DERROTA"
            statsBotSingular = "bot"
            statsBotPlural = "bots"
            statsRoundsLabel = "rondas"
            sessionYou = "Tú"
            sessionBotPrefix = "Bot"
            sessionCardsFmt = "%d cartas"
            sessionMatchComplete = "Partida completada"
            sessionPlayAgain = "Jugar otra vez"
            sessionLibrary = "Biblioteca"
            sessionBackToLibrary = "Volver a la biblioteca"
            sessionChooseSuit = "Elige un palo"
            sessionLeaveMatch = "Salir de la partida"
            mpTitle = "Multijugador local"
            mpSubtitle = "Wi-Fi Direct, Bluetooth o Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Crear sala"
            mpJoinRoom = "Unirse"
            mpRoomCode = "Código de sala"
            mpDisconnect = "Desconectar"
            mpPairedDevices = "Dispositivos vinculados"
            mpNoDevices = "No hay dispositivos vinculados."
        }

        val FR = build(EN) {
            navPlay = "Jouer"
            navStats = "Stats"
            navSettings = "Paramètres"
            settingsTitle = "Paramètres"
            settingsSubtitle = "Apparence, général, sauvegarde et à propos"
            sectionCustomization = "APPARENCE"
            designTitle = "Design"
            vibrationTitle = "Vibration"
            vibrationOff = "Non"
            vibrationLight = "Léger"
            vibrationMed = "Moyen"
            vibrationStrong = "Fort"
            animationsTitle = "Animations"
            animFast = "Rapide"
            animNormal = "Normal"
            animSlow = "Lent"
            sectionGeneral = "GÉNÉRAL"
            soundEffectsTitle = "Effets sonores"
            soundEffectsSubtitle = "Sons de distribution et de fin de manche"
            languageTitle = "Langue"
            languageSubtitle = "Choisir la langue de l'application"
            languageSystem = "Système"
            sectionDataBackup = "DONNÉES ET SAUVEGARDE"
            exportBackupTitle = "Exporter"
            exportBackupSubtitle = "Enregistrer dans un fichier .cghbackup"
            restoreBackupTitle = "Restaurer"
            restoreBackupSubtitle = "Charger depuis un fichier .cghbackup"
            clearHistoryTitle = "Effacer l'historique"
            clearHistorySubtitle = "Supprimer toutes les parties enregistrées"
            clearHistoryDialogTitle = "Effacer l'historique ?"
            clearHistoryDialogBody = "Toutes les parties enregistrées seront supprimées."
            clearAction = "Effacer"
            cancelAction = "Annuler"
            backupSaved = "Sauvegarde effectuée (.cghbackup)"
            backupRestoredFmt = "%d paramètres restaurés"
            historyCleared = "Historique effacé"
            exportFailed = "Échec de l'export"
            restoreFailed = "Échec de la restauration"
            sectionApp = "APPLICATION"
            aboutTitle = "À propos"
            aboutSubtitleFmt = "Version %s · Mises à jour et code"
            themeModeLabel = "MODE DU THÈME"
            themeSystem = "Système"
            themeLight = "Clair"
            themeDark = "Sombre"
            amoledTitle = "Noir AMOLED"
            amoledSubtitle = "Fond #000000 pur en mode sombre"
            colorsLabel = "COULEURS"
            defaultColorsChip = "Défaut"
            customColorsTitle = "Couleurs perso"
            customColorsActive = "Palette active · Toucher pour modifier"
            customColorsHint = "Choisir des couleurs avec les curseurs"
            backToPresets = "Retour aux palettes"
            applyCustomPalette = "Appliquer la palette"
            rolePrimary = "Primaire"
            roleSecondary = "Second."
            roleTertiary = "Tertiaire"
            hueLabel = "Teinte"
            saturationLabel = "Saturation"
            brightnessLabel = "Luminosité"
            addLabel = "Ajouter"
            deleteLabel = "Supprimer"
            typographyNavLabel = "POLICE ET NAVIGATION"
            defaultFontTitle = "Police par défaut"
            defaultFontSubtitle = "Désactivé utilise M3 Expressive"
            compactBarTitle = "Barre compacte"
            compactBarSubtitle = "Masquer les libellés en bas"
            updatesSourceLabel = "MISES À JOUR ET CODE"
            checkUpdatesTitle = "Vérifier les mises à jour"
            checkUpdatesIdle = "Rechercher une nouvelle version"
            checkUpdatesChecking = "Recherche…"
            checkUpdatesUpToDateFmt = "À jour (%s)"
            checkUpdatesAvailableFmt = "Version %s disponible"
            checkUpdatesReadyFmt = "Version %s prête à installer"
            downloadingFmt = "Téléchargement %s…"
            updateAction = "Mettre à jour"
            installAction = "Installer"
            githubRepoTitle = "Dépôt GitHub"
            githubRepoSubtitle = "Code source et bugs"
            versionBuildFmt = "Version %s · Build %d"
            onboardingContinue = "Continuer"
            onboardingStart = "Jouer"
            statsTitle = "Statistiques"
            statsSubtitle = "Historique local et résultats"
            homeReadySubtitle = "%s,\nprêt quand vous voulez."
            homeFirstGame = "Jouez votre première partie locale."
            homeGamesPlayedFmt = "%d parties jouées. Votre table est prête."
            homeReadyBadge = "PRÊT À JOUER"
            homeNextTable = "Votre prochaine table attend"
            homeTableDesc = "Table privée avec bots. Lancez ou réglez les règles."
            playersFmt = "%d joueurs"
            cardsFmt = "%d cartes"
            standardDeck = "Jeu standard"
            modeClassic = "Classique"
            modeTransfer = "Transfert"
            modeStandard = "Standard"
            modeNoTrump = "Sans atout"
            dealingCards = "Distribution…"
            leaveMatchTitle = "Quitter la partie ?"
            leaveMatchBody = "La partie en cours sera fermée sans être sauvegardée."
            leaveMatchConfirm = "Quitter"
            leaveMatchDismiss = "Continuer"
            roundFmt = "Manche %d"
            noTrump = "Sans atout"
            tableReady = "La table est prête"
            tableReadyHint = "Choisissez une carte pour commencer."
            defendTable = "DÉFENDEZ LA TABLE"
            throwInWindow = "AJOUTER DES CARTES"
            yourAttack = "VOTRE ATTAQUE"
            chooseDefend = "Choisir une carte pour défendre"
            defendSelected = "Défendre"
            transferNext = "Transférer"
            takeTable = "Prendre les cartes"
            chooseAttack = "Choisir une carte pour attaquer"
            playAttack = "Attaquer"
            chooseMatching = "Choisir une carte égale"
            throwInSelected = "Ajouter la carte"
            passThrowIn = "Passer"
            clearTable = "Vider la table"
            yourHand = "VOTRE MAIN"
            yourHandWaiting = "VOTRE MAIN · ATTENTE"
            tapCardHint = "Touchez une carte pour la choisir"
            selectedSuffix = "sélectionnée"
            sortSuit = "Couleur"
            sortRank = "Valeur"
            matchComplete = "Partie terminée"
            backToPlay = "Retour"
            useDefaultColors = "Couleurs par défaut"
            useDefaultColorsSubtitle = "Couleurs dynamiques du fond (Android 12+)"
            navLeaderboard = "Classement"
            leaderboardTitle = "Classement"
            leaderboardSubtitle = "Vos rangs, victoires et séries"
            leaderboardNoData = "Jouez une partie pour voir le classement."
            leaderboardBestStreak = "Meill. série"
            leaderboardWins = "Victoires"
            leaderboardWinRate = "Taux"
            leaderboardByGame = "PAR JEU"
            submitScoreTitle = "Envoyer le score"
            submitScoreDesc = "Partagez vos statistiques dans le classement GitHub."
            submitScoreAction = "Envoyer au classement"
            nicknameLabel = "Pseudo"
            globalPlayersLabel = "JOUEURS GLOBAUX"
            leaderboardOffline = "Impossible de charger. Actualisez."
            trumpLabel = "Atout"
            deckLabel = "Pioche"
            deckFmt = "Pioche (%d)"
            swipeToBrowseFmt = "%d cartes · glisser"
            roleAttack = "Attaque"
            roleDefend = "Défense"
            durakDrawResult = "Tout le monde a fini ses cartes."
            durakYouLost = "Tu es le Durak de cette manche."
            durakOtherLostFmt = "%s est le Durak."
            durakVictory = "Victoire !"
            durakDefeat = "Défaite"
            durakDrawTitle = "Égalité"
            reviewStepSummary = "Résumé"
            reviewStepMoves = "Analyse"
            reviewAccuracyLabel = "Précision"
            reviewGoodMoves = "Malins"
            reviewRiskyMoves = "Risqués"
            reviewTotalMoves = "Coups"
            reviewNextAction = "Suivant"
            reviewCoachTitle = "Coach IA"
            reviewCoachSubtitle = "Évalue les coups malins et risqués au Durak"
            reviewCoachDisabled = "Le Coach IA est désactivé dans les Paramètres."
            reviewNoMoves = "Aucun coup enregistré."
            coachTransfer = "Bon transfert de pression"
            coachTrumpEarly = "Atout tôt — garde les forts pour la fin"
            coachSolidAttack = "Attaque solide"
            coachCleanDefense = "Défense propre sans atout"
            coachTrumpSave = "Atout utilisé en défense"
            coachTakeTable = "Cartes prises pour garder le tempo"
            coachTagGood = "Bien"
            coachTagOkay = "OK"
            coachTagRisky = "Risqué"
            turnFmt = "Tour de %s"
            yourTurnLabel = "À toi"
            thinkingFmt = "%s réfléchit…"
            handOfFmt = "MAIN : %s"
            yourHandUpper = "TA MAIN"
            discardLabel = "Défausse"
            activeSuitLabel = "Couleur active"
            tapDeckToDraw = "Touche la pioche pour tirer"
            drawAction = "Piocher"
            drawPenaltyFmt = "Piocher %d"
            drawPenaltySubFmt = "Pénalité +%d"
            passAction = "Passer"
            dealerTurn = "Tour du croupier"
            dealerLabel = "CROUPIER"
            dealerPlays = "Tour croupier"
            hitAction = "Tirer"
            standAction = "Rester"
            pondFmt = "Pioche %d"
            askFmt = "Demander %2\$s à %1\$s"
            solitaireWonFmt = "Les 4 piles finies en %d coups !"
            suitSpades = "Pique"
            suitHearts = "Cœur"
            suitDiamonds = "Carreau"
            suitClubs = "Trèfle"
            drewCardFmt = "%s a pioché"
            passedFmt = "%s a passé"
            playedFmt = "%1\$s a joué %2\$s"
            choseSuitFmt = "%1\$s a choisi %2\$s"
            lbProfileTitle = "Profil joueur"
            lbProfileSubtitle = "Pseudo et PIN (connexion Google bientôt)"
            lbProfileSavedFmt = "Profil : %s · Prêt"
            lbPasswordLabel = "Mot de passe / PIN"
            lbSaveProfile = "Enregistrer"
            lbChangeProfile = "Modifier"
            lbGoogleComingSoon = "La connexion Google arrivera dans une future mise à jour."
            lbGithubSubmitTitle = "Publier sur GitHub ?"
            lbGithubSubmitExplainer = "Le classement utilise GitHub. Continuer ouvrira un ticket prérempli à valider."
            lbContinueToGithub = "Ouvrir GitHub"
            lbSyncQueued = "Mis à jour localement."
            coachRatingLabel = "Note de jeu"
            coachRankGrandmaster = "Grand maître"
            coachRankMaster = "Maître"
            coachRankStrategist = "Stratège"
            coachRankTactician = "Tacticien"
            coachRankNovice = "Débutant"
            aiPackTitle = "Pack Coach IA (GitHub)"
            aiPackNotInstalled = "Non téléchargé · économise l'espace"
            aiPackInstalledFmt = "Installé v%1\$s (%2\$d Ko) · Local"
            aiPackDownload = "Télécharger"
            aiPackDownloading = "Téléchargement…"
            aiPackDelete = "Supprimer"
            aiPackLowStorage = "Espace insuffisant pour le pack IA."
            aiPackLowRam = "Peu de RAM — optionnel."
            aiPackError = "Échec du téléchargement."
            aiPackDownloadHint = "Téléchargez le pack Coach IA dans les Paramètres."
            lbGateTitle = "Connexion au classement"
            lbGateSubtitle = "Connectez-vous ou inscrivez-vous pour voir le classement."
            lbSignIn = "Se connecter"
            lbRegister = "S'inscrire"
            lbSignOut = "Déconnexion"
            lbAuthWrongCreds = "Pseudo ou PIN incorrect."
            lbAuthNickEmpty = "Au moins 2 caractères requis."
            lbAuthPinShort = "Le PIN doit faire 4 caractères min."
            lbSyncNow = "Synchroniser"
            lbSyncSentNote = "Prêt dans l'application."
            lbAboutGithubNote = "Classement et pack IA hébergés sur GitHub."
            navLearnAi = "IA"
            learnAiTitle = "Apprendre avec l'IA"
            learnAiNoModel = "Mode protocole · importer Gemma 3 1B (.task)"
            learnAiModelReadyFmt = "Gemma 3 1B prête (%d Mo) · local"
            learnAiWelcome = "Joue une partie de Durak ou pose une question."
            learnAiSetupTitle = "Connecter Gemma 3 1B local (~554 Mo)"
            learnAiSetupDesc = "Télécharge gemma3-1b-it-int4.task depuis Hugging Face et importe-le ici."
            learnAiImportBtn = "Importer .task"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Modèle importé (%d Mo)."
            learnAiImportFailed = "Échec de l'importation."
            learnAiInputHint = "Question sur ton coup…"
            learnAiNoMatchYet = "Joue d'abord une partie de Durak."
            learnAiQuickLast = "Dernière partie"
            learnAiQuickMistake = "Erreur principale"
            learnAiQuickTrump = "Quand jouer atout"
            learnAiQuickOpening = "Meilleure ouverture"
            askAiAction = "Demander IA"
            trainingModeLabel = "Entraînement"
            trainingAttackLowFmt = "Meilleur coup : ouvre avec %s."
            trainingAttackWarnTrump = "Attention : atout joué tôt."
            trainingDefendCleanFmt = "Bonne défense : bats avec %s sans atout."
            trainingDefendTrumpFmt = "Seul l'atout %s passe — sinon prends."
            trainingDefendTake = "Aucune carte ne bat — il faut prendre."
            trainingTransferTipFmt = "Bon transfert ! %s passe la pression."
            trainingSelectedSmart = "Bon choix — économise les atouts."
            trainingSelectedRisky = "Risqué — atout tôt."
            coachTopTipTitle = "Conseil d'amélioration"
            warBattlefield = "Champ"
            warRevealBattle = "Révéler"
            solitaireMovesFmt = "Coups %1\$d · %2\$d/52"
            solitaireWaste = "Défausse"
            solitaireUndo = "Annuler"
            solitaireNewDeal = "Nouvelle donne"
            lastCardChooseSuit8 = "Couleur pour le 8"
            lastCardNew = "Nouvelle"
            hubBuildTable = "Configure ta table"
            hubOnDeviceHint = "Tout reste sur cet appareil."
            hubStartMatch = "Lancer la partie"
            dailyTitle = "Défi du jour"
            dailyDone = "Fait"
            dailyPlay2 = "Joue 2 parties aujourd'hui"
            dailyWinDurak = "Gagne 1 partie de Durak aujourd'hui"
            dailyTryNew = "Gagne 1 partie aujourd'hui"
            achievementsTitle = "Succès"
            achFirstWin = "Première victoire"
            achFirstWinDesc = "Gagne ta première partie"
            achStreak3 = "Main chaude"
            achStreak3Desc = "3 victoires de suite"
            achStreak5 = "Inarrêtable"
            achStreak5Desc = "5 victoires de suite"
            achGames10 = "Habitué"
            achGames10Desc = "Termine 10 parties"
            achWins25 = "Maître des cartes"
            achWins25Desc = "Gagne 25 parties"
            achAllRounder = "Polyvalent"
            achAllRounderDesc = "Joue à 3 jeux différents"
            questsTitle = "Quêtes et XP"
            questsFilterAll = "Toutes"
            questsFilterDaily = "Jour"
            questsFilterWeekly = "Semaine"
            questsFilterCareer = "Carrière"
            levelFmt = "Niveau %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d faits"
            qDailyPlay2 = "Double table"
            qDailyPlay2Desc = "Joue 2 parties aujourd'hui"
            qDailyWin1 = "Victoire du jour"
            qDailyWin1Desc = "Gagne 1 partie aujourd'hui"
            qDailyDurak = "Session Durak"
            qDailyDurakDesc = "Joue 1 partie de Durak aujourd'hui"
            qDailyOther = "Change d'air"
            qDailyOtherDesc = "Joue à un autre jeu que Durak aujourd'hui"
            qDailyTough = "Défi relevé"
            qDailyToughDesc = "Bats des bots moyens ou difficiles aujourd'hui"
            qWeekPlay5 = "Habitué"
            qWeekPlay5Desc = "Joue 5 parties cette semaine"
            qWeekWin3 = "Belle semaine"
            qWeekWin3Desc = "Gagne 3 parties cette semaine"
            qWeekVariety2 = "Variété"
            qWeekVariety2Desc = "Joue à 2 jeux différents cette semaine"
            qWeekDurak2 = "Champion Durak"
            qWeekDurak2Desc = "Gagne 2 parties de Durak cette semaine"
            qWeekRounds10 = "Marathon"
            qWeekRounds10Desc = "Termine 10 manches cette semaine"
            qWeekMulti2 = "Grande table"
            qWeekMulti2Desc = "Joue 2 parties contre 2+ bots"
            qCareerGames5 = "Échauffement"
            qCareerGames5Desc = "Joue 5 parties au total"
            qCareerGames25 = "Vétéran"
            qCareerGames25Desc = "Joue 25 parties au total"
            qCareerWins10 = "Requin des cartes"
            qCareerWins10Desc = "Gagne 10 parties au total"
            qCareerExplorer5 = "Explorateur"
            qCareerExplorer5Desc = "Joue à 5 jeux différents"
            qCareerHard1 = "Tueur de bots"
            qCareerHard1Desc = "Bats des bots difficiles au moins une fois"
            qCareerRounds30 = "Endurant"
            qCareerRounds30Desc = "Termine 30 manches au total"
            autoFoundationAction = "Auto"
            freeCellWinMsg = "Victoire ! Les 52 cartes sont placées."
            spiderRunsLabel = "Suites"
            spiderDealRow = "Distribuer 10"
            spiderWinMsg = "Victoire ! Les 8 suites Spider sont complètes."
            onlineRoomBtn = "En ligne"
            onlineRoomTitle = "Salon en ligne"
            onlineRoomDesc = "Crée un salon ou rejoins via code et IP:Port (Wi-Fi / partage / Internet)."
            onlineHostBtn = "Créer"
            onlineJoinBtn = "Rejoindre"
            onlineLeaveBtn = "Quitter"
            onlineCodeLabel = "Code du salon"
            onlineEndpointLabel = "IP:Port hôte"
            onlineSyncedFmt = "Coups synchr. : %d"
            debertzTakeTrump = "Prendre atout"
            debertzPassTrump = "Passer"
            debertzNextRound = "Manche suivante"
            thousandBid100 = "Enchérir 100"
            thousandBid110 = "Enchérir 110"
            thousandBid120 = "Enchérir 120"
            gameLabel = "Jeu"
            typeLabel = "Mode"
            playersLabel = "Joueurs"
            playersCountFmt = "%d joueurs"
            botDifficultyLabel = "Difficulté bots"
            winnerGameFmt = "%1\$s gagne %2\$s !"
            winnerBooksFmt = "%1\$s gagne avec %2\$d livres !"
            winnerLowestFmt = "%1\$s gagne avec le moins de points !"
            tieBetweenFmt = "Égalité : %s."
            selectRankAndPlayer = "Choisis rang et joueur"
            blackjackPush = "Égalité"
            selectedLabel = "Sélectionné"
            onboardingWelcomeTitle = "Votre table\nest prête."
            onboardingWelcomeSubtitle = "Durak, Cœurs, Piques, Blackjack et plus — hors ligne et en Material 3 Expressive."
            onboardingPillGames = "9 jeux"
            onboardingPillBots = "Bots malins"
            onboardingPillColors = "Vos couleurs"
            onboardingLanguageTitle = "Choisir la langue"
            onboardingLanguageSubtitle = "Modifiable à tout moment dans les Paramètres."
            onboardingCustomizeTitle = "À votre image"
            onboardingCustomizeSubtitle = "Le thème et les couleurs restent séparés."
            onboardingStartPlaying = "Commencer à jouer"
            onboardingBack = "Retour"
            statsKicker = "VOTRE ACTIVITÉ"
            statsAllGames = "Tous les jeux"
            statsFirstMatchHint = "Votre première partie lance le palmarès."
            statsAllInOneHint = "Toutes vos parties réunies."
            statsWinRate = "Victoires %"
            statsOfFmt = "%1\$d sur %2\$d"
            statsGames = "Parties"
            statsWins = "Victoires"
            statsDurakLosses = "Défaites"
            statsStreak = "Série"
            statsBestStreak = "Meilleure"
            statsByGame = "Par jeu"
            statsRecentMatches = "Parties récentes"
            statsNoMatchesTitle = "Aucune partie"
            statsNoMatchesSubtitle = "Jouez une partie pour voir vos résultats ici."
            statsResultWin = "VICTOIRE"
            statsResultDraw = "ÉGALITÉ"
            statsResultLoss = "DÉFAITE"
            statsBotSingular = "bot"
            statsBotPlural = "bots"
            statsRoundsLabel = "manches"
            sessionYou = "Vous"
            sessionBotPrefix = "Bot"
            sessionCardsFmt = "%d cartes"
            sessionMatchComplete = "Partie terminée"
            sessionPlayAgain = "Rejouer"
            sessionLibrary = "Bibliothèque"
            sessionBackToLibrary = "Retour à la bibliothèque"
            sessionChooseSuit = "Choisir une couleur"
            sessionLeaveMatch = "Quitter la partie"
            mpTitle = "Multijoueur local"
            mpSubtitle = "Wi-Fi Direct, Bluetooth ou Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Créer un salon"
            mpJoinRoom = "Rejoindre"
            mpRoomCode = "Code du salon"
            mpDisconnect = "Déconnecter"
            mpPairedDevices = "Appareils associés"
            mpNoDevices = "Aucun appareil associé trouvé."
        }

        val IT = build(EN) {
            navPlay = "Gioca"
            navStats = "Statistiche"
            navSettings = "Impostazioni"
            settingsTitle = "Impostazioni"
            settingsSubtitle = "Aspetto, generali, backup e app"
            sectionCustomization = "ASPETTO"
            designTitle = "Design"
            vibrationTitle = "Vibrazione"
            vibrationOff = "Off"
            vibrationLight = "Legg."
            vibrationMed = "Media"
            vibrationStrong = "Forte"
            animationsTitle = "Animazioni"
            animFast = "Veloce"
            animNormal = "Normale"
            animSlow = "Lenta"
            sectionGeneral = "GENERALE"
            soundEffectsTitle = "Effetti sonori"
            soundEffectsSubtitle = "Suoni di distribuzione e round"
            languageTitle = "Lingua"
            languageSubtitle = "Scegli la lingua dell'app"
            languageSystem = "Sistema"
            sectionDataBackup = "DATI E BACKUP"
            exportBackupTitle = "Esporta backup"
            exportBackupSubtitle = "Salva impostazioni in .cghbackup"
            restoreBackupTitle = "Ripristina backup"
            restoreBackupSubtitle = "Carica impostazioni da .cghbackup"
            clearHistoryTitle = "Cancella cronologia"
            clearHistorySubtitle = "Rimuovi tutte le partite salvate"
            clearHistoryDialogTitle = "Cancellare la cronologia?"
            clearHistoryDialogBody = "Tutti i record delle partite verranno rimossi."
            clearAction = "Cancella"
            cancelAction = "Annulla"
            backupSaved = "Backup salvato (.cghbackup)"
            backupRestoredFmt = "%d impostazioni ripristinate"
            historyCleared = "Cronologia cancellata"
            exportFailed = "Esportazione fallita"
            restoreFailed = "Ripristino fallito"
            sectionApp = "APP"
            aboutTitle = "Informazioni"
            aboutSubtitleFmt = "Versione %s · Aggiornamenti e codice"
            themeModeLabel = "MODALITÀ TEMA"
            themeSystem = "Sistema"
            themeLight = "Chiaro"
            themeDark = "Scuro"
            amoledTitle = "Nero AMOLED"
            amoledSubtitle = "Sfondo #000000 in modalità scura"
            colorsLabel = "COLORI"
            defaultColorsChip = "Default"
            customColorsTitle = "Colori pers."
            customColorsActive = "Palette attiva · Tocca per modificare"
            customColorsHint = "Scegli colori esatti con i cursori"
            backToPresets = "Torna alle palette"
            applyCustomPalette = "Applica palette"
            rolePrimary = "Primario"
            roleSecondary = "Second."
            roleTertiary = "Terziario"
            hueLabel = "Tonalità"
            saturationLabel = "Saturazione"
            brightnessLabel = "Luminosità"
            addLabel = "Aggiungi"
            deleteLabel = "Elimina"
            typographyNavLabel = "CARATTERE E NAVIGAZIONE"
            defaultFontTitle = "Carattere predefinito"
            defaultFontSubtitle = "Disattivato usa M3 Expressive"
            compactBarTitle = "Barra compatta"
            compactBarSubtitle = "Nascondi etichette in basso"
            updatesSourceLabel = "AGGIORNAMENTI E CODICE"
            checkUpdatesTitle = "Cerca aggiornamenti"
            checkUpdatesIdle = "Controlla una nuova versione"
            checkUpdatesChecking = "Ricerca…"
            checkUpdatesUpToDateFmt = "Aggiornato (%s)"
            checkUpdatesAvailableFmt = "Versione %s disponibile"
            checkUpdatesReadyFmt = "Versione %s pronta"
            downloadingFmt = "Download %s…"
            updateAction = "Aggiorna"
            installAction = "Installa"
            githubRepoTitle = "Repository GitHub"
            githubRepoSubtitle = "Codice sorgente e segnalazioni"
            versionBuildFmt = "Versione %s · Build %d"
            onboardingContinue = "Continua"
            onboardingStart = "Inizia"
            statsTitle = "Statistiche"
            statsSubtitle = "Cronologia locale e risultati"
            homeReadySubtitle = "%s,\npronto quando vuoi."
            homeFirstGame = "Gioca la tua prima partita locale."
            homeGamesPlayedFmt = "%d partite giocate. Il tavolo è pronto."
            homeReadyBadge = "PRONTO A GIOCARE"
            homeNextTable = "Il prossimo tavolo ti aspetta"
            homeTableDesc = "Tavolo locale con bot. Inizia o regola le impostazioni."
            playersFmt = "%d giocatori"
            cardsFmt = "%d carte"
            standardDeck = "Mazzo standard"
            modeClassic = "Classico"
            modeTransfer = "Passa"
            modeStandard = "Standard"
            modeNoTrump = "Senza briscola"
            dealingCards = "Distribuzione carte…"
            leaveMatchTitle = "Uscire dalla partita?"
            leaveMatchBody = "La partita verrà chiusa senza essere salvata."
            leaveMatchConfirm = "Esci"
            leaveMatchDismiss = "Continua"
            roundFmt = "Round %d"
            noTrump = "Senza briscola"
            tableReady = "Il tavolo è pronto"
            tableReadyHint = "Scegli una carta dalla tua mano."
            defendTable = "DIFENDI IL TAVOLO"
            throwInWindow = "AGGIUNGI CARTE"
            yourAttack = "IL TUO ATTACCO"
            chooseDefend = "Scegli una carta per difendere"
            defendSelected = "Difendi"
            transferNext = "Passa al prossimo"
            takeTable = "Prendi le carte"
            chooseAttack = "Scegli una carta per attaccare"
            playAttack = "Attacca"
            chooseMatching = "Scegli una carta uguale"
            throwInSelected = "Aggiungi carta"
            passThrowIn = "Passa"
            clearTable = "Svuota tavolo"
            yourHand = "LA TUA MANO"
            yourHandWaiting = "LA TUA MANO · ATTESA"
            tapCardHint = "Tocca una carta per selezionarla"
            selectedSuffix = "selezionata"
            sortSuit = "Seme"
            sortRank = "Valore"
            matchComplete = "Partita finita"
            backToPlay = "Torna"
            useDefaultColors = "Colori predefiniti"
            useDefaultColorsSubtitle = "Colori dinamici dello sfondo (Android 12+)"
            navLeaderboard = "Classifica"
            leaderboardTitle = "Classifica"
            leaderboardSubtitle = "I tuoi ranghi, vittorie e serie"
            leaderboardNoData = "Gioca una partita per vedere la classifica."
            leaderboardBestStreak = "Mig. serie"
            leaderboardWins = "Vittorie"
            leaderboardWinRate = "Tasso"
            leaderboardByGame = "PER GIOCO"
            submitScoreTitle = "Invia punteggio"
            submitScoreDesc = "Condividi le statistiche nella classifica globale GitHub."
            submitScoreAction = "Invia alla classifica"
            nicknameLabel = "Nickname"
            globalPlayersLabel = "GIOCATORI GLOBALI"
            leaderboardOffline = "Impossibile caricare. Aggiorna."
            trumpLabel = "Briscola"
            deckLabel = "Mazzo"
            deckFmt = "Mazzo (%d)"
            swipeToBrowseFmt = "%d carte · scorri"
            roleAttack = "Attacco"
            roleDefend = "Difesa"
            durakDrawResult = "Tutti hanno finito le carte."
            durakYouLost = "Sei il Durak di questo round."
            durakOtherLostFmt = "%s è il Durak."
            durakVictory = "Vittoria!"
            durakDefeat = "Sconfitta"
            durakDrawTitle = "Pareggio"
            reviewStepSummary = "Riepilogo"
            reviewStepMoves = "Analisi mosse"
            reviewAccuracyLabel = "Precisione"
            reviewGoodMoves = "Buone"
            reviewRiskyMoves = "Rischiose"
            reviewTotalMoves = "Mosse"
            reviewNextAction = "Avanti"
            reviewCoachTitle = "Coach IA"
            reviewCoachSubtitle = "Valuta mosse buone e rischiose nel Durak"
            reviewCoachDisabled = "Coach IA disattivato nelle Impostazioni."
            reviewNoMoves = "Nessuna mossa registrata."
            coachTransfer = "Ottimo trasferimento di pressione"
            coachTrumpEarly = "Briscola usata presto"
            coachSolidAttack = "Attacco solido"
            coachCleanDefense = "Difesa pulita senza briscola"
            coachTrumpSave = "Briscola usata per difendere"
            coachTakeTable = "Carte raccolte per mantenere ritmo"
            coachTagGood = "Bene"
            coachTagOkay = "OK"
            coachTagRisky = "Rischio"
            turnFmt = "Turno di %s"
            yourTurnLabel = "Tocca a te"
            thinkingFmt = "%s pensa…"
            handOfFmt = "MANO: %s"
            yourHandUpper = "LA TUA MANO"
            discardLabel = "Scarti"
            activeSuitLabel = "Seme attivo"
            tapDeckToDraw = "Tocca il mazzo per pescare"
            drawAction = "Pesca"
            drawPenaltyFmt = "Pesca %d"
            drawPenaltySubFmt = "Penalità +%d"
            passAction = "Passa"
            dealerTurn = "Turno del banco"
            dealerLabel = "BANCO"
            dealerPlays = "Gioca banco"
            hitAction = "Carta"
            standAction = "Stai"
            pondFmt = "Mazzo %d"
            askFmt = "Chiedi %2\$s a %1\$s"
            solitaireWonFmt = "Tutte e 4 le basi completate in %d mosse!"
            suitSpades = "Picche"
            suitHearts = "Cuori"
            suitDiamonds = "Quadri"
            suitClubs = "Fiori"
            drewCardFmt = "%s ha pescato"
            passedFmt = "%s ha passato"
            playedFmt = "%1\$s ha giocato %2\$s"
            choseSuitFmt = "%1\$s ha scelto %2\$s"
            lbProfileTitle = "Profilo giocatore"
            lbProfileSubtitle = "Nickname e PIN (accesso Google presto)"
            lbProfileSavedFmt = "Profilo: %s · Pronto"
            lbPasswordLabel = "Password / PIN"
            lbSaveProfile = "Salva profilo"
            lbChangeProfile = "Modifica"
            lbGoogleComingSoon = "L'accesso con Google arriverà presto."
            lbGithubSubmitTitle = "Pubblicare nella classifica GitHub?"
            lbGithubSubmitExplainer = "La classifica usa GitHub. Continua aprirà una segnalazione precompilata da inviare."
            lbContinueToGithub = "Apri GitHub"
            lbSyncQueued = "Salvato localmente."
            coachRatingLabel = "Valutazione"
            coachRankGrandmaster = "Gran Maestro"
            coachRankMaster = "Maestro"
            coachRankStrategist = "Stratega"
            coachRankTactician = "Tattico"
            coachRankNovice = "Principiante"
            aiPackTitle = "Pacchetto Coach IA (GitHub)"
            aiPackNotInstalled = "Non scaricato · risparmia spazio"
            aiPackInstalledFmt = "Installato v%1\$s (%2\$d KB) · Locale"
            aiPackDownload = "Scarica"
            aiPackDownloading = "Download…"
            aiPackDelete = "Elimina"
            aiPackLowStorage = "Spazio insufficiente per il pacchetto IA."
            aiPackLowRam = "Poca RAM — download opzionale."
            aiPackError = "Download non riuscito."
            aiPackDownloadHint = "Scarica il pacchetto Coach IA nelle Impostazioni."
            lbGateTitle = "Accedi alla classifica"
            lbGateSubtitle = "Accedi o registrati per vedere la classifica globale."
            lbSignIn = "Accedi"
            lbRegister = "Registrati"
            lbSignOut = "Esci"
            lbAuthWrongCreds = "Nickname o PIN errato."
            lbAuthNickEmpty = "Inserisci almeno 2 caratteri."
            lbAuthPinShort = "Il PIN deve avere almeno 4 caratteri."
            lbSyncNow = "Sincronizza"
            lbSyncSentNote = "Pronto nell'app."
            lbAboutGithubNote = "Classifica e pacchetto IA sono su GitHub."
            navLearnAi = "IA"
            learnAiTitle = "Impara con l'IA"
            learnAiNoModel = "Modalità protocollo · importa Gemma 3 1B (.task)"
            learnAiModelReadyFmt = "Gemma 3 1B pronta (%d MB) · locale"
            learnAiWelcome = "Gioca una partita a Durak o fai una domanda."
            learnAiSetupTitle = "Collega Gemma 3 1B locale (~554 MB)"
            learnAiSetupDesc = "Scarica gemma3-1b-it-int4.task da Hugging Face e importalo qui."
            learnAiImportBtn = "Importa .task"
            learnAiGetModelBtn = "Hugging Face"
            learnAiImportedFmt = "Modello importato (%d MB)."
            learnAiImportFailed = "Importazione fallita."
            learnAiInputHint = "Chiedi della tua mossa…"
            learnAiNoMatchYet = "Gioca prima una partita a Durak."
            learnAiQuickLast = "Ultima partita"
            learnAiQuickMistake = "Errore principale"
            learnAiQuickTrump = "Quando usare briscola"
            learnAiQuickOpening = "Migliore apertura"
            askAiAction = "Chiedi IA"
            trainingModeLabel = "Allenamento"
            trainingAttackLowFmt = "Mossa migliore: apri con %s."
            trainingAttackWarnTrump = "Attenzione: briscola giocata presto."
            trainingDefendCleanFmt = "Buona difesa: batti con %s senza briscola."
            trainingDefendTrumpFmt = "Solo briscola %s — oppure raccogli."
            trainingDefendTake = "Nessuna carta batte — devi raccogliere."
            trainingTransferTipFmt = "Ottimo trasferimento! %s passa la pressione."
            trainingSelectedSmart = "Ottima scelta — risparmi briscole."
            trainingSelectedRisky = "Rischioso — briscola anticipata."
            coachTopTipTitle = "Consiglio per migliorare"
            warBattlefield = "Campo"
            warRevealBattle = "Rivela sfida"
            solitaireMovesFmt = "Mosse %1\$d · %2\$d/52"
            solitaireWaste = "Scarti"
            solitaireUndo = "Annulla"
            solitaireNewDeal = "Nuova mano"
            lastCardChooseSuit8 = "Scegli seme per l'8"
            lastCardNew = "Nuova"
            hubBuildTable = "Prepara il tavolo"
            hubOnDeviceHint = "Tutto resta su questo dispositivo."
            hubStartMatch = "Inizia partita"
            dailyTitle = "Sfida del giorno"
            dailyDone = "Fatto"
            dailyPlay2 = "Gioca 2 partite oggi"
            dailyWinDurak = "Vinci 1 partita a Durak oggi"
            dailyTryNew = "Vinci 1 partita qualsiasi oggi"
            achievementsTitle = "Obiettivi"
            achFirstWin = "Prima vittoria"
            achFirstWinDesc = "Vinci la tua prima partita"
            achStreak3 = "Mano calda"
            achStreak3Desc = "3 vittorie di fila"
            achStreak5 = "Inarrestabile"
            achStreak5Desc = "5 vittorie di fila"
            achGames10 = "Abituale"
            achGames10Desc = "Completa 10 partite"
            achWins25 = "Maestro di carte"
            achWins25Desc = "Vinci 25 partite"
            achAllRounder = "Versatile"
            achAllRounderDesc = "Gioca a 3 giochi diversi"
            questsTitle = "Missioni e XP"
            questsFilterAll = "Tutte"
            questsFilterDaily = "Giorno"
            questsFilterWeekly = "Settimana"
            questsFilterCareer = "Carriera"
            levelFmt = "Livello %d"
            xpProgressFmt = "%d / %d XP"
            questsCompletedFmt = "%d/%d fatte"
            qDailyPlay2 = "Doppio tavolo"
            qDailyPlay2Desc = "Gioca 2 partite oggi"
            qDailyWin1 = "Vittoria del giorno"
            qDailyWin1Desc = "Vinci 1 partita oggi"
            qDailyDurak = "Pratica Durak"
            qDailyDurakDesc = "Gioca 1 partita a Durak oggi"
            qDailyOther = "Cambia gioco"
            qDailyOtherDesc = "Gioca oggi a un gioco diverso da Durak"
            qDailyTough = "Sfida ardua"
            qDailyToughDesc = "Vinci oggi contro bot medi o difficili"
            qWeekPlay5 = "Assiduo"
            qWeekPlay5Desc = "Gioca 5 partite questa settimana"
            qWeekWin3 = "Ottima settimana"
            qWeekWin3Desc = "Vinci 3 partite questa settimana"
            qWeekVariety2 = "Varietà"
            qWeekVariety2Desc = "Gioca a 2 giochi diversi questa settimana"
            qWeekDurak2 = "Campione Durak"
            qWeekDurak2Desc = "Vinci 2 partite a Durak questa settimana"
            qWeekRounds10 = "Maratona"
            qWeekRounds10Desc = "Completa 10 round questa settimana"
            qWeekMulti2 = "Tavolo pieno"
            qWeekMulti2Desc = "Gioca 2 partite contro 2+ bot"
            qCareerGames5 = "Riscaldamento"
            qCareerGames5Desc = "Gioca 5 partite in totale"
            qCareerGames25 = "Veterano"
            qCareerGames25Desc = "Gioca 25 partite in totale"
            qCareerWins10 = "Squalo"
            qCareerWins10Desc = "Vinci 10 partite in totale"
            qCareerExplorer5 = "Esploratore"
            qCareerExplorer5Desc = "Gioca a 5 giochi diversi"
            qCareerHard1 = "Caccia-bot"
            qCareerHard1Desc = "Sconfiggi bot difficili almeno una volta"
            qCareerRounds30 = "Costante"
            qCareerRounds30Desc = "Completa 30 round in totale"
            autoFoundationAction = "Auto"
            freeCellWinMsg = "Vittoria! Tutte le 52 carte sistemate."
            spiderRunsLabel = "Scale"
            spiderDealRow = "Dai 10"
            spiderWinMsg = "Vittoria! Tutte le 8 scale Spider completate."
            onlineRoomBtn = "Online"
            onlineRoomTitle = "Stanza online"
            onlineRoomDesc = "Crea una stanza o entra con codice e IP:Port (Wi-Fi / hotspot / Internet)."
            onlineHostBtn = "Crea"
            onlineJoinBtn = "Entra"
            onlineLeaveBtn = "Esci"
            onlineCodeLabel = "Codice stanza"
            onlineEndpointLabel = "IP:Port host"
            onlineSyncedFmt = "Mosse sincr.: %d"
            debertzTakeTrump = "Prendi briscola"
            debertzPassTrump = "Passo"
            debertzNextRound = "Round successivo"
            thousandBid100 = "Dichiara 100"
            thousandBid110 = "Dichiara 110"
            thousandBid120 = "Dichiara 120"
            gameLabel = "Gioco"
            typeLabel = "Modalità"
            playersLabel = "Giocatori"
            playersCountFmt = "%d giocatori"
            botDifficultyLabel = "Difficoltà bot"
            winnerGameFmt = "%1\$s vince %2\$s!"
            winnerBooksFmt = "%1\$s vince con %2\$d libri!"
            winnerLowestFmt = "%1\$s vince con meno punti!"
            tieBetweenFmt = "Pareggio: %s."
            selectRankAndPlayer = "Scegli rango e giocatore"
            blackjackPush = "Pareggio"
            selectedLabel = "Selezionato"
            onboardingWelcomeTitle = "Il tuo tavolo\nè pronto."
            onboardingWelcomeSubtitle = "Durak, Cuori, Picche, Blackjack e altro — offline e in stile Material 3 Expressive."
            onboardingPillGames = "9 giochi"
            onboardingPillBots = "Bot furbi"
            onboardingPillColors = "I tuoi colori"
            onboardingLanguageTitle = "Scegli lingua"
            onboardingLanguageSubtitle = "Puoi cambiarla quando vuoi nelle Impostazioni."
            onboardingCustomizeTitle = "Personalizzalo"
            onboardingCustomizeSubtitle = "Tema e colori restano separati."
            onboardingStartPlaying = "Inizia a giocare"
            onboardingBack = "Indietro"
            statsKicker = "LA TUA ATTIVITÀ"
            statsAllGames = "Tutti i giochi"
            statsFirstMatchHint = "La tua prima partita avvia il record."
            statsAllInOneHint = "Tutte le tue partite insieme."
            statsWinRate = "Vittorie %"
            statsOfFmt = "%1\$d su %2\$d"
            statsGames = "Partite"
            statsWins = "Vittorie"
            statsDurakLosses = "Sconfitte"
            statsStreak = "Serie"
            statsBestStreak = "Migliore"
            statsByGame = "Per gioco"
            statsRecentMatches = "Partite recenti"
            statsNoMatchesTitle = "Nessuna partita"
            statsNoMatchesSubtitle = "Gioca una partita e i risultati appariranno qui."
            statsResultWin = "VITTORIA"
            statsResultDraw = "PAREGGIO"
            statsResultLoss = "SCONFITTA"
            statsBotSingular = "bot"
            statsBotPlural = "bot"
            statsRoundsLabel = "turni"
            sessionYou = "Tu"
            sessionBotPrefix = "Bot"
            sessionCardsFmt = "%d carte"
            sessionMatchComplete = "Partita terminata"
            sessionPlayAgain = "Gioca ancora"
            sessionLibrary = "Libreria"
            sessionBackToLibrary = "Torna alla libreria"
            sessionChooseSuit = "Scegli un seme"
            sessionLeaveMatch = "Esci dalla partita"
            mpTitle = "Multigiocatore locale"
            mpSubtitle = "Wi-Fi Direct, Bluetooth o Nearby"
            mpWifiDirect = "Wi-Fi Direct"
            mpBluetooth = "Bluetooth"
            mpNearby = "Nearby"
            mpHostRoom = "Crea stanza"
            mpJoinRoom = "Unisciti"
            mpRoomCode = "Codice stanza"
            mpDisconnect = "Disconnetti"
            mpPairedDevices = "Dispositivi associati"
            mpNoDevices = "Nessun dispositivo associato trovato."
        }

        fun forTag(tag: String): AppStrings {
            val resolved = if (tag.isBlank()) Locale.getDefault().language else tag.lowercase()
            return when {
                resolved.startsWith("uk") -> UK
                resolved.startsWith("pl") -> PL
                resolved.startsWith("de") -> DE
                resolved.startsWith("es") -> ES
                resolved.startsWith("fr") -> FR
                resolved.startsWith("it") -> IT
                else -> EN
            }
        }
    }
}

val LocalAppStrings = compositionLocalOf { AppStrings.EN }
