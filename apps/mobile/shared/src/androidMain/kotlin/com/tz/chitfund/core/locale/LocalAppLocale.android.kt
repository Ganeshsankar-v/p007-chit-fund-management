package com.tz.chitfund.core.locale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

actual object LocalAppLocale {
    @Suppress("DEPRECATION") // updateConfiguration is the documented way to switch locale inside Compose.
    @Composable
    actual infix fun provides(value: String): ProvidedValue<*> {
        val configuration = LocalConfiguration.current
        val locale = Locale.forLanguageTag(value)
        Locale.setDefault(locale)
        configuration.setLocale(locale)
        val resources = LocalContext.current.resources
        resources.updateConfiguration(configuration, resources.displayMetrics)
        return LocalConfiguration.provides(configuration)
    }
}
