package com.tz.chitfund.core.di

import com.russhwolf.settings.MapSettings
import com.russhwolf.settings.Settings
import com.tz.chitfund.core.config.AppConfig
import com.tz.chitfund.core.locale.AppLanguage
import com.tz.chitfund.core.locale.LanguageStore
import com.tz.chitfund.core.network.ApiClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respondOk
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class CoreModuleTest {
    @Test
    fun resolvesSharedGraphWithPlatformFakes() {
        val config = AppConfig("https://api.example.invalid/", AppLanguage.TA)
        val fakes =
            module {
                single<HttpClientEngine> { MockEngine { respondOk() } }
                single<Settings> { MapSettings() }
            }

        val koin = koinApplication { modules(coreModule(config, enableNetworkLogging = false), fakes) }.koin

        assertSame(config, koin.get<AppConfig>())
        assertEquals(AppLanguage.TA, koin.get<LanguageStore>().language.value)
        assertSame(koin.get<ApiClient>(), koin.get<ApiClient>())
        koin.close()
    }
}
