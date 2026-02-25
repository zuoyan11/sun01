package com.bw.lib_http

import com.google.gson.Gson
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody

open class BaseRepo {
    fun mapToBody(map:Map<String,Any>):RequestBody{
        val toJson= Gson().toJson(map)
        return RequestBody.create(" application/json".toMediaTypeOrNull(),toJson)
    }

    fun <T> objToBody(entity:T):RequestBody{
        val toJson = Gson().toJson(entity)
        return RequestBody.create(" application/json".toMediaTypeOrNull(),toJson)
    }
}