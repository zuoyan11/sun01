package com.bw.combwkfsunyu.order

import com.bw.combwkfsunyu.entity.OrderEntity
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import kotlinx.coroutines.flow.Flow

sealed class OrderIntent:UiIntent {
    data class getOrder(val type:String,val limit:Int,val page:Int):OrderIntent()
}