package com.bw.combwkfsunyu.goods

import com.bw.lib_base.BaseViewModel
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class GoodsViewModel @Inject constructor(private val apiRepo: GoodsRepo):BaseViewModel<GoodsIntent>(){
    override fun handlerIntent(it: UiIntent) {
        when(it){
            is GoodsIntent.getGoods->{
                httpRequest(apiRepo.getGoods(it.cid,it.limit,it.page) as Flow<Res<Any>>)
            }
        }
    }
}