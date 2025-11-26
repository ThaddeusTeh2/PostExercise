package com.team.retrofit.data.repo

import android.util.Log
import com.team.retrofit.data.apis.CoinApis
import com.team.retrofit.data.model.CoinDetail
import com.team.retrofit.data.model.CoinItem
import javax.inject.Inject

class CoinsRepoImpl @Inject constructor(
    private val apis: CoinApis
) : CoinsRepo {

    override suspend fun getCoins(limit: Int): List<CoinItem> {
        return try {
            val allCoins = apis.getCoins()
            allCoins.take(limit)
        } catch (e: Exception) {
            Log.e("CoinsRepoImpl", "Error fetching coins: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getCoinById(id: String): CoinDetail? {
        return try {
            apis.getCoinById(id)
        } catch (e: Exception) {
            Log.e("CoinsRepoImpl", "Error fetching coin detail: ${e.message}")
            null
        }
    }
}