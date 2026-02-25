package com.bw.combwkfsunyu.order

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.bw.combwkfsunyu.RoutePath
import com.bw.combwkfsunyu.entity.GoodsEntity
import com.bw.combwkfsunyu.entity.OrderEntity
import com.bw.combwkfsunyu.entity.OrderInfo
import com.bw.combwkfsunyu.entity.OrderItem
import com.bw.combwkfsunyu.goods.GoodsIntent
import com.bw.combwkfsunyu.page.PageItem
import com.bw.lib_base.UiState
import kotlinx.coroutines.launch

@Composable
fun OrderPage(navHostController: NavHostController,vm:OrderViewModel= hiltViewModel()) {
    val list = remember {
        SnapshotStateList<OrderItem>()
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
                        val entity = it.data as OrderEntity
                        list.addAll(entity.list)
                    }
                }
            }
        }
        vm.sendIntent(OrderIntent.getOrder("0",20,1))
    })
    Column(modifier = Modifier.padding(10.dp)) {
        LazyVerticalGrid(columns = GridCells.Fixed(1)) {
            items(list){
                OrderItems(orderInfo = it)
            }
        }
    }
}

@Composable
fun OrderItems(orderInfo: OrderItem) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)
    ) {
        Text(text = orderInfo.orderStatus, maxLines = 2, fontWeight = FontWeight.Bold)
    }
}