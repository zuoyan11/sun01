package com.bw.combwkfsunyu.goods

import com.bw.lib_base.UiIntent

sealed class GoodsIntent:UiIntent {
    data class getGoods(val cid:Int,val limit:Int,val page:Int):GoodsIntent()
}