package com.tz.chitfund.core.locale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.staticCompositionLocalOf
import platform.Foundation.NSUserDefaults

actual object LocalAppLocale {
    private const val LANGUAGES_KEY = "AppleLanguages"
    private val localLanguage = staticCompositionLocalOf { AppLanguage.EN.tag }

    @Composable
    actual infix fun provides(value: String): ProvidedValue<*> {
        NSUserDefaults.standardUserDefaults.setObject(listOf(value), LANGUAGES_KEY)
        return localLanguage.provides(value)
    }
}
