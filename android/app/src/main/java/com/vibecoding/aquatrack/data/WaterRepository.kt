package com.vibecoding.aquatrack.data

import kotlinx.coroutines.flow.Flow

class WaterRepository(private val dao: WaterDao) {
    fun all(): Flow<List<WaterIntake>> = dao.getAll()
    fun totalBetween(start: Long, end: Long): Flow<Int> = dao.getTotalBetween(start, end)
    suspend fun add(amountMl: Int, timestamp: Long) {
        dao.insert(WaterIntake(amountMl = amountMl, timestamp = timestamp))
    }
    suspend fun remove(intake: WaterIntake) {
        dao.delete(intake)
    }
}
