package com.bw.combwkfsunyu.entity

class TypeEntity : ArrayList<TypeEntityItem>()

data class TypeEntityItem(
    val child: List<Child>,
    val extra: String,
    val id: Int,
    val name: String,
    val path: String,
    val pid: Int,
    val sort: Int,
    val status: Boolean,
    val type: Int,
    val url: String
)

data class Child(
    val extra: String,
    val id: Int,
    val name: String,
    val path: String,
    val pid: Int,
    val sort: Int,
    val status: Boolean,
    val type: Int,
    val url: String
)