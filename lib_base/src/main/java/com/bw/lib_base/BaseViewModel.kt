package com.bw.lib_base

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<uiIntent:UiIntent>:ViewModel() {
    private val channel=Channel<UiIntent>{Channel.UNLIMITED}
    private var _state=MutableStateFlow<UiState>(UiState.Loading)
    val state:StateFlow<UiState>
        get() = _state
    fun sendIntent(it:UiIntent){
        viewModelScope.launch {
            channel.send(it)
        }
    }
    init {
        viewModelScope.launch {
            channel.receiveAsFlow().collect{
                handlerIntent(it)
            }
        }
    }

    abstract fun handlerIntent(it: UiIntent)
    fun httpRequest(request:Flow<Res<Any>>){
        viewModelScope.launch {
            request.flowOn(Dispatchers.IO)
                .catch {
                    Log.e("TagA","网络请求失败${it.message}")
                }.collect{
                    if (it.code==200){
                        _state.value=UiState.OnSuccess(it.data)
                    }else{
                        _state.value=UiState.OnError(it.message)
                    }
                }
        }
    }
}