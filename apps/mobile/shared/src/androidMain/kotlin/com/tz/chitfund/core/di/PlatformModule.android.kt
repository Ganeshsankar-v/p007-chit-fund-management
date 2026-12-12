package com.tz.chitfund.core.di

import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

private const val SETTINGS_NAME = "app_settings"

actual val platformModule: Module =
    module {
        single<HttpClientEngine> { OkHttp.create() }
        single<Settings> {
            SharedPreferencesSettings(androidContext().getSharedPreferences(SETTINGS_NAME, Context.MODE_PRIVATE))
        }
    }
