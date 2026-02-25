package com.bw.combwkfsunyu.entity

data class CartEntity(
    val limit: Int,
    val list: List<CartItem>,
    val page: Int,
    val total: Int,
    val totalPage: Int
)

data class CartItem(
    val attrId: Int,
    val attrStatus: Boolean,
    val cartNum: Int,
    val id: Int,
    val image: String,
    val price: String,
    val productAttrUnique: String,
    val productId: Int,
    val stock: Int,
    val storeName: String,
    val suk: String,
    val vipPrice: Any
)