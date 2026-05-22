package com.vn.network.repository

import com.vn.network.result.ApiResult
import retrofit2.HttpException

abstract class BaseNetworkRepository {

    protected suspend fun <T> safeApiCall(call: suspend () -> T): ApiResult<T> =
        try {
            ApiResult.Success(call())
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val message = errorBody ?: e.message()
            when (e.code()) {
                401 -> ApiResult.Error.Unauthorized(message)
                402 -> ApiResult.Error.PaymentRequired(message)
                403 -> ApiResult.Error.Forbidden(message)
                404 -> ApiResult.Error.NotFound(message)
                500 -> ApiResult.Error.InternalServerError(message)
                else -> ApiResult.Error.HttpError(e.code(), message)
            }
        } catch (e: Throwable) {
            ApiResult.Error.NetworkException(e)
        }
}
