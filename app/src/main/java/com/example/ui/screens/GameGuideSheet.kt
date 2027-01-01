package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cardgames.CardGameId
import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.components.PlayingCardView
import com.example.ui.theme.ExpressiveCorners
import java.util.Locale

data class GameGuideContent(
    val gameId: CardGameId,
    val title: String,
    val difficulty: String,
    val goal: String,
    val setup: String,
    val rules: List<String>,
    val exampleCaption: String,
    val exampleCards: List<Card>,
    val tip: String,
)

private fun isUkLocale(): Boolean = Locale.getDefault().language.equals("uk", ignoreCase = true)

fun buildGameGuides(isUk: Boolean = isUkLocale()): List<GameGuideContent> = listOf(
    GameGuideContent(
        gameId = CardGameId.DURAK,
        title = if (isUk) "Дурак" else "Durak",
        difficulty = if (isUk) "Класика" else "Classic",
        goal = if (isUk) "Першим позбутися всіх карт у руці й не залишитися останнім із картами."
        else "Be the first to empty your hand and avoid being the last player holding cards.",
        setup = if (isUk) "Кожному гравцю роздають по 6 карт. Нижня карта колоди відкриває козирну масть."
        else "Each player gets 6 cards. The bottom card reveals the trump suit.",
        rules = if (isUk) listOf(
            "Атакуючий кладе карту. Захисник має побити її старшою картою тієї ж масті або будь-яким козирем.",
            "Можна підкидати карти того ж рангу, що вже лежать на столі (не більше ніж карт у захисника).",
            "Якщо захисник відбив усе — карти йдуть у «Біто», і захисник атакує наступним.",
            "Якщо захисник не може або не хоче бити — він забирає всі карти зі столу й пропускає хід.",
        ) else listOf(
            "The attacker plays a card. The defender beats it with a higher card of the same suit or any trump.",
            "Throw in extra cards matching any rank already on the table (up to the defender's hand size).",
            "If all attacks are beaten, cards go to Discard and the defender attacks next.",
            "If the defender takes the table, they keep all cards and skip attacking.",
        ),
        exampleCaption = if (isUk) "Приклад: 7♦ б'є 6♦ (старший ранг тієї ж масті) або будь-яка козирна карта."
        else "Example: 7♦ beats 6♦ (same suit, higher rank) or any trump card beats it.",
        exampleCards = listOf(
            Card("ex_d1", Suit.DIAMONDS, Rank.SIX, isFaceUp = true),
            Card("ex_d2", Suit.DIAMONDS, Rank.SEVEN, isFaceUp = true),
            Card("ex_d3", Suit.SPADES, Rank.SIX, isFaceUp = true, isTrump = true),
        ),
        tip = if (isUk) "Не витрачай високі козирі на початку раунду — краще тримай їх для кінцівки, коли колода спорожніє."
        else "Save high trumps for the endgame when the deck runs empty.",
    ),
    GameGuideContent(
        gameId = CardGameId.CRAZY_EIGHTS,
        title = if (isUk) "Божевільні вісімки (Crazy Eights)" else "Crazy Eights",
        difficulty = if (isUk) "Легко" else "Easy",
        goal = if (isUk) "Першим викласти всі карти з руки у відбій." else "Be the first player to shed all cards from your hand.",
        setup = if (isUk) "Кожному по 7 карт (або 5 у великій компанії), одна карта відкривається на столі."
        else "Deal 7 cards per player and flip one starter card onto the discard pile.",
        rules = if (isUk) listOf(
            "Клади карту, яка збігається з верхньою картою за мастю або за рангом.",
            "Будь-яка 8 — дика карта: її можна класти на будь-що та вибрати нову масть.",
            "Немає ходу — натисни на колоду або кнопку «Взяти».",
        ) else listOf(
            "Match the top card by suit or rank.",
            "Any 8 is wild: play it anytime and pick the next active suit.",
            "If you cannot play, draw from the deck or pass if empty.",
        ),
        exampleCaption = if (isUk) "На 9♠ можна покласти будь-яку ♠, будь-яку 9 або дику 8."
        else "On 9♠ you can play any ♠, any 9, or a wild 8.",
        exampleCards = listOf(
            Card("ex_c1", Suit.SPADES, Rank.NINE, isFaceUp = true),
            Card("ex_c2", Suit.HEARTS, Rank.NINE, isFaceUp = true),
            Card("ex_c3", Suit.CLUBS, Rank.EIGHT, isFaceUp = true),
        ),
        tip = if (isUk) "Притримуй 8 на кінець, щоб перемикнути масть на ту, якої в тебе найбільше."
        else "Hold 8s to switch to the suit you have the most of near the end.",
    ),
    GameGuideContent(
        gameId = CardGameId.WAR,
        title = if (isUk) "Війна (War)" else "War",
        difficulty = if (isUk) "Легко" else "Easy",
        goal = if (isUk) "Забрати всі карти супротивника." else "Capture all cards from your opponents.",
        setup = if (isUk) "Колода 52 карти ділиться порівну між гравцями." else "Split the 52-card deck evenly among players.",
        rules = if (isUk) listOf(
            "Усі одночасно відкривають верхню карту.",
            "Найстарша карта (Туз — найсильніший) забирає всі карти бою.",
            "При нічиїй оголошується «Війна»: гравці викладають додаткові карти, поки не визначиться переможець.",
        ) else listOf(
            "Reveal the top card simultaneously.",
            "Highest rank (Ace high) takes the entire battle pile.",
            "Ties trigger War: players reveal bonus cards to break the tie.",
        ),
        exampleCaption = if (isUk) "Король (K) перемагає Даму (Q), а Туз (A) — найстарший."
        else "King (K) beats Queen (Q), and Ace (A) beats everything.",
        exampleCards = listOf(
            Card("ex_w1", Suit.HEARTS, Rank.QUEEN, isFaceUp = true),
            Card("ex_w2", Suit.SPADES, Rank.KING, isFaceUp = true),
            Card("ex_w3", Suit.DIAMONDS, Rank.ACE, isFaceUp = true),
        ),
        tip = if (isUk) "Швидка розминка між серйозними партіями — ідеальна для гри одним пальцем."
        else "Fast, relaxed game ideal for quick breaks.",
    ),
    GameGuideContent(
        gameId = CardGameId.GO_FISH,
        title = if (isUk) "Риболовля (Go Fish)" else "Go Fish",
        difficulty = if (isUk) "Легко" else "Easy",
        goal = if (isUk) "Зібрати найбільше четвірок (книжок) однакового рангу." else "Collect the most 4-of-a-kind books.",
        setup = if (isUk) "Гравці отримують по 5–7 карт, решта утворюють «Ставок»." else "Deal 5–7 cards each; the rest form the pond.",
        rules = if (isUk) listOf(
            "Запитуй у суперника ранг, який уже є в тебе на руках.",
            "Якщо в нього є — він віддає всі карти цього рангу, і ти ходиш ще раз.",
            "Якщо немає — «Тягни зі ставка!». Зібравши 4 карти одного рангу, отримуєш книжку.",
        ) else listOf(
            "Ask an opponent for a rank you already hold.",
            "If they have it, they hand over all matching cards and you go again.",
            "Otherwise draw from the pond. Four of one rank scores a book.",
        ),
        exampleCaption = if (isUk) "Чотири валети (J) дають 1 книжку." else "Four Jacks (J) complete 1 book.",
        exampleCards = listOf(
            Card("ex_g1", Suit.SPADES, Rank.JACK, isFaceUp = true),
            Card("ex_g2", Suit.HEARTS, Rank.JACK, isFaceUp = true),
            Card("ex_g3", Suit.DIAMONDS, Rank.JACK, isFaceUp = true),
        ),
        tip = if (isUk) "Запам'ятовуй, які ранги щойно питали боти — так ти гарантовано забереш їх наступним ходом."
        else "Remember what ranks opponents asked for so you can steal them next turn.",
    ),
    GameGuideContent(
        gameId = CardGameId.BLACKJACK,
        title = if (isUk) "Блекджек (21)" else "Blackjack",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Набрати суму очок ближчу до 21, ніж у дилера, не перевищивши 21." else "Get closer to 21 than the dealer without busting over 21.",
        setup = if (isUk) "Гравець і дилер отримують по 2 карти." else "Both player and dealer start with 2 cards.",
        rules = if (isUk) listOf(
            "Числа = номінал, картинки (J/Q/K) = 10, Туз = 1 або 11.",
            "«Взяти» — отримати ще карту; «Досить» — передати хід дилеру.",
            "Дилер добирає карти до 17 очок.",
        ) else listOf(
            "Numbers = face value, J/Q/K = 10, Ace = 1 or 11.",
            "Hit to draw another card; Stand to end your turn.",
            "The dealer hits until reaching 17.",
        ),
        exampleCaption = if (isUk) "Туз + Король = Блекджек (21)!" else "Ace + King = Blackjack (21)!",
        exampleCards = listOf(
            Card("ex_b1", Suit.SPADES, Rank.ACE, isFaceUp = true),
            Card("ex_b2", Suit.HEARTS, Rank.KING, isFaceUp = true),
        ),
        tip = if (isUk) "На 17 і більше майже завжди краще зупинитись («Досить»)."
        else "Standing on 17 or higher is usually the safest play.",
    ),
    GameGuideContent(
        gameId = CardGameId.HEARTS,
        title = if (isUk) "Черви (Hearts)" else "Hearts",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Набрати ЯКНАЙМЕНШЕ штрафних очок." else "Finish with the LOWEST penalty score.",
        setup = if (isUk) "Уся колода 52 карти роздається порівну." else "The entire 52-card deck is dealt equally.",
        rules = if (isUk) listOf(
            "Обов'язково грай у масть ходу, якщо вона є в руці.",
            "Кожна черва ♥ = 1 штрафне очко, Дама пік Q♠ = 13 очок!",
            "У кого найстарша карта масті ходу — той забирає взятку.",
        ) else listOf(
            "Follow the lead suit whenever possible.",
            "Each Heart ♥ costs 1 point, Queen of Spades Q♠ costs 13 points.",
            "Highest card of the lead suit takes the trick.",
        ),
        exampleCaption = if (isUk) "Остерігайся Q♠ — вона дає аж 13 штрафних очок!" else "Avoid Q♠ — it carries 13 penalty points!",
        exampleCards = listOf(
            Card("ex_h1", Suit.SPADES, Rank.QUEEN, isFaceUp = true),
            Card("ex_h2", Suit.HEARTS, Rank.ACE, isFaceUp = true),
        ),
        tip = if (isUk) "Скидай великі черви й Q♠, коли в тебе немає масті ходу."
        else "Dump high hearts and Q♠ when you are void in the lead suit.",
    ),
    GameGuideContent(
        gameId = CardGameId.SPADES,
        title = if (isUk) "Піки (Spades)" else "Spades",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Взяти якомога більше взяток — піки ♠ завжди козир." else "Win tricks using spades ♠ as the permanent trump suit.",
        setup = if (isUk) "Колода 52 карти роздається гравцям." else "The 52-card deck is dealt equally.",
        rules = if (isUk) listOf(
            "Обов'язково грай у масть ходу, якщо вона є.",
            "Якщо масті ходу немає — можна перебити пікою ♠.",
            "Будь-яка піка б'є будь-яку іншу масть.",
        ) else listOf(
            "Follow the lead suit if you can.",
            "If void, trump with a Spade ♠ to win the trick.",
            "Spades always outrank every other suit.",
        ),
        exampleCaption = if (isUk) "Навіть 2♠ перебиває A♥." else "Even 2♠ beats A♥ because spades are always trump.",
        exampleCards = listOf(
            Card("ex_s1", Suit.HEARTS, Rank.ACE, isFaceUp = true),
            Card("ex_s2", Suit.SPADES, Rank.TWO, isFaceUp = true, isTrump = true),
        ),
        tip = if (isUk) "Вибивай козирі суперників на початку раунду." else "Draw out opponents' high spades early.",
    ),
    GameGuideContent(
        gameId = CardGameId.SOLITAIRE,
        title = if (isUk) "Пасьянс (Solitaire)" else "Solitaire",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Зібрати 4 стопки від Туза до Короля за мастями." else "Build 4 Ace-to-King foundation piles by suit.",
        setup = if (isUk) "7 колонок на столі та запасна колода вгорі." else "7 tableau columns and a stock pile at the top.",
        rules = if (isUk) listOf(
            "На столі карти кладуться за спаданням зі зміною кольору (чорна на червону).",
            "У порожню колонку можна покласти тільки Короля (K).",
            "Натискай на колоду, щоб тягнути нові карти.",
        ) else listOf(
            "Build columns in descending order with alternating colors.",
            "Only Kings (K) can move into empty columns.",
            "Tap the stock pile to draw new cards.",
        ),
        exampleCaption = if (isUk) "Чорна 6♠ лягає на червону 7♥." else "Black 6♠ stacks onto red 7♥.",
        exampleCards = listOf(
            Card("ex_sol1", Suit.HEARTS, Rank.SEVEN, isFaceUp = true),
            Card("ex_sol2", Suit.SPADES, Rank.SIX, isFaceUp = true),
        ),
        tip = if (isUk) "Спочатку відкривай закриті карти в найдовших колонках." else "Prioritize uncovering face-down cards in deeper columns.",
    ),
    GameGuideContent(
        gameId = CardGameId.LAST_CARD,
        title = if (isUk) "Остання карта (Last Card)" else "Last Card",
        difficulty = if (isUk) "Легко" else "Easy",
        goal = if (isUk) "Швидко скинути всі карти, використовуючи спецкарти." else "Shed all cards first using action cards.",
        setup = if (isUk) "Аналог швидких екшн-ігор з дикими 8, +2, реверсом та пропуском." else "Fast shedding game with wild 8s, draw-2s, reverses, and skips.",
        rules = if (isUk) listOf(
            "Збігайся за мастю або рангом.",
            "Спецкарти змінюють напрям, пропускають хід або додають штрафні карти.",
            "8 — дика карта з вибором масті.",
        ) else listOf(
            "Match suit or rank.",
            "Action cards reverse order, skip turns, or stack draw penalties.",
            "8 is wild and lets you choose the suit.",
        ),
        exampleCaption = if (isUk) "8 дозволяє змінити масть у будь-який момент." else "8 switches the active suit anytime.",
        exampleCards = listOf(
            Card("ex_lc1", Suit.DIAMONDS, Rank.TWO, isFaceUp = true),
            Card("ex_lc2", Suit.SPADES, Rank.EIGHT, isFaceUp = true),
        ),
        tip = if (isUk) "Бережи спецкарти для захисту від штрафного добору." else "Keep action cards to answer penalties.",
    ),
    GameGuideContent(
        gameId = CardGameId.FREECELL,
        title = "FreeCell",
        difficulty = if (isUk) "Складно" else "Hard",
        goal = if (isUk) "Перемістити всі 52 карти на 4 бази (A→K)." else "Move all 52 cards to the 4 suit foundations (A→K).",
        setup = if (isUk) "Усі 52 карти одразу відкриті у 8 колонках; зверху 4 вільні комірки." else "All 52 cards start face-up across 8 cascades with 4 free cells.",
        rules = if (isUk) listOf(
            "Будуй спадні ланцюжки зі зміною кольору.",
            "Використовуй 4 вільні комірки як тимчасове сховище.",
            "Кнопка «Авто» автоматично складає доступні карти на бази.",
        ) else listOf(
            "Stack descending alternating-color cards.",
            "Use the 4 free cells as temporary parking spots.",
            "Tap Auto to send safe cards to the foundations.",
        ),
        exampleCaption = if (isUk) "Усі карти відкриті — можна продумувати ходи наперед." else "Every card is visible so you can plan ahead.",
        exampleCards = listOf(
            Card("ex_fc1", Suit.CLUBS, Rank.ACE, isFaceUp = true),
            Card("ex_fc2", Suit.CLUBS, Rank.TWO, isFaceUp = true),
        ),
        tip = if (isUk) "Намагайся тримати щонайменше 2 вільні комірки порожніми." else "Keep at least 2 free cells open whenever possible.",
    ),
    GameGuideContent(
        gameId = CardGameId.SPIDER,
        title = if (isUk) "Павук (Spider Solitaire)" else "Spider Solitaire",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Зібрати 8 повних серій K→A однієї масті (♠)." else "Build 8 full King-to-Ace runs of spades.",
        setup = if (isUk) "10 колонок на столі + 5 додаткових роздач по 10 карт." else "10 columns plus 5 stock deals of 10 cards.",
        rules = if (isUk) listOf(
            "Перенось карти або цілі послідовні серії на карту на 1 ранг старшу.",
            "Коли збирається повна серія K→A — вона автоматично зникає зі столу.",
            "Натисни «Роздати 10», коли закінчаться ходи.",
        ) else listOf(
            "Move cards or descending runs onto a card one rank higher.",
            "Completed K→A runs clear automatically.",
            "Tap Deal 10 when you run out of moves.",
        ),
        exampleCaption = if (isUk) "Складай довгі спадні ланцюжки однієї масті ♠." else "Stack long descending runs of spades.",
        exampleCards = listOf(
            Card("ex_sp1", Suit.SPADES, Rank.KING, isFaceUp = true),
            Card("ex_sp2", Suit.SPADES, Rank.QUEEN, isFaceUp = true),
            Card("ex_sp3", Suit.SPADES, Rank.JACK, isFaceUp = true),
        ),
        tip = if (isUk) "Звільняй порожню колонку якомога раніше — це ключ до перемоги." else "Open an empty column early to unlock flexible moves.",
    ),
    GameGuideContent(
        gameId = CardGameId.DEBERTZ,
        title = if (isUk) "Деберц" else "Debertz",
        difficulty = if (isUk) "Складно" else "Hard",
        goal = if (isUk) "Першим набрати 501 очко у взятках." else "Be the first player to reach 501 points.",
        setup = if (isUk) "Колода 32 карти (7–A), 2 гравці, вибір козира." else "32-card deck (7–A), 2 players, trump bidding.",
        rules = if (isUk) listOf(
            "Козирний Валет (J) = 20 очок, козирна 9 = 14 очок!",
            "Туз = 11, 10 = 10, K = 4, Q = 3, некозирний J = 2.",
            "Король і Дама козирної масті дають Белу (+20 очок), остання взятка +10.",
        ) else listOf(
            "Trump Jack = 20 pts, Trump 9 = 14 pts.",
            "Ace = 11, 10 = 10, King = 4, Queen = 3, non-trump Jack = 2.",
            "Trump King + Queen scores Belote (+20), last trick +10.",
        ),
        exampleCaption = if (isUk) "J козира (20) та 9 козира (14) — найсильніші карти гри!" else "Trump J (20) and Trump 9 (14) dominate Debertz!",
        exampleCards = listOf(
            Card("ex_db1", Suit.HEARTS, Rank.JACK, isFaceUp = true, isTrump = true),
            Card("ex_db2", Suit.HEARTS, Rank.NINE, isFaceUp = true, isTrump = true),
        ),
        tip = if (isUk) "Обов'язково грай у масть ходу, або бий козирем, якщо масті немає." else "Always follow suit or trump when void.",
    ),
    GameGuideContent(
        gameId = CardGameId.THOUSAND,
        title = if (isUk) "Тисяча (1000)" else "Thousand (1000)",
        difficulty = if (isUk) "Складно" else "Hard",
        goal = if (isUk) "Першим набрати рівно 1000 очок." else "Be the first player to reach 1000 points.",
        setup = if (isUk) "Колода 24 карти (9–A), 3 гравці, прикуп на 3 карти." else "24-card deck (9–A), 3 players, 3-card talon.",
        rules = if (isUk) listOf(
            "Замов очки (100 / 110 / 120), щоб забрати прикуп і розписати 2 карти суперникам.",
            "Шлюб (K+Q однієї масті) оголошує козир: ♥100, ♦80, ♣60, ♠40.",
            "Виконай своє замовлення — отримаєш очки; ні — списується штраф.",
        ) else listOf(
            "Bid 100 / 110 / 120 to take the talon and pass 2 cards.",
            "Marriages (K+Q) set trump: ♥100, ♦80, ♣60, ♠40.",
            "Make your bid to score it, or lose that amount.",
        ),
        exampleCaption = if (isUk) "Шлюб червей (K♥ + Q♥) = +100 очок і черви козир!" else "Hearts marriage (K♥ + Q♥) = +100 pts and Hearts trump!",
        exampleCards = listOf(
            Card("ex_th1", Suit.HEARTS, Rank.KING, isFaceUp = true, isTrump = true),
            Card("ex_th2", Suit.HEARTS, Rank.QUEEN, isFaceUp = true, isTrump = true),
        ),
        tip = if (isUk) "Не замовляй більше 100, якщо в тебе немає хоча б одного шлюбу або тузів." else "Avoid bidding over 100 without a marriage or strong Aces.",
    ),
    GameGuideContent(
        gameId = CardGameId.RUMMY,
        title = if (isUk) "Раммі 500 (Rummy 500)" else "Rummy 500",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Першим набрати 500 очок, збираючи сети та секвенції карт." else "Reach 500 points first by forming sets and runs.",
        setup = if (isUk) "По 7 карт кожному (колода 52 карти), одна карта відкривається у відбій." else "Deal 7 cards each from a 52-card deck and flip one card to discard.",
        rules = if (isUk) listOf(
            "На початку ходу візьми 1 карту з колоди або верхню карту з відбою.",
            "Формуй сети (3+ карти одного рангу) або секвенції (3+ підряд однієї масті).",
            "У кінці ходу скинь 1 карту у відбій. Складена рука від 60 очок приносить бали й починає нову роздачу.",
        ) else listOf(
            "Start your turn by drawing from the deck or discard pile.",
            "Build sets (3+ same rank) or runs (3+ consecutive same suit).",
            "End your turn by discarding 1 card. Hands worth 60+ meld points score and deal the next round.",
        ),
        exampleCaption = if (isUk) "Секвенція 7♥ 8♥ 9♥ або сет із трьох Тузів приносять очки." else "A 7♥ 8♥ 9♥ run or a set of three Aces scores meld points.",
        exampleCards = listOf(
            Card("ex_r1", Suit.HEARTS, Rank.SEVEN, isFaceUp = true),
            Card("ex_r2", Suit.HEARTS, Rank.EIGHT, isFaceUp = true),
            Card("ex_r3", Suit.HEARTS, Rank.NINE, isFaceUp = true),
        ),
        tip = if (isUk) "Тримай тузи та картинки — вони дають по 10–15 очок у комбінаціях." else "Aces (15 pts) and face cards (10 pts) boost meld totals fast.",
    ),
    GameGuideContent(
        gameId = CardGameId.TEXAS_HOLDEM,
        title = if (isUk) "Техаський Холдем" else "Texas Hold'em",
        difficulty = if (isUk) "Середньо" else "Medium",
        goal = if (isUk) "Зібрати найсильнішу 5-карткову покерну комбінацію та виграти банк." else "Build the strongest 5-card poker hand and win the pot.",
        setup = if (isUk) "2 закриті карти на руки, 5 спільних карт відкриваються на флопі, терні та рівері." else "2 hole cards per player and 5 shared community cards across flop, turn, and river.",
        rules = if (isUk) listOf(
            "На кожній вулиці (префлоп, флоп, терн, рівер) обери: Чек, Ставка 20 або Пас.",
            "На шоудауні карти бота відкриваються й порівнюються найкращі комбінації з 7 карт.",
            "Сила рук: старша карта → пара → дві пари → сет → стріт → флеш → фул-хаус → каре → стріт-флеш.",
        ) else listOf(
            "On each street (preflop, flop, turn, river), choose Check, Bet 20, or Fold.",
            "At showdown, both hands reveal and the best 5-card hand out of 7 wins the pot.",
            "Hand ranks: High Card → Pair → Two Pair → Trips → Straight → Flush → Full House → Quads → Straight Flush.",
        ),
        exampleCaption = if (isUk) "Приклад: A♠ K♠ + Q♠ J♠ 10♠ = Роял-флеш (найсильніша рука)." else "Example: A♠ K♠ + Q♠ J♠ 10♠ forms a Royal Flush.",
        exampleCards = listOf(
            Card("ex_p1", Suit.SPADES, Rank.ACE, isFaceUp = true),
            Card("ex_p2", Suit.SPADES, Rank.KING, isFaceUp = true),
            Card("ex_p3", Suit.SPADES, Rank.QUEEN, isFaceUp = true),
        ),
        tip = if (isUk) "На префлопі сміливо пасуй слабкі різномасні руки, а сильні пари розігруй агресивніше." else "Fold weak unsuited hands early and bet stronger pairs for value.",
    ),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnGamesBottomSheet(
    onDismiss: () -> Unit,
    onSelectGame: (GameGuideContent) -> Unit,
) {
    val isUk = com.example.ui.i18n.LocalAppStrings.current.navPlay == "Грати"
    val guides = remember(isUk) { buildGameGuides(isUk) }
    val sheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
                Column {
                    Text(
                        text = if (isUk) "Як грати · Посібник" else "Learn how to play",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = if (isUk) "Обери гру, щоб відкрити правила й приклад" else "Pick any game for rules and a visual example",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(guides, key = { it.gameId.name }) { guide ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectGame(guide) },
                        shape = ExpressiveCorners.Large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Style,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(guide.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    guide.goal,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                )
                            }
                            Badge(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            ) { Text(guide.difficulty) }
                            Icon(Icons.Default.ChevronRight, contentDescription = null)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GameGuideDetailScreen(
    guide: GameGuideContent,
    onBack: () -> Unit,
    onPlayNow: (CardGameId) -> Unit,
) {
    val isUk = com.example.ui.i18n.LocalAppStrings.current.navPlay == "Грати"
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ExpressiveBackButton(
                    onClick = onBack,
                    contentDescription = if (isUk) "Назад" else "Back",
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(guide.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(
                        guide.difficulty,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Visual Example Card using real crisp PlayingCardView!
                Surface(
                    shape = ExpressiveCorners.ExtraLarge,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            guide.exampleCards.forEach { card ->
                                PlayingCardView(
                                    card = card,
                                    width = 62.dp,
                                    height = 90.dp,
                                    isSelectable = false,
                                )
                            }
                        }
                        Text(
                            text = guide.exampleCaption,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                // Goal & Setup
                Surface(
                    shape = ExpressiveCorners.Large,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(if (isUk) "Мета гри" else "Goal", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(guide.goal, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(if (isUk) "Підготовка" else "Setup", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(guide.setup, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                // Rules
                Surface(
                    shape = ExpressiveCorners.Large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if (isUk) "Як грати покроково" else "Step-by-step rules", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        guide.rules.forEachIndexed { idx, step ->
                            Text("${idx + 1}. $step", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                // Pro Tip
                Surface(
                    shape = ExpressiveCorners.Large,
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.onTertiaryContainer)
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(if (isUk) "Порада для перемоги" else "Winning tip", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(guide.tip, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                // Future video guide slot
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayCircleOutline,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column {
                            Text(
                                text = if (isUk) "Відео-урок (незабаром)" else "Video walkthrough (coming soon)",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                            )
                            Text(
                                text = if (isUk) "Тут з'явиться короткий відеорозбір партії" else "A short visual match breakdown will appear here",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            Button(
                onClick = { onPlayNow(guide.gameId) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
                    .height(52.dp),
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text(if (isUk) "Зіграти в ${guide.title}" else "Play ${guide.title}", fontWeight = FontWeight.Bold)
            }
        }
    }
}
