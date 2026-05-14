package com.aplikasidadang.di


import com.aplikasidadang.data.repository.DashboardRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDashboardRepository(): DashboardRepository {
        return DashboardRepository()
    }
}