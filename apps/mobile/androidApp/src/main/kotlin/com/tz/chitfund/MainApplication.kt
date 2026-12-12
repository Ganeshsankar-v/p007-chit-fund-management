package com.tz.chitfund

import android.app.Application
import com.tz.chitfund.core.config.AppConfig
import com.tz.chitfund.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(
            config = AppConfig.fromProperties(BuildConfig.ENV_PROPERTIES),
            enableNetworkLogging = BuildConfig.DEBUG,
        ) {
            androidContext(this@MainApplication)
        }
    }
}
