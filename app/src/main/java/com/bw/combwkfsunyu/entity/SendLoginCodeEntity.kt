package com.bw.combwkfsunyu.entity

data class SendLoginCodeEntity(
    val content: String,
    val mobile: String,
    val `param`: Any,
    val template: Int,
    val token: Any,
    val uid: Any
)