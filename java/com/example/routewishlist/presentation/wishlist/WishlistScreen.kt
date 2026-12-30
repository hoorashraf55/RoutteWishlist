package com.example.routewishlist.presentation.wishlist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.routewishlist.presentation.wishlist.components.WishlistBottomBar
import com.example.routewishlist.presentation.wishlist.components.WishlistProductCard
import com.example.routewishlist.presentation.wishlist.components.WishlistTopBar

@Composable
fun WishlistScreen(viewModel: WishlistViewModel) {
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.toastMessage) {
        state.toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.onEvent(WishlistEvent.OnMessageConsumed)
        }
    }

    Scaffold(
        topBar = {
            WishlistTopBar(
                query = state.searchQuery,
                onQueryChange = { viewModel.onEvent(WishlistEvent.OnSearchChanged(it)) },
                onCartClick = {}
            )
        },
        bottomBar = {
            WishlistBottomBar(
                selectedTab = state.selectedTab,
                onTabSelected = { viewModel.onEvent(WishlistEvent.OnTabSelected(it)) }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.isLoading && state.items.isEmpty() -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                state.errorMessage != null && state.items.isEmpty() -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.align(Alignment.Center).padding(24.dp)
                    ) {
                        Text(state.errorMessage ?: "Error")
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = { viewModel.onEvent(WishlistEvent.OnRetry) }) {
                            Text("Retry")
                        }
                    }
                }
                state.filteredItems.isEmpty() -> {
                    Text("Wishlist is empty", modifier = Modifier.align(Alignment.Center))
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.filteredItems, key = { it.id }) { item ->
                            WishlistProductCard(
                                item = item,
                                onRemoveClick = { viewModel.onEvent(WishlistEvent.OnRemoveWishlist(item.id)) },
                                onAddToCartClick = { viewModel.onEvent(WishlistEvent.OnAddToCart(item.id)) }
                            )
                        }
                    }
                }
            }
        }
    }
}