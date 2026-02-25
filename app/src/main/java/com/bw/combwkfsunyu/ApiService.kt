package com.bw.combwkfsunyu

import com.bw.combwkfsunyu.entity.CartEntity
import com.bw.combwkfsunyu.entity.CouponsEntity
import com.bw.combwkfsunyu.entity.DetailEntity
import com.bw.combwkfsunyu.entity.GoodsEntity
import com.bw.combwkfsunyu.entity.LoginEntity
import com.bw.combwkfsunyu.entity.LoginParam
import com.bw.combwkfsunyu.entity.OrderEntity
import com.bw.combwkfsunyu.entity.SendLoginCodeEntity
import com.bw.lib_base.Res
import kotlinx.coroutines.flow.Flow
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    //商品数据
    @GET("/api/front/products")
    fun getGoods(@Query("cid")cid:Int,@Query("limit")limit:Int,@Query("page")page:Int):Flow<Res<GoodsEntity>>
    //商品详情
    @GET("/api/front/product/detail/{id}")
    fun getDetail(@Path("id")id:Int,@Query("type")type:String):Flow<Res<DetailEntity>>
    //商品优惠券
    @GET("/api/front/coupons")
    fun getCoupons(@Query("limit")limit:String,@Query("page")page:String,@Query("type")type:String,@Query("productId")productId:String):Flow<Res<CouponsEntity>>
    //发送登录验证码
    @POST("/api/front/sendCode")
    fun sendLogCode(@Query("phone")phone:String):Flow<Res<SendLoginCodeEntity>>
    //验证码登录
    @POST("/api/front/login/mobile")
    fun login(@Body loginParam: LoginParam):Flow<Res<LoginEntity>>
    //购物车列表
    @GET("/api/front/cart/list")
    fun getCart(@Query("isValid")isValid:String,@Query("limit")limit:String,@Query("page")page:String):Flow<Res<CartEntity>>
    //订单
    @GET("/api/front/order/list")
    fun getOrder(@Query("type")type:String,@Query("limit")limit:Int,@Query("page")page:Int):Flow<Res<OrderEntity>>
}