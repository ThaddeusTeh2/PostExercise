package com.team.retrofit.ui.screens.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.team.retrofit.data.model.CoinItem
import com.team.retrofit.data.repo.CoinsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: CoinsRepo
): ViewModel() {

    private val _coins = MutableStateFlow<List<CoinItem>>(emptyList())
    val coins: StateFlow<List<CoinItem>> = _coins

    fun getAllCoins() {
        viewModelScope.launch {
            try {
                val result = repo.getCoins(100)
                _coins.value = result
                Log.d("HomeViewModel", "Fetched ${result.size} coins")
            } catch (e: Exception) {
                Log.e("HomeViewModel", "Error fetching coins: ${e.message}")
            }
        }
    }
}