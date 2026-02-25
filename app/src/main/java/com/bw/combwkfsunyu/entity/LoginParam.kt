package com.bw.combwkfsunyu.entity

data class LoginParam(
    val captcha: String,
    val phone: String,
    val spread_spid: Int
)