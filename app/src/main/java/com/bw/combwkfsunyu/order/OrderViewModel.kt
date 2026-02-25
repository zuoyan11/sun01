package com.bw.combwkfsunyu.order

import com.bw.lib_base.BaseViewModel
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class OrderViewModel @Inject constructor(private val apiRepo:OrderRepo):BaseViewModel<OrderIntent>(){
    override fun handlerIntent(it: UiIntent) {
        when(it){
            is OrderIntent.getOrder->{
                httpRequest(apiRepo.getOrder(it.type,it.limit,it.page) as Flow<Res<Any>>)
            }
        }
    }
}