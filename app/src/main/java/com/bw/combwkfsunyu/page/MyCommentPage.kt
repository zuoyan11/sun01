package com.bw.combwkfsunyu.page

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.bw.combwkfsunyu.R

data class Comment(val nickname:String,val comment:String,val image:Int,val time:String)

@Composable
fun MyCommentPage(modifier: Modifier = Modifier) {
    Column(modifier = Modifier.height(140.dp).fillMaxWidth()) {
        val list= mutableListOf<Comment>()
        list.add(Comment("6**3","sddsdsdsdss",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("王**国","啊实打实大",R.drawable.img,"2025-11-02 18:40:00"))
        list.add(Comment("d**3","水电费水电费",R.drawable.img,"2025-10-12 15:14:31"))
        list.add(Comment("萨**坤","我是啊c，准备起飞",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("z**g","小鹿",R.drawable.img,"2025-09-28 14:11:25"))
        list.add(Comment("c**4","qq",R.drawable.img,"2025-09-28 11:05:01"))
        list.add(Comment("白**","男孩子带上都美美哒",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("李**","傻逼",R.drawable.img,"2025-09-27 10:16:52"))
        list.add(Comment("白**","男孩子带上都变得好看了哦",R.drawable.img,"2025-09-27 09:26:21"))
        list.add(Comment("白**","打啊是",R.drawable.img,"2025-09-27 09:25:04"))
        list.add(Comment("牛**","123",R.drawable.img,"2025-09-27 09:20:39"))
        list.add(Comment("张**","这个摆件挺好看",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("4**a","商品第二次评价",R.drawable.img,"2025-09-26 13:37:36"))
        list.add(Comment("张**","大萨达萨达萨达",R.drawable.img,"2025-09-26 11:26:32"))
        list.add(Comment("夏**含","这个摆件挺好看",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("章**楠","11111",R.drawable.img,"2025-11-21 15:19:57"))
        list.add(Comment("爱**猫","很不错",R.drawable.img,"2025-09-07 20:15:04"))
        list.add(Comment("白**","真的很好用，男孩子带上都可以变得美美的",R.drawable.img,"2025-09-05 14:51:09"))
        list.add(Comment("章**楠","测试评论66",R.drawable.img,"2025-09-05 11:05:03"))

        LazyVerticalStaggeredGrid(columns = StaggeredGridCells.Fixed(1), content = {
            items(list){
                Commentpacd(comment = it)
            }
        })
    }

}

@Composable
fun Commentpacd(comment:Comment) {
    Column (modifier = Modifier.fillMaxWidth()){
        Row (modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()){
            AsyncImage(model = comment.image, contentDescription = "", modifier = Modifier.size(30.dp))
            Column {
                Text(text = comment.nickname)
                Text(text = comment.comment)
            }
        }
        Spacer(modifier = Modifier.width(15.dp))
        Row (modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()){
            Column {
                Text(text = comment.nickname)
                Text(text = comment.comment)
            }
            AsyncImage(model = comment.image, contentDescription = "", modifier = Modifier.size(30.dp))
        }
    }

}
