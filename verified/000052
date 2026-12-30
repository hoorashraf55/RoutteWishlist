package com.example.routewishlist.data.repository

import com.example.routewishlist.R
import com.example.routewishlist.core.network.ApiConstants
import com.example.routewishlist.core.result.Resource
import com.example.routewishlist.data.model.AddToCartRequestDto
import com.example.routewishlist.data.remote.WishlistApiService
import com.example.routewishlist.domain.model.WishlistItem
import com.example.routewishlist.domain.repository.WishlistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class WishlistRepositoryImpl(
    private val api: WishlistApiService,
    private val useMockFallbackOnMissingToken: Boolean = true
) : WishlistRepository {

    private var cachedItems: MutableList<WishlistItem> = sampleWishlist().toMutableList()

    override fun getWishlist(): Flow<Resource<List<WishlistItem>>> = flow {
        emit(Resource.Loading)
        if (ApiConstants.DEFAULT_TOKEN.startsWith("PUT_YOUR_") && useMockFallbackOnMissingToken) {
            emit(Resource.Success(cachedItems.toList()))
            return@flow
        }
        try {
            val response = api.getWishlist(ApiConstants.DEFAULT_TOKEN)
            if (response.isSuccessful) {
                val mapped = response.body()?.data?.mapIndexed { index, dto ->
                    val palette = listOf(
                        "Black color" to 0xFF4A4A4A,
                        "Orange color" to 0xFFFF9800,
                        "Gold Watch" to 0xFFF5D0B5
                    )
                    val (colorLabel, colorHex) = palette[index % palette.size]
                    WishlistItem(
                        id = dto.id,
                        title = dto.title,
                        colorName = colorLabel,
                        colorHex = colorHex,
                        price = dto.priceAfterDiscount ?: dto.price,
                        oldPrice = if (dto.priceAfterDiscount != null) dto.price else null,
                        imageUrl = dto.imageCover,
                        drawableRes = null,
                        isWishlisted = true
                    )
                }.orEmpty()
                cachedItems = mapped.toMutableList()
                emit(Resource.Success(cachedItems.toList()))
            } else {
                emit(Resource.Error(mapHttpError(response.code()), response.code()))
            }
        } catch (e: IOException) {
            emit(Resource.Error("No internet connection. Please check your network."))
        } catch (e: HttpException) {
            emit(Resource.Error(mapHttpError(e.code()), e.code()))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Unexpected error occurred"))
        }
    }

    override fun removeFromWishlist(productId: String): Flow<Resource<List<WishlistItem>>> = flow {
        emit(Resource.Loading)
        if (ApiConstants.DEFAULT_TOKEN.startsWith("PUT_YOUR_") && useMockFallbackOnMissingToken) {
            cachedItems.removeAll { it.id == productId }
            emit(Resource.Success(cachedItems.toList()))
            return@flow
        }
        try {
            val response = api.removeFromWishlist(ApiConstants.DEFAULT_TOKEN, productId)
            if (response.isSuccessful) {
                cachedItems.removeAll { it.id == productId }
                emit(Resource.Success(cachedItems.toList()))
            } else {
                emit(Resource.Error(mapHttpError(response.code()), response.code()))
            }
        } catch (e: IOException) {
            emit(Resource.Error("Failed to remove item due to a network error."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to remove item"))
        }
    }

    override fun addToCart(productId: String): Flow<Resource<String>> = flow {
        emit(Resource.Loading)
        if (ApiConstants.DEFAULT_TOKEN.startsWith("PUT_YOUR_") && useMockFallbackOnMissingToken) {
            emit(Resource.Success("Added to cart successfully"))
            return@flow
        }
        try {
            val response = api.addToCart(ApiConstants.DEFAULT_TOKEN, AddToCartRequestDto(productId))
            if (response.isSuccessful) {
                emit(Resource.Success(response.body()?.message ?: "Added to cart"))
            } else {
                emit(Resource.Error(mapHttpError(response.code()), response.code()))
            }
        } catch (e: IOException) {
            emit(Resource.Error("Failed to add to cart due to no internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to add to cart"))
        }
    }

    private fun mapHttpError(code: Int): String = when (code) {
        401 -> "Unauthorized (401): Please check your token."
        404 -> "Item not found (404)."
        in 500..599 -> "Server error ($code). Please try again later."
        else -> "Request failed (code $code)."
    }

    private fun sampleWishlist(): List<WishlistItem> = listOf(
        WishlistItem(
            id = "1",
            title = "Nike Air Jordon",
            colorName = "Black color",
            colorHex = 0xFF4A4A4A,
            price = 1200.0,
            oldPrice = 1500.0,
            drawableRes = R.drawable.prod_nike_shoe
        ),
        WishlistItem(
            id = "2",
            title = "Tall Cotton Dress",
            colorName = "Orange color",
            colorHex = 0xFFFF9800,
            price = 600.0,
            oldPrice = 750.0,
            drawableRes = R.drawable.prod_cotton_dress
        ),
        WishlistItem(
            id = "3",
            title = "GUESS Women's",
            colorName = "Gold Watch",
            colorHex = 0xFFF5D0B5,
            price = 1200.0,
            oldPrice = 1500.0,
            drawableRes = R.drawable.prod_guess_watch
        )
    )
}