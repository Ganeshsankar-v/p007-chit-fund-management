package com.tz.chitfund.core.locale

import app.cash.turbine.test
import com.russhwolf.settings.MapSettings
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LanguageStoreTest {
    @Test
    fun usesDefaultLanguageWhenNothingIsStored() {
        val store = LanguageStore(MapSettings(), AppLanguage.EN)

        assertEquals(AppLanguage.EN, store.language.value)
    }

    @Test
    fun selectEmitsAndPersistsTheChoice() =
        runTest {
            val settings = MapSettings()
            val store = LanguageStore(settings, AppLanguage.EN)

            store.language.test {
                assertEquals(AppLanguage.EN, awaitItem())
                store.select(AppLanguage.TA)
                assertEquals(AppLanguage.TA, awaitItem())
            }
            assertEquals("ta", settings.getStringOrNull(LanguageStore.KEY_LANGUAGE))
        }

    @Test
    fun restoresPersistedChoiceOnNextLaunch() {
        val settings = MapSettings()
        LanguageStore(settings, AppLanguage.EN).select(AppLanguage.TA)

        val relaunched = LanguageStore(settings, AppLanguage.EN)

        assertEquals(AppLanguage.TA, relaunched.language.value)
    }

    @Test
    fun ignoresUnsupportedStoredValue() {
        val settings = MapSettings(LanguageStore.KEY_LANGUAGE to "fr")

        assertEquals(AppLanguage.TA, LanguageStore(settings, AppLanguage.TA).language.value)
    }

    @Test
    fun fromTagMatchesCaseInsensitivelyAndRejectsUnknown() {
        assertEquals(AppLanguage.TA, AppLanguage.fromTag(" TA "))
        assertNull(AppLanguage.fromTag(null))
        assertNull(AppLanguage.fromTag("fr"))
    }
}
