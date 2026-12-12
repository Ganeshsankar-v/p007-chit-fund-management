package com.tz.chitfund.core.network

/** Outcome of an API call: either the `data` payload or a typed [AppError]. */
sealed interface AppResult<out T> {
    data class Success<T>(
        val data: T,
    ) : AppResult<T>

    data class Failure(
        val error: AppError,
    ) : AppResult<Nothing>
}
