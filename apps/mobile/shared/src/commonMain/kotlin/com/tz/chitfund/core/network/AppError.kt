package com.tz.chitfund.core.network

/** Errors surfaced to the app, mapped from the LLD 2.1 error envelope. */
sealed interface AppError {
    /** The server answered with an error envelope (`error.code` values are listed in LLD 9). */
    data class Api(
        val status: Int,
        val code: String,
        val message: String,
        val details: List<ApiErrorDetail>,
        val requestId: String?,
    ) : AppError

    /** The request did not reach the server or the connection failed. */
    data class Network(
        val cause: Throwable,
    ) : AppError

    /** The response could not be read as an LLD envelope. */
    data class Unexpected(
        val status: Int,
        val cause: Throwable,
    ) : AppError
}
