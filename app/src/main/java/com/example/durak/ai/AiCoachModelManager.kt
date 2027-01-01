package com.example.durak.ai

import android.app.ActivityManager
import android.content.Context
import android.os.StatFs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

data class DeviceCoachReadiness(
    val freeStorageMb: Long,
    val totalRamMb: Long,
    val isSupported: Boolean,
    val warningReason: String? = null,
)

data class InstalledCoachModel(
    val version: String,
    val sizeBytes: Long,
    val sha256: String,
)

data class CoachModelUpdateInfo(
    val latestVersion: String,
    val modelUrl: String,
    val isUpdateAvailable: Boolean,
    val changelog: String?,
)

data class CoachModelWeights(
    val earlyPhaseRatio: Float = 0.40f,
    val midPhaseRatio: Float = 0.78f,
    val lowRankMax: Int = 9,
    val highRankMin: Int = 12,
    val transferBonus: Int = 16,
    val cleanDefenseBonus: Int = 14,
    val lowAttackBonus: Int = 12,
    val solidAttackBonus: Int = 7,
    val earlyTrumpPenalty: Int = -18,
    val earlyHighTrumpPenalty: Int = -28,
    val midTrumpDefensePenalty: Int = -6,
    val lateTrumpDefenseBonus: Int = 6,
    val bigTakePenalty: Int = -11,
    val smartPassBonus: Int = 6,
    val grandmasterMin: Int = 90,
    val masterMin: Int = 78,
    val strategistMin: Int = 64,
    val tacticianMin: Int = 48,
)

object AiCoachModelManager {
    private const val MANIFEST_URL =
        "https://raw.githubusercontent.com/VK2012K2012/Card-Game-App/main/ai/manifest.json"
    private const val DEFAULT_MODEL_URL =
        "https://raw.githubusercontent.com/VK2012K2012/Card-Game-App/main/ai/durak-coach-model-v1.json"
    private const val DIR_NAME = "ai_coach"
    private const val FILE_NAME = "durak-coach-model-v1.json"
    private const val PREFS_NAME = "ai_coach_model_prefs"
    private const val MIN_RAM_MB = 1024L
    private const val MIN_FREE_MB = 20L

    private fun modelFile(context: Context): File {
        val dir = File(context.filesDir, DIR_NAME)
        if (!dir.exists()) dir.mkdirs()
        return File(dir, FILE_NAME)
    }

    fun checkDeviceReadiness(context: Context): DeviceCoachReadiness {
        val stat = runCatching { StatFs(context.filesDir.absolutePath) }.getOrNull()
        val freeMb = stat?.let { (it.availableBlocksLong * it.blockSizeLong) / (1024L * 1024L) } ?: 512L
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        val ramMb = if (am != null) {
            am.getMemoryInfo(memInfo)
            memInfo.totalMem / (1024L * 1024L)
        } else {
            2048L
        }
        val warning = when {
            freeMb < MIN_FREE_MB -> "low_storage"
            ramMb < MIN_RAM_MB -> "low_ram"
            else -> null
        }
        return DeviceCoachReadiness(
            freeStorageMb = freeMb,
            totalRamMb = ramMb,
            isSupported = freeMb >= MIN_FREE_MB,
            warningReason = warning,
        )
    }

    fun getInstalledModel(context: Context): InstalledCoachModel? {
        val file = modelFile(context)
        if (!file.exists() || file.length() == 0L) return null
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val version = prefs.getString("version", "1.1.0") ?: "1.1.0"
        val sha = prefs.getString("sha256", "") ?: ""
        return InstalledCoachModel(
            version = version,
            sizeBytes = file.length(),
            sha256 = sha,
        )
    }

    fun isInstalled(context: Context): Boolean = getInstalledModel(context) != null

    /**
     * Checks GitHub ai/manifest.json just like GitHubUpdateChecker checks app releases.
     */
    suspend fun checkForUpdate(context: Context, langCode: String = "uk"): Result<CoachModelUpdateInfo> =
        withContext(Dispatchers.IO) {
            runCatching {
                val jsonText = httpGetBytes(MANIFEST_URL).toString(Charsets.UTF_8)
                val root = JSONObject(jsonText)
                val latest = root.optString("latestVersion", "1.1.0")
                val url = root.optString("modelUrl", DEFAULT_MODEL_URL).ifBlank { DEFAULT_MODEL_URL }
                val changelogObj = root.optJSONObject("changelog")
                val changelog = changelogObj?.optString(langCode)?.takeIf { it.isNotBlank() }
                    ?: changelogObj?.optString("en")?.takeIf { it.isNotBlank() }
                val current = getInstalledModel(context)?.version
                val isNewer = current == null || compareVersions(latest, current) > 0
                CoachModelUpdateInfo(
                    latestVersion = latest,
                    modelUrl = url,
                    isUpdateAvailable = isNewer,
                    changelog = changelog,
                )
            }
        }

    suspend fun downloadModel(context: Context): Result<InstalledCoachModel> = withContext(Dispatchers.IO) {
        runCatching {
            val readiness = checkDeviceReadiness(context)
            if (!readiness.isSupported) {
                error("Not enough free storage (${readiness.freeStorageMb} MB)")
            }
            val modelUrl = runCatching {
                val manifest = JSONObject(httpGetBytes(MANIFEST_URL).toString(Charsets.UTF_8))
                manifest.optString("modelUrl", DEFAULT_MODEL_URL).ifBlank { DEFAULT_MODEL_URL }
            }.getOrDefault(DEFAULT_MODEL_URL)

            val bytes = httpGetBytes(modelUrl)
            val text = String(bytes, Charsets.UTF_8)
            val root = JSONObject(text)
            val version = root.optString("version", "1.1.0")
            val sha = sha256Hex(bytes)
            val target = modelFile(context)
            target.writeBytes(bytes)
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString("version", version)
                .putString("sha256", sha)
                .putLong("downloadedAt", System.currentTimeMillis())
                .apply()
            InstalledCoachModel(
                version = version,
                sizeBytes = target.length(),
                sha256 = sha,
            )
        }
    }

    fun deleteModel(context: Context): Boolean {
        val file = modelFile(context)
        val deleted = if (file.exists()) file.delete() else true
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply()
        return deleted
    }

    fun loadWeights(context: Context): CoachModelWeights? {
        val file = modelFile(context)
        if (!file.exists()) return null
        return runCatching {
            val root = JSONObject(file.readText(Charsets.UTF_8))
            val w = root.optJSONObject("weights") ?: return null
            val t = root.optJSONObject("tiers")
            CoachModelWeights(
                earlyPhaseRatio = w.optDouble("earlyPhaseRatio", 0.40).toFloat(),
                midPhaseRatio = w.optDouble("midPhaseRatio", 0.78).toFloat(),
                lowRankMax = w.optInt("lowRankMax", 9),
                highRankMin = w.optInt("highRankMin", 12),
                transferBonus = w.optInt("transferBonus", 16),
                cleanDefenseBonus = w.optInt("cleanDefenseBonus", 14),
                lowAttackBonus = w.optInt("lowAttackBonus", 12),
                solidAttackBonus = w.optInt("solidAttackBonus", 7),
                earlyTrumpPenalty = w.optInt("earlyTrumpPenalty", -18),
                earlyHighTrumpPenalty = w.optInt("earlyHighTrumpPenalty", -28),
                midTrumpDefensePenalty = w.optInt("midTrumpDefensePenalty", -6),
                lateTrumpDefenseBonus = w.optInt("lateTrumpDefenseBonus", 6),
                bigTakePenalty = w.optInt("bigTakePenalty", -11),
                smartPassBonus = w.optInt("smartPassBonus", 6),
                grandmasterMin = t?.optInt("grandmasterMin", 90) ?: 90,
                masterMin = t?.optInt("masterMin", 78) ?: 78,
                strategistMin = t?.optInt("strategistMin", 64) ?: 64,
                tacticianMin = t?.optInt("tacticianMin", 48) ?: 48,
            )
        }.getOrNull()
    }

    fun loadTip(context: Context, langCode: String, key: String): String? {
        val file = modelFile(context)
        if (!file.exists()) return null
        return runCatching {
            val root = JSONObject(file.readText(Charsets.UTF_8))
            val tips = root.optJSONObject("tips") ?: return null
            val langObj = tips.optJSONObject(langCode) ?: tips.optJSONObject("en") ?: return null
            langObj.optString(key).takeIf { it.isNotBlank() }
        }.getOrNull()
    }

    private fun httpGetBytes(urlStr: String): ByteArray {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 8000
            readTimeout = 10000
            setRequestProperty("Accept", "application/json")
            setRequestProperty("User-Agent", "CardGameHub-Android")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) error("HTTP $code")
            conn.inputStream.use { it.readBytes() }
        } finally {
            conn.disconnect()
        }
    }

    private fun compareVersions(a: String, b: String): Int {
        val pa = a.split(".").map { it.toIntOrNull() ?: 0 }
        val pb = b.split(".").map { it.toIntOrNull() ?: 0 }
        val len = maxOf(pa.size, pb.size)
        for (i in 0 until len) {
            val va = pa.getOrElse(i) { 0 }
            val vb = pb.getOrElse(i) { 0 }
            if (va != vb) return va.compareTo(vb)
        }
        return 0
    }

    private fun sha256Hex(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(bytes)
        return digest.joinToString("") { "%02x".format(it) }
    }
}
