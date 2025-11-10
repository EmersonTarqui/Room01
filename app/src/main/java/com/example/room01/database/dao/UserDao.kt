package com.example.room01.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.room01.database.entities.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM tabela_users ORDER BY age ASC")
    fun getAll(): List<User>

    @Insert
    fun inserir(user: User)

}