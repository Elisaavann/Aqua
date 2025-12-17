package com.vibecoding.aquatrack.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {
    @Insert
    suspend fun insert(intake: WaterIntake)

    @Delete
    suspend fun delete(intake: WaterIntake)

    @Query("SELECT * FROM water_intake ORDER BY timestamp DESC")
    fun getAll(): Flow<List<WaterIntake>>

    @Query("SELECT IFNULL(SUM(amountMl),0) FROM water_intake WHERE timestamp BETWEEN :start AND :end")
    fun getTotalBetween(start: Long, end: Long): Flow<Int>
}
