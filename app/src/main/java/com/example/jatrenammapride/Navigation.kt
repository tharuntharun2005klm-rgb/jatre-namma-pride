package com.example.jatrenammapride

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    @Serializable
    data object Home : Route
    @Serializable
    data object Schedule : Route
    @Serializable
    data object Map : Route
    @Serializable
    data object LostAndFound : Route
    @Serializable
    data object Profile : Route
}
