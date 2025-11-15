package com.example.skinsmonkeys_compose

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ShopViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<Set<Int>>(emptySet())
    val cartItems: StateFlow<Set<Int>> = _cartItems.asStateFlow()

    private val _favoriteItems = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteItems: StateFlow<Set<Int>> = _favoriteItems.asStateFlow()

    val cartCount: StateFlow<Int> = MutableStateFlow(0)
    val favoriteCount: StateFlow<Int> = MutableStateFlow(0)

    init {
        _cartItems.value.let { (cartCount as MutableStateFlow).value = it.size }
        _favoriteItems.value.let { (favoriteCount as MutableStateFlow).value = it.size }
    }

    fun addToCart(productId: Int) {
        _cartItems.value = _cartItems.value + productId
        (cartCount as MutableStateFlow).value = _cartItems.value.size
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value - productId
        (cartCount as MutableStateFlow).value = _cartItems.value.size
    }

    fun toggleCart(productId: Int) {
        if (_cartItems.value.contains(productId)) {
            removeFromCart(productId)
        } else {
            addToCart(productId)
        }
    }

    fun addToFavorites(productId: Int) {
        _favoriteItems.value = _favoriteItems.value + productId
        (favoriteCount as MutableStateFlow).value = _favoriteItems.value.size
    }

    fun removeFromFavorites(productId: Int) {
        _favoriteItems.value = _favoriteItems.value - productId
        (favoriteCount as MutableStateFlow).value = _favoriteItems.value.size
    }

    fun toggleFavorite(productId: Int) {
        if (_favoriteItems.value.contains(productId)) {
            removeFromFavorites(productId)
        } else {
            addToFavorites(productId)
        }
    }

    fun isInCart(productId: Int): Boolean = _cartItems.value.contains(productId)

    fun isInFavorites(productId: Int): Boolean = _favoriteItems.value.contains(productId)
}