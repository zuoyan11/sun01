package com.bw.combwkfsunyu.page

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bw.combwkfsunyu.R
import com.bw.combwkfsunyu.RoutePath
import com.bw.combwkfsunyu.UserPage
import com.bw.combwkfsunyu.coupons.CouponsPage
import com.bw.combwkfsunyu.login.LoginPage
import com.bw.combwkfsunyu.order.OrderPage
import com.bw.combwkfsunyu.webview.WebViewPage

sealed class NavItem(val route:String,val title:String,val img:Int){
    data object HomePage:NavItem(RoutePath.HOME,"首页", R.drawable.baseline_home_24)
    data object TypePage:NavItem(RoutePath.TYPE,"商品分类", R.drawable.addc_24)
    data object CartPage:NavItem(RoutePath.CART,"购物车", R.drawable.baseline_shopping_cart_24)
    data object MinePage:NavItem(RoutePath.MINE,"我的", R.drawable.baseline_person_24)
}
@Composable
fun MainPage(navController: NavHostController) {
    val list= listOf(NavItem.HomePage,NavItem.TypePage,NavItem.CartPage,NavItem.MinePage)
    val stackEntryState by navController.currentBackStackEntryAsState()
    val destination=stackEntryState?.destination
    Scaffold(
        bottomBar = {
            if (destination?.hierarchy?.any {
                list.map { navItem ->
                    navItem.route
                }.contains(it.route)
                }==true){
                NavigationBar {
                    list.forEach {
                        NavigationBarItem(selected =false, onClick = {
                            navController.navigate(it.route)
                        }, icon = {
                            Icon(painter = painterResource(id = it.img), contentDescription ="", modifier = Modifier.size(30.dp) )
                        }, label = {
                            Text(text = it.title)
                        })
                    }
                }
            }
        }
    ) {
            NavHost(modifier = Modifier.padding(it),
                navController =navController ,
                startDestination = RoutePath.HOME,
                builder = {
                composable(RoutePath.TYPE){ TypePage(navHostController = navController)}
                composable(RoutePath.HOME){ HomePage(navHostController = navController) }
                composable(RoutePath.CART){ CartPage(navHostController = navController) }
                composable(RoutePath.MINE){ MinePage(navHostController = navController) }
                composable(RoutePath.DETAIL){ DetailPage(navHostController = navController) }
                composable(RoutePath.LOGIN){ LoginPage(navHostController = navController) }
                composable(RoutePath.WEBVIEW){ WebViewPage(navHostController = navController) }
                    composable(RoutePath.MAIN){ MainPage(navController = navController)}
                    composable(RoutePath.USER){ UserPage(navHostController = navController) }
                    composable(RoutePath.COUPONS){ CouponsPage(navHostController = navController)}
                    composable(RoutePath.ORDER){ OrderPage(navHostController = navController) }
            })
    }
}