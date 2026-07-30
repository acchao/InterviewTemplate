package com.acchao.interviewtemplate.di

import com.acchao.interviewtemplate.data.ItemApi
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory
import javax.inject.Singleton

/**
 * Example networking wiring: a Retrofit instance with a Jackson converter and
 * the [ItemApi] service. It's provided so a real endpoint is a one-line change,
 * but the sample repository doesn't call it (see `DefaultMainRepository`).
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://example.com/api/"

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        val mapper = ObjectMapper().registerKotlinModule()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(JacksonConverterFactory.create(mapper))
            .build()
    }

    @Provides
    @Singleton
    fun provideItemApi(retrofit: Retrofit): ItemApi {
        return retrofit.create(ItemApi::class.java)
    }
}
