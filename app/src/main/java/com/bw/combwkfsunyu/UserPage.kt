package com.bw.combwkfsunyu

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.blankj.utilcode.util.SPUtils
import com.blankj.utilcode.util.ToastUtils
import com.bw.combwkfsunyu.page.HomePage
import com.bw.combwkfsunyu.page.MainPage

@Composable
fun UserPage(navHostController: NavHostController) {
    var avatarUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val pictureSelectorLauncher= rememberLauncherForActivityResult(contract = ActivityResultContracts.StartActivityForResult()) {result ->
        if (result.resultCode==Activity.RESULT_OK){
            val data=result.data
            val seleectedImageUri=data?.data
            if (seleectedImageUri!=null){
                avatarUri=seleectedImageUri
            }
        }
    }
    Column(modifier = Modifier.fillMaxSize()) {
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "头像")
            Spacer(modifier = Modifier.width(250.dp))
            Image(painter = painterResource(id = R.drawable.img_4), contentDescription ="",
                Modifier
                    .size(40.dp)
                    .clickable(onClick = {
                        val intent =
                            Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                        pictureSelectorLauncher.launch(intent)
                    }), contentScale = ContentScale.Crop)
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "昵称")
            Spacer(modifier = Modifier.width(190.dp))
            Text(text = "15836870132")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "手机号码")
            Spacer(modifier = Modifier.width(160.dp))
            Text(text = "15836870132")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "ID号")
            Spacer(modifier = Modifier.width(220.dp))
            Text(text = "1183")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "密码")
            Spacer(modifier = Modifier.width(190.dp))
            Text(text = "点击修改密码")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "地址管理")
            Spacer(modifier = Modifier.width(190.dp))
            Text(text = "立即设置")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "资质证明")
            Spacer(modifier = Modifier.width(190.dp))
            Text(text = "点击查看")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "协议规则")
            Spacer(modifier = Modifier.width(190.dp))
            Text(text = "点击查看")
        }
        Row (modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)){
            Text(text = "账号注销")
            Spacer(modifier = Modifier.width(140.dp))
            Text(text = "注销后无法恢复")
        }
        Button(onClick = {
            ToastUtils.showLong("保存成功")
            SPUtils.getInstance().put("ktv","1")
            navHostController.navigate(RoutePath.HOME)
        }, modifier = Modifier.fillMaxWidth()) {

            Text(text = "保存修改")
        }
        Text(text = "退出登录", fontSize = 19.sp)
    }
}