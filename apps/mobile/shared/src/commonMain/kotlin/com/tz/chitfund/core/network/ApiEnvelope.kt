package com.tz.chitfund.core.network

import kotlinx.serialization.Serializable

/** Success envelope (LLD 2.1): `{ "data": ..., "meta": { ... } }`. Only `data` is read here. */
@Serializable
data class SuccessEnvelope<T>(
    val data: T,
)

/** Error envelope (LLD 2.1): `{ "error": { "code", "message", "details"?, "requestId" } }`. */
@Serializable
data class ErrorEnvelope(
    val error: ErrorBody,
)

@Serializable
data class ErrorBody(
    val code: String,
    val message: String,
    val details: List<ApiErrorDetail> = emptyList(),
    val requestId: String? = null,
)

@Serializable
data class ApiErrorDetail(
    val field: String? = null,
    val code: String,
)
