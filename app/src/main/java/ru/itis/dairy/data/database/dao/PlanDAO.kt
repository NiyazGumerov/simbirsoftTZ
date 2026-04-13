package ru.itis.dairy.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.itis.dairy.data.database.entities.PlanEntity

@Dao
interface PlanDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePlan(plan: PlanEntity)

    @Query("SELECT * FROM plans WHERE id = :id")
    suspend fun getPlanById(id: Long): PlanEntity?

    @Query("SELECT * FROM plans WHERE date_start > :timestamp AND date_finish < :timestamp + 86400")
    suspend fun getPlansByDate(timestamp: Long): List<PlanEntity>?

}