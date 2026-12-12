package com.tz.chitfund

import androidx.compose.ui.window.ComposeUIViewController
import com.tz.chitfund.core.config.AppConfig
import com.tz.chitfund.core.di.initKoin
import com.tz.chitfund.core.locale.LanguageStore
import org.koin.mp.KoinPlatform
import platform.UIKit.UIViewController

/** Called once from Swift at launch with the bundled flavour `env.properties` text. */
fun initKoinIos(
    envProperties: String,
    enableNetworkLogging: Boolean,
) {
    initKoin(AppConfig.fromProperties(envProperties), enableNetworkLogging)
}

@Suppress("FunctionName", "ktlint:standard:function-naming")
fun MainViewController(): UIViewController {
    val languageStore = KoinPlatform.getKoin().get<LanguageStore>()
    return ComposeUIViewController { App(languageStore) }
}
