package com.shaalevikas.app.utils

sealed interface ResultState<out T> {
    data object Idle : ResultState<Nothing>
    data object Loading : ResultState<Nothing>
    data class Success<T>(val data: T) : ResultState<T>
    data class Error(val message: String) : ResultState<Nothing>
}

fun <T> Result<T>.messageOr(default: String): String =
    exceptionOrNull()?.message?.takeIf { it.isNotBlank() } ?: default
