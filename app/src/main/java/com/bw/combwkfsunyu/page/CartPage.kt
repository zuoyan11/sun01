package com.bw.combwkfsunyu.page

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.bw.combwkfsunyu.cart.CartIntent
import com.bw.combwkfsunyu.cart.CartViewModel
import com.bw.combwkfsunyu.entity.CartEntity
import com.bw.combwkfsunyu.entity.CartItem
import com.bw.lib_base.UiState
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

@Composable
fun CartPage(navHostController: NavHostController,vm:CartViewModel= hiltViewModel()) {
    val list = remember {
        SnapshotStateList<CartItem>()
    }
    Row (modifier = Modifier.fillMaxWidth()){
        Text(text = "购物车数量")
        Text(text = "3", color = Color.Red)
    }
    LaunchedEffect(key1 = "", block = {
        launch {
            vm.state.collect{
                when(it){
                    UiState.Loading -> {

                    }
                    is UiState.OnError -> {
                        Log.e("TagA","列表请求失败${it.msg}")
                    }
                    is UiState.OnSuccess<*> -> {
                        Log.e("TagA","page${it.data}")
                        list.clear()
                        val entity = it.data as CartEntity
                        list.addAll(entity.list)
                    }
                }
            }
        }
        vm.sendIntent(CartIntent.getCart("true","10","1"))
    })
    Column(modifier = Modifier.padding(10.dp)) {
        LazyVerticalGrid(columns = GridCells.Fixed(1)) {
            items(list){
                CartItems(cartItem = it)
            }
        }
    }
}

@Composable
fun CartItems(cartItem: CartItem) {
    Card (modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)){
        Row {
            Checkbox(checked = false, onCheckedChange = {
                check(true)
            })
            AsyncImage(model = cartItem.image, contentDescription = "", modifier = Modifier
                .size(80.dp)
                .padding(10.dp))
            Column {
                Text(text = cartItem.storeName, maxLines = 1)
                Text(text = "￥${cartItem.price}", fontWeight = FontWeight.Bold, color = Color.Red)
                Row (modifier = Modifier.fillMaxWidth()){
                    Text(text = "-", fontSize = 22.sp)
                    Text(text = "${cartItem.cartNum}", fontSize = 22.sp)
                    Text(text = "+", fontSize = 22.sp)
                }
            }
        }

    }
}