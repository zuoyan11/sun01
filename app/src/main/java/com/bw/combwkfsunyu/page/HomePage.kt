package com.bw.combwkfsunyu.page

import android.util.Log
import android.webkit.WebView.HitTestResult
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.entity.GoodsEntity
import com.bw.combwkfsunyu.entity.GoodsItem
import com.bw.combwkfsunyu.goods.GoodsIntent
import com.bw.combwkfsunyu.goods.GoodsViewModel
import com.bw.lib_base.UiState
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

@Composable
fun HomePage(navHostController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.padding(10.dp), label = {
            Text(text = "内容搜索")
        })
        GoodsPage(navHostController = navHostController)
    }
}

