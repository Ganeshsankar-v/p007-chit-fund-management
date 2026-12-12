package com.tz.chitfund.core.network

import com.tz.chitfund.core.config.AppConfig
import com.tz.chitfund.core.locale.AppLanguage
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.HttpRequestData
import io.ktor.client.request.HttpResponseData
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlinx.serialization.Serializable
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class ApiClientTest {
    @Serializable
    private data class Sample(
        val name: String,
    )

    private val config = AppConfig("https://api.example.invalid/api/v1/", AppLanguage.EN)
    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")
    private val requests = mutableListOf<HttpRequestData>()

    private fun client(
        language: String = "en",
        enableLogging: Boolean = false,
        handler: suspend MockRequestHandleScope.(HttpRequestData) -> HttpResponseData,
    ): ApiClient {
        val engine =
            MockEngine { request ->
                requests += request
                handler(request)
            }
        return ApiClient(createHttpClient(engine, config, { language }, enableLogging))
    }

    @Test
    fun successEnvelopeReturnsDataAndIgnoresMeta() =
        runTest {
            val api =
                client(language = "ta") {
                    respond("""{"data":{"name":"x"},"meta":{"requestId":"r-1"}}""", HttpStatusCode.OK, jsonHeaders)
                }

            val result = api.request<Sample> { url("sample") }

            assertEquals(AppResult.Success(Sample("x")), result)
            val sent = requests.single()
            assertEquals("https://api.example.invalid/api/v1/sample", sent.url.toString())
            assertEquals("ta", sent.headers[HttpHeaders.AcceptLanguage])
        }

    @Test
    fun errorEnvelopeMapsToApiError() =
        runTest {
            val body =
                """{"error":{"code":"COMMON_VALIDATION","message":"m","requestId":"r-2",""" +
                    """"details":[{"field":"phone","code":"INVALID"}]}}"""
            val api = client { respond(body, HttpStatusCode.BadRequest, jsonHeaders) }

            val result = api.request<Sample> { url("sample") }

            assertEquals(
                AppResult.Failure(
                    AppError.Api(
                        status = 400,
                        code = "COMMON_VALIDATION",
                        message = "m",
                        details = listOf(ApiErrorDetail(field = "phone", code = "INVALID")),
                        requestId = "r-2",
                    ),
                ),
                result,
            )
        }

    @Test
    fun errorEnvelopeWithoutOptionalFieldsUsesDefaults() =
        runTest {
            val api =
                client(enableLogging = true) {
                    respond(
                        """{"error":{"code":"AUTH_UNAUTHENTICATED","message":"m"}}""",
                        HttpStatusCode.Unauthorized,
                        jsonHeaders,
                    )
                }

            val error = assertIs<AppResult.Failure>(api.request<Sample> { url("sample") }).error

            assertEquals(AppError.Api(401, "AUTH_UNAUTHENTICATED", "m", emptyList(), null), error)
        }

    @Test
    fun malformedBodyMapsToUnexpected() =
        runTest {
            val api = client { respond("<html>oops</html>", HttpStatusCode.BadGateway) }

            val error = assertIs<AppResult.Failure>(api.request<Sample> { url("sample") }).error

            assertEquals(502, assertIs<AppError.Unexpected>(error).status)
        }

    @Test
    fun successStatusWithoutDataMapsToUnexpected() =
        runTest {
            val api = client { respond("""{"meta":{}}""", HttpStatusCode.OK, jsonHeaders) }

            val error = assertIs<AppResult.Failure>(api.request<Sample> { url("sample") }).error

            assertEquals(200, assertIs<AppError.Unexpected>(error).status)
        }

    @Test
    fun ioFailureMapsToNetwork() =
        runTest {
            val api = client { throw IOException("offline") }

            val error = assertIs<AppResult.Failure>(api.request<Sample> { url("sample") }).error

            // Coroutine stack-trace recovery may hand back a copy of the exception, so compare type and message.
            val cause = assertIs<IOException>(assertIs<AppError.Network>(error).cause)
            assertEquals("offline", cause.message)
        }
}
