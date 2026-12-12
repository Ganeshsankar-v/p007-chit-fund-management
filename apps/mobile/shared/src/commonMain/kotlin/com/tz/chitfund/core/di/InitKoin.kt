package com.tz.chitfund.core.di

import com.tz.chitfund.core.config.AppConfig
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/** Starts Koin once per process with the shared and platform modules. */
fun initKoin(
    config: AppConfig,
    enableNetworkLogging: Boolean,
    appDeclaration: KoinAppDeclaration = {},
): KoinApplication =
    startKoin {
        appDeclaration()
        modules(coreModule(config, enableNetworkLogging), platformModule)
    }
