package com.bw.combwkfsunyu.cart

import com.bw.combwkfsunyu.ApiService
import com.bw.combwkfsunyu.entity.CartEntity
import com.bw.lib_base.Res
import com.bw.lib_http.BaseRepo
import com.bw.lib_http.HttpType
import com.bw.lib_http.NetworkFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CartRepo @Inject constructor():BaseRepo() {
    private val apiService by lazy { NetworkFactory.factory(HttpType.TOKEN).create(ApiService::class.java) }
    fun getCart( isValid:String, limit:String, page:String):Flow<Res<CartEntity>>{
        return apiService.getCart(isValid, limit, page)
    }
}