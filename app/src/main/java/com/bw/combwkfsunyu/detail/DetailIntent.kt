package com.bw.combwkfsunyu.detail

import com.bw.lib_base.UiIntent

sealed class DetailIntent :UiIntent{
    data class getDetail(val id:Int,val type:String):DetailIntent()
    data class getCoupons(val limit:String,val page:String,val type:String,val productId:String):DetailIntent()
}