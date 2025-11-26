package com.team.retrofit.core.di

import com.team.retrofit.core.utils.AuthInterceptor
import com.team.retrofit.core.utils.LoggingInterceptor
import com.team.retrofit.data.apis.PostApis
import com.team.retrofit.data.repo.PostsRepo
import com.team.retrofit.data.repo.PostsRepoImpl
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
class OldAppModule {
    val logger = LoggingInterceptor()
    val client = OkHttpClient.Builder().addInterceptor ( logger ).build()
    val authClient = OkHttpClient.Builder().addInterceptor (AuthInterceptor()).build()

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): OkHttpClient {

        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.HEADERS)
        return OkHttpClient.Builder()
            .addInterceptor (logging)
            .build()
    }

    @Provides
    @Singleton
    fun providePostsAPIs(): PostApis {
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .client(authClient)
            .build()
            .create(PostApis::class.java)
    }

    @Provides
    @Singleton
    fun providePostsRepo(apis: PostApis) : PostsRepo {
        return PostsRepoImpl(apis)
    }
}