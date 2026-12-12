package com.tz.chitfund.core.config

import com.tz.chitfund.core.locale.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AppConfigTest {
    @Test
    fun parsesPlaceholderEnvFileAndNormalisesBaseUrl() {
        val config =
            AppConfig.fromProperties(
                """
                # comment line
                API_BASE_URL=https://api.example.invalid/api/v1

                DEFAULT_LANGUAGE=ta
                """.trimIndent(),
            )

        assertEquals("https://api.example.invalid/api/v1/", config.apiBaseUrl)
        assertEquals(AppLanguage.TA, config.defaultLanguage)
    }

    @Test
    fun keepsTrailingSlashWhenPresent() {
        val config = AppConfig.fromProperties("API_BASE_URL=https://api.example.invalid/\nDEFAULT_LANGUAGE=en")

        assertEquals("https://api.example.invalid/", config.apiBaseUrl)
        assertEquals(AppLanguage.EN, config.defaultLanguage)
    }

    @Test
    fun rejectsNonHttpsBaseUrl() {
        assertFailsWith<IllegalArgumentException> {
            AppConfig.fromProperties("API_BASE_URL=http://api.example.invalid\nDEFAULT_LANGUAGE=en")
        }
    }

    @Test
    fun rejectsMissingBaseUrl() {
        assertFailsWith<IllegalArgumentException> { AppConfig.fromProperties("DEFAULT_LANGUAGE=en") }
    }

    @Test
    fun rejectsUnsupportedLanguage() {
        assertFailsWith<IllegalArgumentException> {
            AppConfig.fromProperties("API_BASE_URL=https://api.example.invalid\nDEFAULT_LANGUAGE=fr")
        }
    }
}
