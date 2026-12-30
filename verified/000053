package com.example.routewishlist.data.remote

import com.example.routewishlist.data.model.AddToCartRequestDto
import com.example.routewishlist.data.model.WishlistMutationResponseDto
import com.example.routewishlist.data.model.WishlistResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface WishlistApiService {

    @GET("wishlist")
    suspend fun getWishlist(
        @Header("token") token: String
    ): Response<WishlistResponseDto>

    @POST("wishlist")
    suspend fun addToWishlist(
        @Header("token") token: String,
        @Body body: AddToCartRequestDto
    ): Response<WishlistMutationResponseDto>

    @DELETE("wishlist/{productId}")
    suspend fun removeFromWishlist(
        @Header("token") token: String,
        @Path("productId") productId: String
    ): Response<WishlistMutationResponseDto>

    @POST("cart")
    suspend fun addToCart(
        @Header("token") token: String,
        @Body body: AddToCartRequestDto
    ): Response<WishlistMutationResponseDto>
}