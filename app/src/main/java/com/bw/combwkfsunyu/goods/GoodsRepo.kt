package com.bw.combwkfsunyu.goods

import com.bw.combwkfsunyu.ApiService
import com.bw.combwkfsunyu.entity.GoodsEntity
import com.bw.lib_base.Res
import com.bw.lib_http.BaseRepo
import com.bw.lib_http.HttpType
import com.bw.lib_http.NetworkFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GoodsRepo @Inject constructor():BaseRepo() {
    private val apiService by lazy { NetworkFactory.factory(HttpType.NONE).create(ApiService::class.java) }
    fun getGoods(cid:Int,limit:Int,page:Int):Flow<Res<GoodsEntity>>{
        return apiService.getGoods(cid, limit, page)
    }
}