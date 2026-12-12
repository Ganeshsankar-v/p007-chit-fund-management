package com.tz.chitfund.core.di

import com.tz.chitfund.core.config.AppConfig
import com.tz.chitfund.core.locale.LanguageStore
import com.tz.chitfund.core.network.ApiClient
import com.tz.chitfund.core.network.createHttpClient
import org.koin.core.module.Module
import org.koin.dsl.module

/** Shared bindings. Platform bindings (HTTP engine, settings storage) come from [platformModule]. */
fun coreModule(
    config: AppConfig,
    enableNetworkLogging: Boolean,
): Module =
    module {
        single { config }
        single { LanguageStore(settings = get(), defaultLanguage = config.defaultLanguage) }
        single {
            val languageStore = get<LanguageStore>()
            createHttpClient(
                engine = get(),
                config = config,
                languageTag = { languageStore.language.value.tag },
                enableLogging = enableNetworkLogging,
            )
        }
        single { ApiClient(get()) }
    }
