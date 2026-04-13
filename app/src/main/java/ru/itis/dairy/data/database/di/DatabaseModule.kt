package ru.itis.dairy.data.database.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import ru.itis.dairy.data.database.InceptionDatabase
import ru.itis.dairy.data.database.dao.PlanDAO
import ru.itis.dairy.data.repository.di.IoDispatcher
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DATABASE_NAME = "InceptionDB"

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        @IoDispatcher ioDispatcher: CoroutineDispatcher
    ): InceptionDatabase {
        return Room.databaseBuilder(context, InceptionDatabase::class.java, DATABASE_NAME)
            .build()
    }

    @Provides
    @Singleton
    fun providePlanDAO(database: InceptionDatabase): PlanDAO {
        return database.planDAO
    }

}
