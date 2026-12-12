package com.tz.chitfund

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tz.chitfund.core.locale.LanguageStore
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val languageStore: LanguageStore by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent { App(languageStore) }
    }
}
