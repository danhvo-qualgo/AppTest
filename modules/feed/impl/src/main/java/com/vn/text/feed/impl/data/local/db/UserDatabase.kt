package com.vn.text.feed.impl.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.vn.text.feed.impl.data.local.dao.UserDao
import com.vn.text.feed.impl.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
