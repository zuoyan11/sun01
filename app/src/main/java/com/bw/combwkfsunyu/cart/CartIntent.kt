package com.bw.combwkfsunyu.cart

import com.bw.lib_base.UiIntent

sealed class CartIntent :UiIntent{
    data class getCart(val isValid:String,val limit:String,val page:String):CartIntent()
}