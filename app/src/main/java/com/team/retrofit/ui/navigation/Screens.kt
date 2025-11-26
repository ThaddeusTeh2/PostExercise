package com.team.retrofit.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable object Home: Screen()
    @Serializable data class Detail(val coinId: String): Screen()
}