package com.team.retrofit.ui.screens.details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.team.retrofit.data.model.CoinDetail
import com.team.retrofit.data.repo.CoinsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repo: CoinsRepo
): ViewModel() {
    private val _coin = MutableStateFlow<CoinDetail?>(null)
    val coin = _coin.asStateFlow()

    fun getCoinById(id: String) {
        viewModelScope.launch {
            try {
                _coin.value = repo.getCoinById(id)
                Log.d("DetailViewModel", "Fetched coin: ${_coin.value?.name}")
            } catch (e: Exception) {
                Log.e("DetailViewModel", "Error fetching coin detail: ${e.message}")
            }
        }
    }
}