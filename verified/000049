package com.example.routewishlist.domain.usecase

import com.example.routewishlist.domain.repository.WishlistRepository

class GetWishlistUseCase(private val repo: WishlistRepository) {
    operator fun invoke() = repo.getWishlist()
}

class ToggleWishlistUseCase(private val repo: WishlistRepository) {
    operator fun invoke(productId: String) = repo.removeFromWishlist(productId)
}

class AddToCartFromWishlistUseCase(private val repo: WishlistRepository) {
    operator fun invoke(productId: String) = repo.addToCart(productId)
}