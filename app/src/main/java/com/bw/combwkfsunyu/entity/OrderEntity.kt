package com.bw.combwkfsunyu.entity

data class OrderEntity(
    val limit: Int,
    val list: List<OrderItem>,
    val page: Int,
    val total: Int,
    val totalPage: Int
)

data class OrderItem(
    val activityType: String,
    val bargainId: Int,
    val cartInfo: Any,
    val createTime: String,
    val deliveryId: Any,
    val deliveryName: Any,
    val deliveryType: Any,
    val id: Int,
    val offlinePayStatus: Any,
    val orderId: String,
    val orderInfoList: List<OrderInfo>,
    val orderStatus: String,
    val paid: Boolean,
    val payPostage: String,
    val payPrice: String,
    val payTime: Any,
    val pinkId: Int,
    val refundStatus: Int,
    val shippingType: Int,
    val status: Int,
    val statusPic: Any,
    val storeId: Int,
    val storeOrder: Any,
    val totalNum: Int,
    val type: Int,
    val verifyCode: String
)

data class OrderInfo(
    val attrId: Any,
    val cartNum: Int,
    val image: String,
    val isReply: Any,
    val price: String,
    val productId: Int,
    val sku: Any,
    val storeName: String
)