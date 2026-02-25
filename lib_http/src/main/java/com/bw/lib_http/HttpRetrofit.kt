package com.bw.lib_http

import retrofit2.Retrofit

interface HttpRetrofit {
    fun createRetrofit(): Retrofit
}