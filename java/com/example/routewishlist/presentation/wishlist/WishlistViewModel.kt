package com.example.routewishlist.presentation.wishlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.routewishlist.core.result.Resource
import com.example.routewishlist.domain.usecase.AddToCartFromWishlistUseCase
import com.example.routewishlist.domain.usecase.GetWishlistUseCase
import com.example.routewishlist.domain.usecase.ToggleWishlistUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WishlistViewModel(
    private val getWishlistUseCase: GetWishlistUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase,
    private val addToCartUseCase: AddToCartFromWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WishlistUiState())
    val uiState: StateFlow<WishlistUiState> = _uiState.asStateFlow()

    init {
        loadWishlist()
    }

    fun onEvent(event: WishlistEvent) {
        when (event) {
            is WishlistEvent.OnSearchChanged -> _uiState.update { it.copy(searchQuery = event.query) }
            is WishlistEvent.OnRemoveWishlist -> removeItem(event.productId)
            is WishlistEvent.OnAddToCart -> addToCart(event.productId)
            is WishlistEvent.OnTabSelected -> _uiState.update { it.copy(selectedTab = event.index) }
            WishlistEvent.OnRetry -> loadWishlist()
            WishlistEvent.OnMessageConsumed -> _uiState.update { it.copy(toastMessage = null) }
        }
    }

    private fun loadWishlist() {
        viewModelScope.launch {
            getWishlistUseCase().collect { res ->
                when (res) {
                    Resource.Loading -> _uiState.update { it.copy(isLoading = true, errorMessage = null) }
                    is Resource.Success -> _uiState.update {
                        it.copy(isLoading = false, items = res.data, errorMessage = null)
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, errorMessage = res.message)
                    }
                }
            }
        }
    }

    private fun removeItem(productId: String) {
        viewModelScope.launch {
            toggleWishlistUseCase(productId).collect { res ->
                when (res) {
                    Resource.Loading -> _uiState.update { it.copy(isLoading = true) }
                    is Resource.Success -> _uiState.update {
                        it.copy(isLoading = false, items = res.data, toastMessage = "Removed from wishlist")
                    }
                    is Resource.Error -> _uiState.update {
                        it.copy(isLoading = false, toastMessage = res.message)
                    }
                }
            }
        }
    }

    private fun addToCart(productId: String) {
        viewModelScope.launch {
            addToCartUseCase(productId).collect { res ->
                when (res) {
                    Resource.Loading -> Unit
                    is Resource.Success -> _uiState.update { it.copy(toastMessage = res.data) }
                    is Resource.Error -> _uiState.update { it.copy(toastMessage = res.message) }
                }
            }
        }
    }
}