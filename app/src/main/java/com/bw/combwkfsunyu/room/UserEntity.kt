package com.bw.combwkfsunyu.room

import android.util.Log
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "2307A")
data class UserEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name:String,
    val password:String,
    val role:Int
)
