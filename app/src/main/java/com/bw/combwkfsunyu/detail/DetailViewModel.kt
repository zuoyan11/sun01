package com.bw.combwkfsunyu.detail

import com.bw.lib_base.BaseViewModel
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val apiRepo:DetailRepo):BaseViewModel<DetailIntent>(){
    override fun handlerIntent(it: UiIntent) {
        when(it){
            is DetailIntent.getDetail->{
                httpRequest(apiRepo.getDetail(it.id,it.type) as Flow<Res<Any>>)
            }
            is DetailIntent.getCoupons->{
                httpRequest(apiRepo.getCoupons(it.limit,it.page,it.type,it.productId) as Flow<Res<Any>>)
            }

        }
    }
}