package com.example.routewishlist.domain.model

data class WishlistItem(
    val id: String,
    val title: String,
    val colorName: String,
    val colorHex: Long,
    val price: Double,
    val oldPrice: Double?,
    val imageUrl: String = "",
    val drawableRes: Int? = null,
    val isWishlisted: Boolean = true
)