package ru.itis.dairy.data.repository.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.itis.dairy.data.repository.PlanRepositoryImpl
import ru.itis.dairy.domain.repository.PlanRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun providePlanRepository(impl: PlanRepositoryImpl): PlanRepository

}