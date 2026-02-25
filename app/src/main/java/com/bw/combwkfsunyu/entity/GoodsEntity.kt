package com.bw.combwkfsunyu.entity

data class GoodsEntity(
    val limit: Int,
    val list: List<GoodsItem>,
    val page: Int,
    val total: Int,
    val totalPage: Int
)

data class GoodsItem(
    val activity: String,
    val activityH5: Any,
    val cartNum: Any,
    val ficti: Int,
    val flatPattern: String,
    val id: Int,
    val image: String,
    val otPrice: Any,
    val price: String,
    val sales: Int,
    val stock: Int,
    val storeName: String,
    val unitName: String
)