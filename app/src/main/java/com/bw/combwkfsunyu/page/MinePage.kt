package com.bw.combwkfsunyu.page

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.blankj.utilcode.util.SPUtils
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.RoutePath

@Composable
fun MinePage(navHostController: NavHostController) {
    val ccdds = SPUtils.getInstance().getString("ccdd")


    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .height(100.dp)
            .background(color = Color.Red)
            .fillMaxWidth()
            .padding(10.dp)) {
            Row (modifier = Modifier
                .height(150.dp)
                .fillMaxWidth()
                .padding(10.dp)){
                if (ccdds.isEmpty()){
//                AsyncImage(model = painterResource(id = R.drawable.img_3), contentDescription ="")
                    Image(painter = painterResource(id = R.drawable.img_3), contentDescription = "")
                    Text(text = "请点击登录", fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.clickable {
                        navHostController.navigate(RoutePath.LOGIN)
                    })
                }else{
//                AsyncImage(model = painterResource(id = R.drawable.img_4), contentDescription ="")
                    val ktv = SPUtils.getInstance().getString("ktv")
                    if (ktv.isEmpty()){
                        Image(painter = painterResource(id = R.drawable.img_4), contentDescription = "", modifier = Modifier.clickable {
                            navHostController.navigate(RoutePath.USER)
                        })
                    }else{
                        Image(painter = painterResource(id = R.drawable.img_10), contentDescription = "", modifier = Modifier.clickable {
                            navHostController.navigate(RoutePath.USER)
                        })
                    }

                    Text(text = "15836870132", color = Color.White, fontWeight = FontWeight.Bold)
                }

        } 
        }
             Row (modifier = Modifier
                 .fillMaxWidth()
                 .background(color = Color.Red)){
                Column (modifier = Modifier.height(60.dp)){
                    Text(text = "0.0", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                    Text(text = "余额", color = Color.Gray)
                }
                Spacer(modifier = Modifier.width(60.dp))
                Column (modifier = Modifier.height(60.dp)){
                    Text(text = "0", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                    Text(text = "积分", color = Color.Gray)
                }
                Spacer(modifier = Modifier.width(60.dp))
                Column (modifier = Modifier.height(60.dp).clickable {
                    navHostController.navigate(RoutePath.COUPONS)
                }){
                    Text(text = "4", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                    Text(text = "优惠券", color = Color.Gray)
                }
                Spacer(modifier = Modifier.width(60.dp))
                Column (modifier = Modifier.height(60.dp)){
                    Text(text = "0", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                    Text(text = "收藏", color = Color.Gray)
                }
            }
        Text(text = "订单中心", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 22.sp, modifier = Modifier.clickable {
            navHostController.navigate(RoutePath.ORDER)
        })
        Row (modifier = Modifier
            .fillMaxWidth()){
            Column (modifier = Modifier.height(80.dp).padding(5.dp)){
                Image(painter = painterResource(id = R.drawable.img_5), contentDescription = "",Modifier.size(40.dp))
                Text(text = "待付款", color = Color.Black, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column (modifier = Modifier.height(80.dp).padding(5.dp)){
                Image(painter = painterResource(id = R.drawable.img_6), contentDescription = "",Modifier.size(40.dp))
                Text(text = "代发货", color = Color.Black, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column (modifier = Modifier.height(80.dp).padding(5.dp)){
                Image(painter = painterResource(id = R.drawable.img_7), contentDescription = "",Modifier.size(40.dp))
                Text(text = "待收货", color = Color.Black, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column (modifier = Modifier.height(80.dp).padding(5.dp)){
                Image(painter = painterResource(id = R.drawable.img_8), contentDescription = "",Modifier.size(40.dp))
                Text(text = "待评价", color = Color.Black, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Column (modifier = Modifier.height(80.dp).padding(5.dp)){
                Image(painter = painterResource(id = R.drawable.img_9), contentDescription = "",Modifier.size(40.dp))
                Text(text = "售后/退款", color = Color.Black, fontSize = 16.sp)
            }
        }
    }
}