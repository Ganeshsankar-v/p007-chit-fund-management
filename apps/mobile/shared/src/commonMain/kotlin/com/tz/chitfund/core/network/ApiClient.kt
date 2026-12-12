package com.tz.chitfund.core.network

import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.request
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.io.IOException
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.serializer

/** Sends a request and maps the LLD 2.1 envelope to an [AppResult]. */
class ApiClient(
    val httpClient: HttpClient,
) {
    suspend fun <T> request(
        serializer: KSerializer<T>,
        block: HttpRequestBuilder.() -> Unit,
    ): AppResult<T> {
        val response =
            try {
                httpClient.request(block)
            } catch (e: IOException) {
                return AppResult.Failure(AppError.Network(e))
            }
        val status = response.status.value
        val body = response.bodyAsText()
        return try {
            if (response.status.isSuccess()) {
                AppResult.Success(apiJson.decodeFromString(SuccessEnvelope.serializer(serializer), body).data)
            } else {
                val error = apiJson.decodeFromString(ErrorEnvelope.serializer(), body).error
                AppResult.Failure(
                    AppError.Api(
                        status = status,
                        code = error.code,
                        message = error.message,
                        details = error.details,
                        requestId = error.requestId,
                    ),
                )
            }
        } catch (e: SerializationException) {
            AppResult.Failure(AppError.Unexpected(status, e))
        }
    }

    suspend inline fun <reified T> request(noinline block: HttpRequestBuilder.() -> Unit): AppResult<T> =
        request(serializer<T>(), block)
}
