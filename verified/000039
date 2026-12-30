package com.example.routewishlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.example.routewishlist.core.network.NetworkModule
import com.example.routewishlist.data.repository.WishlistRepositoryImpl
import com.example.routewishlist.domain.usecase.AddToCartFromWishlistUseCase
import com.example.routewishlist.domain.usecase.GetWishlistUseCase
import com.example.routewishlist.domain.usecase.ToggleWishlistUseCase
import com.example.routewishlist.presentation.wishlist.WishlistScreen
import com.example.routewishlist.presentation.wishlist.WishlistViewModel
import com.example.routewishlist.ui.theme.RouteWishlistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RouteWishlistTheme {
                val viewModel = remember {
                    val repo = WishlistRepositoryImpl(NetworkModule.wishlistApi)
                    WishlistViewModel(
                        getWishlistUseCase = GetWishlistUseCase(repo),
                        toggleWishlistUseCase = ToggleWishlistUseCase(repo),
                        addToCartUseCase = AddToCartFromWishlistUseCase(repo)
                    )
                }
                WishlistScreen(viewModel = viewModel)
            }
        }
    }
}