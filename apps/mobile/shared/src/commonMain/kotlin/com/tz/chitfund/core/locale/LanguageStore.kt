package com.tz.chitfund.core.locale

import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Holds the user's chosen app language and persists it on the device so the choice
 * survives restarts (TC-216: the language is chosen before sign-in).
 */
class LanguageStore(
    private val settings: Settings,
    defaultLanguage: AppLanguage,
) {
    private val state =
        MutableStateFlow(AppLanguage.fromTag(settings.getStringOrNull(KEY_LANGUAGE)) ?: defaultLanguage)

    val language: StateFlow<AppLanguage> = state.asStateFlow()

    fun select(language: AppLanguage) {
        settings.putString(KEY_LANGUAGE, language.tag)
        state.value = language
    }

    companion object {
        const val KEY_LANGUAGE = "app_language"
    }
}
