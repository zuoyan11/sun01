package com.bw.combwkfsunyu.coupons

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.detail.DetailIntent
import com.bw.combwkfsunyu.detail.DetailViewModel
import com.bw.combwkfsunyu.entity.CouponsEntity
import com.bw.combwkfsunyu.entity.CouponsEntityItem
import com.bw.combwkfsunyu.entity.DetailEntity
import com.bw.combwkfsunyu.entity.ProductInfo
import com.bw.combwkfsunyu.page.DetailItem
import com.bw.lib_base.UiState
import kotlinx.coroutines.launch

@Composable
fun CouponsPage(navHostController: NavHostController,vm:DetailViewModel= hiltViewModel()) {
    val list = remember {
        SnapshotStateList<CouponsEntityItem>()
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
                        val entity=it.data as CouponsEntity
                        list.addAll(entity)
                    }
                }
            }
        }
        vm.sendIntent(DetailIntent.getCoupons("10","1","1","7",))
    })
    Column(modifier = Modifier.padding(10.dp)) {
        LazyVerticalGrid(columns = GridCells.Fixed(1)) {
            items(list){
                getCoupons(couponsEntityItem = it)
            }
        }
    }
}

@Composable
fun getCoupons(couponsEntityItem: CouponsEntityItem) {
    Row (modifier = Modifier.fillMaxWidth()){
        Image(painter = painterResource(id = R.drawable.img_1), contentDescription = "", modifier = Modifier.size(80.dp))
        Text(text = couponsEntityItem.name, fontSize = 22.sp)
    }
}