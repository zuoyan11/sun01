package com.bw.combwkfsunyu.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.blankj.utilcode.util.SPUtils
import com.blankj.utilcode.util.ToastUtils
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.RoutePath
import com.bw.combwkfsunyu.page.MainPage
import java.util.TimerTask

@Composable
fun LoginPage(navHostController: NavHostController) {
    var verifyCode by remember {
        mutableStateOf("")
    }
    var phoneCode by remember {
        mutableStateOf("")
    }
    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "登录", fontWeight = FontWeight.Bold, fontSize = 22.sp)
        Spacer(modifier = Modifier.height(120.dp))
            OutlinedTextField(
                value = phoneCode,
                onValueChange = {
                    phoneCode=it
                },
                modifier = Modifier.padding(10.dp),
                label = {
                    Text(text = "请输入用户名")
                })
        Row (modifier = Modifier.fillMaxWidth()){
            OutlinedTextField(
                value = verifyCode,
                onValueChange = {
                    verifyCode=it
                },
                modifier = Modifier
                    .padding(10.dp)
                    .width(180.dp),
                label = {
                    Text(text = "请输入验证码")
                })
            Column {
                Spacer(modifier = Modifier.height(20.dp))
                Button(onClick = {
                    if (phoneCode.isEmpty()){
                        ToastUtils.showLong("内容不能为空")
                    }else if (!phoneCode.equals("15836870132")){
                        ToastUtils.showLong("用户名格式不正确")
                    }else{
                        ToastUtils.showLong("操作成功")
                        val randomCode=(100000..999999).random().toString()
                        verifyCode=randomCode
                    }
                }) {
                    Text(text = "获取验证码")
                }
            }

        }
        Row (modifier = Modifier.fillMaxWidth()){
            Checkbox(checked = true, onCheckedChange = {

            })
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = "我已阅读并同意", fontSize = 12.sp)
            Text(text = "《用户协议》", color = Color.Red, modifier = Modifier.clickable {
                navHostController.navigate(RoutePath.WEBVIEW)
            }, fontSize = 12.sp)
            Text(text = "和", fontSize = 12.sp)
            Text(text = "《隐私协议》", color = Color.Red, modifier = Modifier.clickable {
                navHostController.navigate(RoutePath.WEBVIEW)
            }, fontSize = 12.sp)

        }
        Button(onClick = {
            if (verifyCode.isEmpty()||phoneCode.isEmpty()){
                ToastUtils.showLong("内容不能为空")
            }else
            if (!phoneCode.equals("15836870132")){
                ToastUtils.showLong("用户名格式不正确")
            }else{
                ToastUtils.showLong("登录成功")
                SPUtils.getInstance().put("ccdd","1")
                navHostController.navigate(RoutePath.HOME)
            }


        }) {
            Text(text = "立即登录")
        }
        
    }
}