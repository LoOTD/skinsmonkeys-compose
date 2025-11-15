package com.example.skinsmonkeys_compose

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NavigationViewModel : ViewModel() {
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Main)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private var previousScreen: Screen = Screen.Main

    fun navigateToQuiz() {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.Quiz
    }

    fun navigateToMain() {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.Main
    }

    fun navigateToShop() {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.Shop
    }

    fun navigateToProductDetail(product: Product) {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.ProductDetail(product)
    }

    fun navigateToCart() {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.Cart
    }

    fun navigateToFavorites() {
        previousScreen = _currentScreen.value
        _currentScreen.value = Screen.Favorites
    }

    fun navigateBack() {
        when (_currentScreen.value) {
            is Screen.ProductDetail -> _currentScreen.value = previousScreen
            Screen.Cart -> _currentScreen.value = Screen.Shop
            Screen.Favorites -> _currentScreen.value = Screen.Shop
            else -> _currentScreen.value = Screen.Shop
        }
    }
}