package com.tz.chitfund.core.locale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidedValue

/** Overrides the platform locale so Compose resources resolve in the chosen [AppLanguage]. */
expect object LocalAppLocale {
    @Composable
    infix fun provides(value: String): ProvidedValue<*>
}
