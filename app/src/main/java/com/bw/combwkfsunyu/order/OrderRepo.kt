package com.bw.combwkfsunyu.order

import com.bw.combwkfsunyu.ApiService
import com.bw.combwkfsunyu.entity.OrderEntity
import com.bw.lib_base.Res
import com.bw.lib_http.BaseRepo
import com.bw.lib_http.HttpType
import com.bw.lib_http.NetworkFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderRepo @Inject constructor():BaseRepo() {
    private val apiService by lazy { NetworkFactory.factory(HttpType.NONE).create(ApiService::class.java) }
    fun getOrder( type:String, limit:Int, page:Int):Flow<Res<OrderEntity>>{
        return apiService.getOrder(type, limit, page)
    }
}