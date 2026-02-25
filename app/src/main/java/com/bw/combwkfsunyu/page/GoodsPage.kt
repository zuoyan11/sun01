package com.bw.combwkfsunyu.page

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.bw.combwkfsunyu.entity.GoodsItem
import com.bw.combwkfsunyu.goods.GoodsIntent
import com.bw.combwkfsunyu.goods.GoodsViewModel
import com.bw.lib_base.UiState
import kotlinx.coroutines.launch

@Composable
fun GoodsPage(navHostController: NavHostController,modifier: Modifier = Modifier, vm: GoodsViewModel = hiltViewModel()) {
    val list = remember {
        SnapshotStateList<GoodsItem>()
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
                        val entity=it.data as GoodsEntity
                        list.addAll(entity.list)
                    }
                }
            }
        }
        vm.sendIntent(GoodsIntent.getGoods(0,10,1))
    })
    Column(modifier = Modifier.padding(10.dp)) {
        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(list){
                PageItem(navHostController = navHostController, goodsItem = it)
            }
        }
    }
}

@Composable
fun PageItem(navHostController: NavHostController, goodsItem: GoodsItem) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp), onClick = {
            navHostController.navigate(RoutePath.DETAIL)
    }) {
        AsyncImage(model = goodsItem.image, contentDescription = "", modifier = Modifier.padding(10.dp))
        Text(text = goodsItem.storeName, maxLines = 2, fontWeight = FontWeight.Bold)
        Text(text = "￥${goodsItem.price}", color = Color.Red)
    }
}