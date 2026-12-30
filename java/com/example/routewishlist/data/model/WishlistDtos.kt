package com.example.routewishlist.data.model

import com.google.gson.annotations.SerializedName

data class WishlistResponseDto(
    @SerializedName("status") val status: String? = null,
    @SerializedName("count") val count: Int? = null,
    @SerializedName("data") val data: List<ProductDto> = emptyList()
)

data class ProductDto(
    @SerializedName("_id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("priceAfterDiscount") val priceAfterDiscount: Double? = null,
    @SerializedName("imageCover") val imageCover: String = ""
)

data class WishlistMutationResponseDto(
    @SerializedName("status") val status: String? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("data") val data: List<String> = emptyList()
)

data class AddToCartRequestDto(
    @SerializedName("productId") val productId: String
)