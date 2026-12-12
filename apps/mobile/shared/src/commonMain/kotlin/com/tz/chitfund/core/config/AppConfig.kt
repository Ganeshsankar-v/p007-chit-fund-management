package com.tz.chitfund.core.config

import com.tz.chitfund.core.locale.AppLanguage

/**
 * Per-flavour runtime configuration (LLD 11.3), read from `shared/env/<env>.properties`.
 * Holds no secrets.
 */
data class AppConfig(
    val apiBaseUrl: String,
    val defaultLanguage: AppLanguage,
) {
    companion object {
        const val KEY_API_BASE_URL = "API_BASE_URL"
        const val KEY_DEFAULT_LANGUAGE = "DEFAULT_LANGUAGE"
        private const val HTTPS_SCHEME = "https://"

        /** Parses `KEY=value` lines; blank lines and `#` comments are ignored. */
        fun fromProperties(text: String): AppConfig {
            val values =
                text
                    .lineSequence()
                    .map { it.trim() }
                    .filter { it.isNotEmpty() && !it.startsWith("#") && it.contains('=') }
                    .associate { line -> line.substringBefore('=').trim() to line.substringAfter('=').trim() }

            val baseUrl = values[KEY_API_BASE_URL].orEmpty()
            require(baseUrl.startsWith(HTTPS_SCHEME) && baseUrl.length > HTTPS_SCHEME.length) {
                "$KEY_API_BASE_URL must be an https URL"
            }
            val language =
                requireNotNull(AppLanguage.fromTag(values[KEY_DEFAULT_LANGUAGE])) {
                    "$KEY_DEFAULT_LANGUAGE must be one of ${AppLanguage.entries.joinToString { it.tag }}"
                }
            return AppConfig(
                apiBaseUrl = if (baseUrl.endsWith("/")) baseUrl else "$baseUrl/",
                defaultLanguage = language,
            )
        }
    }
}
