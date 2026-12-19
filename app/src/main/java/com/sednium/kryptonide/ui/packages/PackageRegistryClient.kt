package com.sednium.kryptonide.ui.packages

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object PackageRegistryClient {

    data class RegistryVersionInfo(
        val name: String,
        val version: String,
        val description: String = "",
        val tarballUrl: String? = null
    )

    suspend fun fetchLatestVersion(
        ecosystem: PackageEcosystem,
        packageName: String
    ): RegistryVersionInfo? = withContext(Dispatchers.IO) {
        when (ecosystem) {
            PackageEcosystem.NPM -> fetchNpmLatest(packageName)
            PackageEcosystem.PYTHON -> fetchPypiLatest(packageName)
            PackageEcosystem.RUST -> fetchCratesLatest(packageName)
            else -> {
                PackageCatalog.findByName(packageName, ecosystem)?.let {
                    RegistryVersionInfo(it.name, it.defaultVersion, it.description)
                }
            }
        }
    }

    fun fetchNpmLatest(packageName: String): RegistryVersionInfo? {
        val clean = packageName.trim()
        if (clean.isEmpty()) return null
        return try {
            val url = URL("https://registry.npmjs.org/$clean/latest")
            val conn = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 5000
                setRequestProperty("User-Agent", "Kryptonide/1.1 (Android)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode == 200) {
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                val json = JSONObject(body)
                val version = json.optString("version")
                val desc = json.optString("description", "")
                val tarball = json.optJSONObject("dist")?.optString("tarball")
                if (version.isNotBlank()) {
                    RegistryVersionInfo(
                        name = json.optString("name", clean),
                        version = version,
                        description = desc,
                        tarballUrl = tarball?.takeIf { it.isNotBlank() }
                    )
                } else null
            } else null
        } catch (_: Exception) {
            null
        }
    }

    fun fetchPypiLatest(packageName: String): RegistryVersionInfo? {
        val clean = packageName.trim()
        if (clean.isEmpty()) return null
        return try {
            val url = URL("https://pypi.org/pypi/$clean/json")
            val conn = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 5000
                setRequestProperty("User-Agent", "Kryptonide/1.1 (Android)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode == 200) {
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                val info = JSONObject(body).optJSONObject("info") ?: return null
                val version = info.optString("version")
                if (version.isNotBlank()) {
                    RegistryVersionInfo(
                        name = info.optString("name", clean),
                        version = version,
                        description = info.optString("summary", "")
                    )
                } else null
            } else null
        } catch (_: Exception) {
            null
        }
    }

    fun fetchCratesLatest(crateName: String): RegistryVersionInfo? {
        val clean = crateName.trim()
        if (clean.isEmpty()) return null
        return try {
            val url = URL("https://crates.io/api/v1/crates/$clean")
            val conn = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 5000
                setRequestProperty("User-Agent", "Kryptonide/1.1 (https://kryptonide.sednium.com)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode == 200) {
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                val crate = JSONObject(body).optJSONObject("crate") ?: return null
                val version = crate.optString("max_stable_version")
                    .ifBlank { crate.optString("newest_version") }
                if (version.isNotBlank()) {
                    RegistryVersionInfo(
                        name = crate.optString("name", clean),
                        version = version,
                        description = crate.optString("description", "")
                    )
                } else null
            } else null
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Compares two semantic version strings (e.g., "^18.2.0" vs "19.1.0").
     * Returns true if [latest] is strictly newer than [installed].
     */
    fun isNewerVersion(installed: String, latest: String): Boolean {
        val a = parseVersionNumbers(installed)
        val b = parseVersionNumbers(latest)
        val maxLen = maxOf(a.size, b.size)
        for (i in 0 until maxLen) {
            val va = a.getOrElse(i) { 0 }
            val vb = b.getOrElse(i) { 0 }
            if (vb > va) return true
            if (vb < va) return false
        }
        return false
    }

    fun cleanVersion(raw: String): String {
        return raw.trim()
            .removePrefix("^")
            .removePrefix("~")
            .removePrefix(">=")
            .removePrefix("<=")
            .removePrefix("v")
            .removePrefix("V")
            .trim()
    }

    private fun parseVersionNumbers(raw: String): List<Int> {
        val cleaned = cleanVersion(raw).substringBefore("-").substringBefore("+")
        return cleaned.split(".").mapNotNull { it.trim().toIntOrNull() }
    }
}
