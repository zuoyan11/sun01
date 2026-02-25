package com.bw.lib_http

import retrofit2.Retrofit

object NetworkFactory {
    lateinit var retrofit: Retrofit
    fun factory(httpType: HttpType):Retrofit{
        retrofit=when(httpType){
            HttpType.TOKEN -> {
                NoneRetrofitImpl().createRetrofit()
            }
            HttpType.NONE -> {
                TokenInterceptor().createRetrofit()
            }
        }
        return retrofit
    }
}