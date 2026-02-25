package com.bw.combwkfsunyu.room

import androidx.room.Insert
import androidx.room.OnConflictStrategy
import retrofit2.http.Query

interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun inster(userEntity: UserEntity):Long
}