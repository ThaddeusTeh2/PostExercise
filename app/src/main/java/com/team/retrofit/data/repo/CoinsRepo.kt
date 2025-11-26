package com.team.retrofit.data.repo

import com.team.retrofit.data.model.CoinDetail
import com.team.retrofit.data.model.CoinItem

interface CoinsRepo {
    suspend fun getCoins(limit: Int = 100): List<CoinItem>
    suspend fun getCoinById(id: String): CoinDetail?
}