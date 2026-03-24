package com.cricket.crickherostask.core.network

import com.cricket.crickherostask.core.common.AppError
import com.cricket.crickherostask.core.common.AppLog
import com.google.gson.JsonSyntaxException
import com.google.gson.stream.MalformedJsonException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.SerializationException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException

/**
 * A centralized handler for network operations that encapsulates error management
 * and maps API responses to application-level results.
 */
object ApiHandler {

    private const val TAG = "ApiHandler"

    /**
     * Executes a suspending network call and wraps the result in a [Flow] of [Result].
     * Handles common exceptions and maps non-success HTTP codes to [AppError].
     *
     * @param T The type of the API response body.
     * @param R The desired domain/UI type to map the response to.
     * @param apiCall The suspending Retrofit call returning a [Response].
     * @param mapper A lambda to map the response body from [T] to [R].
     */
    fun <T, R> safeApiCall(
        apiCall: suspend () -> Response<T>,
        mapper: (T) -> R
    ): Flow<Result<R>> = flow {
        try {
            val response = apiCall()

            if (response.isSuccessful) {
                val body = try {
                    response.body()
                } catch (e: Exception) {
                    AppLog.e(TAG, "Body parsing failed: ${e.localizedMessage}")
                    emit(Result.failure(handleProcessingException(e)))
                    return@flow
                }

                if (body != null) {
                    try {
                        val mappedResult = mapper(body)
                        emit(Result.success(mappedResult))
                    } catch (e: Exception) {
                        AppLog.e(TAG, "Mapping error: ${e.localizedMessage}")
                        emit(Result.failure(AppError.MappingError))
                    }
                } else {
                    AppLog.e(TAG, "Success response but body is null")
                    emit(Result.failure(AppError.UnknownError("Null body in success response")))
                }

            } else {
                val error = mapToError(response)
                AppLog.e(TAG, "API call failed with code ${response.code()}: ${error.message}")
                emit(Result.failure(error))
            }

        }

        catch (e: SocketTimeoutException) {
            AppLog.e(TAG, "Request timed out: ${e.localizedMessage}")
            emit(Result.failure(AppError.Timeout))

        } catch (e: JsonSyntaxException) {
            emit(Result.failure(AppError.ParsingError("Sorry we have no data to show")))
        }

        catch (e: MalformedJsonException) {
            emit(Result.failure(AppError.ParsingError("Sorry we have no data to show")))
        }
        catch (e: SerializationException) {
            AppLog.e(TAG, "Serialization error: ${e.localizedMessage}")
            emit(Result.failure(AppError.ParsingError(e.message)))

        } catch (e: IOException) {
            AppLog.e(TAG, "Network connection error: ${e.localizedMessage}")
            emit(Result.failure(AppError.NetworkError))

        } catch (e: Exception) {
            AppLog.e(TAG, "Unexpected error in safeApiCall: ${e.localizedMessage}")
            emit(Result.failure(AppError.UnknownError(e.message)))
        }
    }

    /**
     * Specifically handles exceptions related to data parsing.
     */
    private fun handleProcessingException(e: Exception): AppError {
        return when (e) {
            is JsonSyntaxException, is MalformedJsonException, is SerializationException -> {
                AppError.ParsingError(e.message)
            }
            else -> {
                AppError.UnknownError(e.message)
            }
        }
    }

    /**
     * Maps HTTP error codes and body to a structured [AppError].
     */
    private fun <T> mapToError(response: Response<T>): AppError {
        val code = response.code()
        val errorBodyString = try {
            response.errorBody()?.string()
        } catch (e: Exception) {
            null
        }

        return when (code) {
            401 -> AppError.Unauthorized
            429 -> AppError.RateLimitExceeded
            404 -> {
                if (!errorBodyString.isNullOrBlank()) {
                    AppError.ApiError(code, errorBodyString)
                } else {
                    AppError.NotFound
                }
            }
            in 500..599 -> AppError.ServerError
            else -> {
                AppError.ApiError(
                    code = code,
                    errorMessage = errorBodyString
                )
            }
        }
    }
}
