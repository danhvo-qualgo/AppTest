package com.vn.network.result

sealed class ApiResult<out T> {

    data class Success<out T>(val data: T) : ApiResult<T>()

    sealed class Error : ApiResult<Nothing>() {

        /** HTTP 401 Unauthorized */
        data class Unauthorized(val message: String? = null) : Error()

        /** HTTP 402 Payment Required */
        data class PaymentRequired(val message: String? = null) : Error()

        /** HTTP 403 Forbidden */
        data class Forbidden(val message: String? = null) : Error()

        /** HTTP 404 Not Found */
        data class NotFound(val message: String? = null) : Error()

        /** HTTP 500 Internal Server Error */
        data class InternalServerError(val message: String? = null) : Error()

        /** Other HTTP error codes not explicitly mapped */
        data class HttpError(val code: Int, val message: String? = null) : Error()

        /** Network or IO exception during API call */
        data class NetworkException(val throwable: Throwable) : Error()
    }
}

val ApiResult.Error.errorMessage: String
    get() = when (this) {
        is ApiResult.Error.Unauthorized -> message ?: "Unauthorized (401)"
        is ApiResult.Error.PaymentRequired -> message ?: "Payment Required (402)"
        is ApiResult.Error.Forbidden -> message ?: "Forbidden (403)"
        is ApiResult.Error.NotFound -> message ?: "Not Found (404)"
        is ApiResult.Error.InternalServerError -> message ?: "Internal Server Error (500)"
        is ApiResult.Error.HttpError -> message ?: "HTTP Error ($code)"
        is ApiResult.Error.NetworkException -> throwable.message ?: "Network Exception"
    }
