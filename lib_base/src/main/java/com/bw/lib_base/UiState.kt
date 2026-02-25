package com.bw.lib_base

sealed class UiState {
    data class OnSuccess<T>(val data:T):UiState()
    data class OnError(val msg:String):UiState()
    data object Loading:UiState()
}