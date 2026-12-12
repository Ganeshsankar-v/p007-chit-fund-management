package com.tz.chitfund.core.network

import com.tz.chitfund.core.config.AppConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/** JSON settings shared by the client: unknown fields (for example `meta`) are ignored. */
val apiJson: Json =
    Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

/**
 * Builds the app's [HttpClient]. The base URL comes from [AppConfig]; every request carries
 * `Accept-Language` from [languageTag] (LLD 2.1). Logging is installed only when [enableLogging]
 * is true (debug builds) and never prints the `Authorization` header.
 */
fun createHttpClient(
    engine: HttpClientEngine,
    config: AppConfig,
    languageTag: () -> String,
    enableLogging: Boolean,
): HttpClient =
    HttpClient(engine) {
        expectSuccess = false
        install(ContentNegotiation) { json(apiJson) }
        if (enableLogging) {
            install(Logging) {
                level = LogLevel.HEADERS
                sanitizeHeader { header -> header == HttpHeaders.Authorization }
            }
        }
        defaultRequest {
            url(config.apiBaseUrl)
            contentType(ContentType.Application.Json)
            headers.append(HttpHeaders.AcceptLanguage, languageTag())
        }
    }
