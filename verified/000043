package com.example.routewishlist.presentation.wishlist

import com.example.routewishlist.domain.model.WishlistItem

data class WishlistUiState(
    val isLoading: Boolean = false,
    val items: List<WishlistItem> = emptyList(),
    val searchQuery: String = "",
    val errorMessage: String? = null,
    val toastMessage: String? = null,
    val selectedTab: Int = 2
) {
    val filteredItems: List<WishlistItem>
        get() = if (searchQuery.isBlank()) items
        else items.filter { it.title.contains(searchQuery.trim(), ignoreCase = true) }
}

sealed interface WishlistEvent {
    data class OnSearchChanged(val query: String) : WishlistEvent
    data class OnRemoveWishlist(val productId: String) : WishlistEvent
    data class OnAddToCart(val productId: String) : WishlistEvent
    data class OnTabSelected(val index: Int) : WishlistEvent
    data object OnRetry : WishlistEvent
    data object OnMessageConsumed : WishlistEvent
}