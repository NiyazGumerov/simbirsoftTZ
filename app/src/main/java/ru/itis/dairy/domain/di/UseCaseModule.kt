package ru.itis.dairy.domain.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import ru.itis.dairy.domain.GetPlanByIdUseCase
import ru.itis.dairy.domain.GetPlanByIdUseCaseImpl
import ru.itis.dairy.domain.GetPlansByDateUseCase
import ru.itis.dairy.domain.GetPlansByDateUseCaseImpl
import ru.itis.dairy.domain.SavePlanUseCase
import ru.itis.dairy.domain.SavePlanUseCaseImpl

@Module
@InstallIn(ViewModelComponent::class)
interface UseCaseModule {

    @Binds
    @ViewModelScoped
    fun provideGetPlansByDateUseCaseImpl(impl: GetPlansByDateUseCaseImpl): GetPlansByDateUseCase

    @Binds
    @ViewModelScoped
    fun provideSavePlanUseCaseImpl(impl: SavePlanUseCaseImpl): SavePlanUseCase

    @Binds
    @ViewModelScoped
    fun provideGetPlanByIdUseCase(impl: GetPlanByIdUseCaseImpl): GetPlanByIdUseCase
}