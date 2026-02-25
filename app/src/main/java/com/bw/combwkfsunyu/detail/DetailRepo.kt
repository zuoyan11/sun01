package com.bw.combwkfsunyu.detail

import com.bw.combwkfsunyu.ApiService
import com.bw.combwkfsunyu.entity.CouponsEntity
import com.bw.combwkfsunyu.entity.DetailEntity
import com.bw.lib_base.Res
import com.bw.lib_http.BaseRepo
import com.bw.lib_http.HttpType
import com.bw.lib_http.NetworkFactory
import kotlinx.coroutines.flow.Flow
import retrofit2.http.Query
import javax.inject.Inject

class DetailRepo @Inject constructor():BaseRepo() {
    private val apiService by lazy { NetworkFactory.factory(HttpType.NONE).create(ApiService::class.java) }
    private val apiServices by lazy { NetworkFactory.factory(HttpType.TOKEN).create(ApiService::class.java) }
    fun getDetail(id:Int,type:String):Flow<Res<DetailEntity>>{
        return apiService.getDetail(id, type)
    }
    fun getCoupons(limit:String,page:String,type:String,productId:String):Flow<Res<CouponsEntity>>{
        return apiServices.getCoupons(limit, page, type, productId)
    }
}