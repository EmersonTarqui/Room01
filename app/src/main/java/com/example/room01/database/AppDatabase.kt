package com.example.room01.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.room01.database.dao.UserDao
import com.example.room01.database.entities.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
}
