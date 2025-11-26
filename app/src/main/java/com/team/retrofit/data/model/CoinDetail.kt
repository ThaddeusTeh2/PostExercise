package com.team.retrofit.data.model

data class CoinDetail(
    val id: String,
    val name: String,
    val symbol: String,
    val rank: Int,
    val is_active: Boolean,
    val type: String,
    val description: String?,
    val tags: List<Tag>,
    val team: List<TeamMember>
)

