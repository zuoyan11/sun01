package com.bw.combwkfsunyu.login

import com.bw.combwkfsunyu.entity.LoginParam
import com.bw.lib_base.UiIntent

sealed class LoginIntent:UiIntent{
    data class sendLoginCode(val phone:String):LoginIntent()
    data class Login(val loginParam: LoginParam):LoginIntent()
}