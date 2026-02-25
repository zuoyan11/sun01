package com.bw.combwkfsunyu.entity

class CouponsEntity : ArrayList<CouponsEntityItem>()

data class CouponsEntityItem(
    val day: Int,
    val fixedTime: Boolean,
    val id: Int,
    val isFixedTime: Boolean,
    val isLimited: Boolean,
    val isUse: Boolean,
    val lastTotal: Int,
    val limited: Boolean,
    val minPrice: String,
    val money: String,
    val name: String,
    val primaryKey: String,
    val receiveEndTime: String,
    val receiveStartTime: String,
    val type: Int,
    val useEndTimeStr: String,
    val useStartTimeStr: String,
    val useType: Int
)