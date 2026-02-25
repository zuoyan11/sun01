package com.bw.lib_base

data class Res<T>(
    val code: Int,
    val `data`: T,
    val message: String
)

