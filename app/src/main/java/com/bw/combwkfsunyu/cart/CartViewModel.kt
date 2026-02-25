package com.bw.combwkfsunyu.cart

import com.bw.lib_base.BaseViewModel
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(private val apiRepo:CartRepo):BaseViewModel<CartIntent>(){
    override fun handlerIntent(it: UiIntent) {
        when(it){
            is CartIntent.getCart->{
                httpRequest(apiRepo.getCart(it.isValid,it.limit,it.page) as Flow<Res<Any>>)
            }
        }
    }
}