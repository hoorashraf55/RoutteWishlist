package com.example.routewishlist.domain.repository

import com.example.routewishlist.core.result.Resource
import com.example.routewishlist.domain.model.WishlistItem
import kotlinx.coroutines.flow.Flow

interface WishlistRepository {
    fun getWishlist(): Flow<Resource<List<WishlistItem>>>
    fun removeFromWishlist(productId: String): Flow<Resource<List<WishlistItem>>>
    fun addToCart(productId: String): Flow<Resource<String>>
}