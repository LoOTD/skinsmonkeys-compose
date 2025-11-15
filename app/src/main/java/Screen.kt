package com.example.skinsmonkeys_compose

sealed class Screen {
    object Main : Screen()
    object Quiz : Screen()
    object Shop : Screen()
    data class ProductDetail(val product: Product) : Screen()
    object Cart : Screen()
    object Favorites : Screen()
}