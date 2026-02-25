package com.bw.combwkfsunyu.login

import com.bw.combwkfsunyu.ApiService
import com.bw.combwkfsunyu.entity.LoginEntity
import com.bw.combwkfsunyu.entity.LoginParam
import com.bw.combwkfsunyu.entity.SendLoginCodeEntity
import com.bw.lib_base.Res
import com.bw.lib_http.BaseRepo
import com.bw.lib_http.HttpType
import com.bw.lib_http.NetworkFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginRepo @Inject constructor():BaseRepo() {
    private val apiService by lazy { NetworkFactory.factory(HttpType.NONE).create(ApiService::class.java) }
    fun sendCode(phone:String):Flow<Res<SendLoginCodeEntity>>{
        return apiService.sendLogCode(phone)
    }
    fun login(loginParam: LoginParam):Flow<Res<LoginEntity>>{
        return apiService.login(loginParam)
    }
}