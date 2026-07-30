package com.acchao.interviewtemplate.di

import com.acchao.interviewtemplate.data.DefaultMainRepository
import com.acchao.interviewtemplate.data.MainRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Provides
    fun provideMainRepository(): MainRepository {
        return DefaultMainRepository()
    }
}
