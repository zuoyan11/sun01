package com.bw.combwkfsunyu.login

import com.bw.lib_base.BaseViewModel
import com.bw.lib_base.Res
import com.bw.lib_base.UiIntent
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginViewModel @Inject constructor(private val apiRepo: LoginRepo):BaseViewModel<LoginIntent>() {
    override fun handlerIntent(it: UiIntent) {
        when(it){
            is LoginIntent.sendLoginCode->{
                httpRequest(apiRepo.sendCode(it.phone) as Flow<Res<Any>>)
            }
            is LoginIntent.Login->{
                httpRequest(apiRepo.login(it.loginParam) as Flow<Res<Any>>)
            }
        }
    }
}