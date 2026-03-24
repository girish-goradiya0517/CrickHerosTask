package com.cricket.crickherostask.core.common

/**
 * Custom error hierarchy for the application.
 * All exceptions from network or data layers are mapped to these types.
 */
sealed class AppError(message: String? = null) : Throwable(message) {

    // 🌐 Network related errors
    data object NetworkError : AppError("No internet connection")
    data object Timeout : AppError("Connection timed out")

    // 🔐 HTTP status code errors
    data object Unauthorized : AppError("Unauthorized access")
    data object RateLimitExceeded : AppError("Server not responding")
    data object NotFound : AppError("Resource not found")
    data object ServerError : AppError("Server internal error")

    /**
     * Represents an error returned by the API with a specific status code and message.
     */
    data class ApiError(
        val code: Int,
        val errorMessage: String? = null
    ) : AppError(errorMessage ?: "API Error (Code: $code)")

    // 🔥 Data processing issues
    /**
     * Represents an error while parsing the API response (e.g., malformed JSON).
     */
    data class ParsingError(val parsingMessage: String? = null) : AppError(parsingMessage ?: "Data format or parsing error")
    
    data object MappingError : AppError("Data mapping error")

    /**
     * Represents any unexpected error.
     */
    data class UnknownError(val errorMsg: String? = null) : AppError(errorMsg ?: "Unknown error")

    /**
     * Converts the [AppError] into a [UiText] for display in the UI.
     */
    fun toUiText(): UiText {
        return when (this) {
            is NetworkError ->
                UiText.DynamicString("No internet connection. Please check your network.")

            is Timeout ->
                UiText.DynamicString("Request timed out. Please try again.")

            is Unauthorized ->
                UiText.DynamicString("Session expired. Please log in again.")

            is NotFound ->
                UiText.DynamicString("The requested content was not found.")

            is ServerError ->
                UiText.DynamicString("Server is currently unavailable. Please try again later.")

            is ApiError ->
                UiText.DynamicString(errorMessage ?: "Something went wrong. (Code: $code)")

            is RateLimitExceeded ->
                UiText.DynamicString("Server not responding. Please try again later.")

            is ParsingError ->
                UiText.DynamicString(parsingMessage ?: "Data format error. Please try again later.")

            is MappingError ->
                UiText.DynamicString("Something went wrong while processing data.")

            is UnknownError ->
                UiText.DynamicString(errorMsg ?: "An unexpected error occurred.")
        }
    }
}
