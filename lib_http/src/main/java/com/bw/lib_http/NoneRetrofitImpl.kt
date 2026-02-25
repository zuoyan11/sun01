package com.bw.lib_http

import com.zyj.retrofit.adapter.FlowCallAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NoneRetrofitImpl:BaseRetrofitImpl() {
    override fun createRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Cons.BASE_URL)
            .client(
                createHttp()
                    .addInterceptor { chain ->
                        chain.proceed(chain.request().newBuilder().addHeader("Authori-zation","9d3c4f9e2c774792b0dccf597906d83d")
                            .build())
                    }.build()
            )
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(FlowCallAdapterFactory.create())
            .build()
    }
}