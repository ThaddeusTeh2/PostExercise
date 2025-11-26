package com.team.retrofit.data.apis

import com.team.retrofit.data.model.CoinDetail
import com.team.retrofit.data.model.CoinItem
import retrofit2.http.GET
import retrofit2.http.Path

interface CoinApis {
    @GET("/v1/coins")
    suspend fun getCoins(): List<CoinItem>

    @GET("/v1/coins/{id}")
    suspend fun getCoinById(@Path("id") id: String): CoinDetail
}

