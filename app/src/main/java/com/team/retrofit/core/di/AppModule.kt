package com.team.retrofit.core.di

import com.team.retrofit.data.apis.CoinApis
import com.team.retrofit.data.repo.CoinsRepo
import com.team.retrofit.data.repo.CoinsRepoImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY)
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.coinpaprika.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideCoinApis(retrofit: Retrofit): CoinApis {
        return retrofit.create(CoinApis::class.java)
    }

    @Provides
    @Singleton
    fun provideCoinsRepo(apis: CoinApis): CoinsRepo {
        return CoinsRepoImpl(apis)
    }
}