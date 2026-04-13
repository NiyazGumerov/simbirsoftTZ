package ru.itis.dairy.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.itis.dairy.data.database.dao.PlanDAO
import ru.itis.dairy.data.database.entities.PlanEntity

@Database(
    entities = [PlanEntity::class],
    version = 1
)

abstract class InceptionDatabase : RoomDatabase() {
    abstract val planDAO: PlanDAO
}