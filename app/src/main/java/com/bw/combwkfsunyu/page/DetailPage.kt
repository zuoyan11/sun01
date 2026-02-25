package com.bw.combwkfsunyu.page

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.blankj.utilcode.util.SPUtils
import com.blankj.utilcode.util.ToastUtils
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.RoutePath
import com.bw.combwkfsunyu.coupons.CouponsPage
import com.bw.combwkfsunyu.detail.DetailIntent
import com.bw.combwkfsunyu.detail.DetailViewModel
import com.bw.combwkfsunyu.entity.CouponsEntity
import com.bw.combwkfsunyu.entity.CouponsEntityItem
import com.bw.combwkfsunyu.entity.DetailEntity
import com.bw.combwkfsunyu.entity.GoodsEntity
import com.bw.combwkfsunyu.entity.ProductInfo
import com.bw.combwkfsunyu.entity.ProductValue
import com.bw.combwkfsunyu.goods.GoodsIntent
import com.bw.lib_base.UiState
import kotlinx.coroutines.launch

@Composable
fun DetailPage(navHostController: NavHostController,vm:DetailViewModel= hiltViewModel()) {
    val list = remember {
        SnapshotStateList<ProductInfo>()
    }

    LaunchedEffect(key1 = "", block = {
        launch {
            vm.state.collect{
                when(it){
                    UiState.Loading -> {}
                    is UiState.OnError -> {
                        Log.e("TagA","列表请求失败${it.msg}")
                    }
                    is UiState.OnSuccess<*> -> {
                        Log.e("TagA","page${it.data}")
                        list.clear()
                        list.add((it.data as DetailEntity).productInfo)
                    }
                }
            }
        }
        vm.sendIntent(DetailIntent.getDetail(8,"normal"))
    })

    Column(modifier = Modifier.padding(10.dp)) {
        LazyVerticalGrid(columns = GridCells.Fixed(1)) {
            items(list){
                DetailItem(productInfo = it, navHostController = navHostController)
            }
        }
    }
}

@Composable
fun DetailItem(productInfo: ProductInfo,navHostController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row (modifier = Modifier.fillMaxWidth()){
            Text(text = "商品", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Gray)
            Spacer(modifier = Modifier.width(30.dp))
            Text(text = "评价", fontWeight = FontWeight.Bold, fontSize = 18.sp,color = Color.Gray)
            Spacer(modifier = Modifier.width(30.dp))
            Text(text = "推荐", fontWeight = FontWeight.Bold, fontSize = 18.sp,color = Color.Gray)
            Spacer(modifier = Modifier.width(30.dp))
            Text(text = "详情", fontWeight = FontWeight.Bold, fontSize = 18.sp,color = Color.Gray)
        }
        Text(text = productInfo.storeName, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(10.dp))
        AsyncImage(model = productInfo.image, contentDescription = "", modifier = Modifier.size(100.dp))
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "￥${productInfo.price}", color = Color.Red)
        Row (modifier = Modifier.fillMaxWidth()){
            Text(text = "原价:${productInfo.price}", color = Color.Gray)
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = "现价:${productInfo.otPrice}", color = Color.Gray)
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = "库存:${productInfo.sales}", color = Color.Gray)
        }

        MyCommentPage()
        Button(onClick = {
            val ccdd = SPUtils.getInstance().getString("ccdd")
            if (ccdd.isEmpty()){
                navHostController.navigate(RoutePath.LOGIN)
            }else{
                ToastUtils.showLong("操作成功")
            }
        }) {
            Text(text = "加入购物车")
        }
        Text(text = "优品推荐", fontWeight = FontWeight.Bold)
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp), onClick = {
            navHostController.navigate(RoutePath.DETAIL)
        }) {
            AsyncImage(model = R.drawable.img_12, contentDescription = "", modifier = Modifier.padding(10.dp))
            Text(text = "车载小鹿首饰架摆件鹿角树形耳钉首饰展示架耳环架手链饰品收纳首饰挂件 白色", maxLines = 2, fontWeight = FontWeight.Bold)
            Text(text = "￥${13.00}", color = Color.Red)
        }
    }
}

