package com.tz.chitfund

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.tz.chitfund.core.composable.AppLanguageToggle
import com.tz.chitfund.core.locale.LanguageStore
import com.tz.chitfund.core.locale.LocalAppLocale
import com.tz.chitfund.core.theme.AppTheme

/** App shell. Screens are added by later tasks; for now it hosts only the language switch. */
@Composable
fun App(languageStore: LanguageStore) {
    val language by languageStore.language.collectAsState()
    CompositionLocalProvider(LocalAppLocale provides language.tag) {
        key(language) {
            AppTheme(language) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.safeDrawingPadding(), contentAlignment = Alignment.TopEnd) {
                        AppLanguageToggle(selected = language, onSelect = languageStore::select)
                    }
                }
            }
        }
    }
}
