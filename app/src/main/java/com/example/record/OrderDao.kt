package com.example.record

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


@Dao
interface OrderDao {

    @Insert
    fun insertAll( order: Order)


    @Delete
    fun delete(order: Order)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    fun update(order: Order)


    @Query("SELECT * FROM `order`")
    fun getAll(): List<Order>
}