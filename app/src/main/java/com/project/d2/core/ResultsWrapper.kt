package com.project.d2.core

sealed class ResultsWrapper<out T> {
    data class OnSuccess<out T>(val data: T): ResultsWrapper<T>()
    data class OnFailure(val errorMessage: Throwable): ResultsWrapper<Nothing>()
    data object Loading: ResultsWrapper<Nothing>()
}