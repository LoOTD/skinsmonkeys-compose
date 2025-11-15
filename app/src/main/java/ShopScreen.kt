package com.example.skinsmonkeys_compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

enum class ShopCategory {
    SKINS,
    GLOVES,
    KNIVES
}

@Composable
fun ShopScreen(
    onBackToMain: () -> Unit,
    onProductClick: (Product) -> Unit,
    shopViewModel: ShopViewModel,
    navigationViewModel: NavigationViewModel
) {
    var selectedCategory by rememberSaveable { mutableStateOf(ShopCategory.SKINS) }

    val cartCount by shopViewModel.cartCount.collectAsState()
    val favoriteCount by shopViewModel.favoriteCount.collectAsState()

    Scaffold(
        topBar = {
            ShopTopBar(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )
        },
        bottomBar = {
            ShopBottomBar(
                cartCount = cartCount,
                favoriteCount = favoriteCount,
                onHomeClick = onBackToMain,
                onFavoritesClick = { navigationViewModel.navigateToFavorites() },
                onCartClick = { navigationViewModel.navigateToCart() }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF1a1a1a), Color(0xFF2d2d2d))
                    )
                )
                .padding(paddingValues)
        ) {
            when (selectedCategory) {
                ShopCategory.SKINS -> SkinsListScreen(onProductClick = onProductClick)
                ShopCategory.GLOVES -> GlovesGridScreen(onProductClick = onProductClick)
                ShopCategory.KNIVES -> KnivesCarouselScreen(onProductClick = onProductClick)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopTopBar(
    selectedCategory: ShopCategory,
    onCategorySelected: (ShopCategory) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1a1a1a))
            .statusBarsPadding()
    ) {
        Text(
            text = "Магазин CS:2",
            color = Color(0xFFf5c71b),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center
        )

        TabRow(
            selectedTabIndex = when (selectedCategory) {
                ShopCategory.SKINS -> 0
                ShopCategory.GLOVES -> 1
                ShopCategory.KNIVES -> 2
            },
            containerColor = Color(0xFF2d2d2d),
            contentColor = Color(0xFFf5c71b),
            indicator = { tabPositions ->
                if (tabPositions.isNotEmpty()) {
                    val currentTab = tabPositions[when (selectedCategory) {
                        ShopCategory.SKINS -> 0
                        ShopCategory.GLOVES -> 1
                        ShopCategory.KNIVES -> 2
                    }]
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .wrapContentSize(Alignment.BottomStart)
                            .offset(x = currentTab.left)
                            .width(currentTab.width)
                            .height(3.dp)
                            .background(color = Color(0xFFf5c71b))
                    )
                }
            },
            divider = { }
        ) {
            Tab(
                selected = selectedCategory == ShopCategory.SKINS,
                onClick = { onCategorySelected(ShopCategory.SKINS) },
                text = {
                    Text(
                        "Скины",
                        color = if (selectedCategory == ShopCategory.SKINS) Color(0xFFf5c71b) else Color.Gray
                    )
                }
            )
            Tab(
                selected = selectedCategory == ShopCategory.GLOVES,
                onClick = { onCategorySelected(ShopCategory.GLOVES) },
                text = {
                    Text(
                        "Перчатки",
                        color = if (selectedCategory == ShopCategory.GLOVES) Color(0xFFf5c71b) else Color.Gray
                    )
                }
            )
            Tab(
                selected = selectedCategory == ShopCategory.KNIVES,
                onClick = { onCategorySelected(ShopCategory.KNIVES) },
                text = {
                    Text(
                        "Ножи",
                        color = if (selectedCategory == ShopCategory.KNIVES) Color(0xFFf5c71b) else Color.Gray
                    )
                }
            )
        }
    }
}

@Composable
fun ShopBottomBar(
    cartCount: Int,
    favoriteCount: Int,
    onHomeClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onCartClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        color = Color(0xFF1a1a1a),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clickable(onClick = onHomeClick)
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = "На главную",
                        tint = Color(0xFFf5c71b)
                    )
                    Text(
                        text = "Главная",
                        color = Color(0xFFf5c71b),
                        fontSize = 12.sp
                    )
                }
            }

            BadgedBox(
                badge = {
                    if (favoriteCount > 0) {
                        Badge(
                            containerColor = Color.Yellow,
                            contentColor = Color.Black
                        ) {
                            Text(favoriteCount.toString())
                        }
                    }
                }
            ) {
                Box(
                    modifier = Modifier
                        .clickable(onClick = onFavoritesClick)
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = "Избранное",
                            tint = Color(0xFFf5c71b)
                        )
                        Text(
                            text = "Избранное",
                            color = Color(0xFFf5c71b),
                            fontSize = 12.sp
                        )
                    }
                }
            }

            BadgedBox(
                badge = {
                    if (cartCount > 0) {
                        Badge(
                            containerColor = Color.Yellow,
                            contentColor = Color.Black
                        ) {
                            Text(cartCount.toString())
                        }
                    }
                }
            ) {
                Box(
                    modifier = Modifier
                        .clickable(onClick = onCartClick)
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.ShoppingCart,
                            contentDescription = "Корзина",
                            tint = Color(0xFFf5c71b)
                        )
                        Text(
                            text = "Корзина",
                            color = Color(0xFFf5c71b),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SkinsListScreen(onProductClick: (Product) -> Unit) {
    val products = remember { ProductRepository.getSkins() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(products) { index, product ->
            if ((index + 1) % 5 == 0) {
                AdCard()
            } else {
                ProductCard(product = product, onClick = { onProductClick(product) })
            }
        }
    }
}

@Composable
fun GlovesGridScreen(onProductClick: (Product) -> Unit) {
    val products = remember { ProductRepository.getGloves() }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(products) { _, product ->
            ProductCardGrid(product = product, onClick = { onProductClick(product) })
        }
    }
}

@Composable
fun KnivesCarouselScreen(onProductClick: (Product) -> Unit) {
    val products = remember { ProductRepository.getKnives() }
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val density = androidx.compose.ui.platform.LocalDensity.current

    val selectedIndex by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val viewportCenter = layoutInfo.viewportEndOffset / 2

            layoutInfo.visibleItemsInfo
                .minByOrNull { item ->
                    val itemCenter = item.offset + item.size / 2
                    kotlin.math.abs(itemCenter - viewportCenter)
                }?.index ?: 0
        }
    }

    LaunchedEffect(listState.isScrollInProgress) {
        if (!listState.isScrollInProgress) {
            val layoutInfo = listState.layoutInfo
            val viewportCenter = layoutInfo.viewportEndOffset / 2

            val closestItem = layoutInfo.visibleItemsInfo.minByOrNull { item ->
                val itemCenter = item.offset + item.size / 2
                kotlin.math.abs(itemCenter - viewportCenter)
            }

            closestItem?.let { item ->
                val itemCenter = item.offset + item.size / 2
                val offset = itemCenter - viewportCenter

                listState.scrollBy(offset.toFloat())
            }
        }
    }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val screenWidthPx = constraints.maxWidth.toFloat()
        val cardWidthPx = with(density) { 250.dp.toPx() }
        val sidePaddingPx = (screenWidthPx - cardWidthPx) / 2
        val sidePaddingDp = with(density) { sidePaddingPx.toDp() }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            LazyRow(
                state = listState,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = sidePaddingDp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                flingBehavior = rememberSnapFlingBehavior(lazyListState = listState)
            ) {
                itemsIndexed(products) { index, product ->
                    val scale = if (index == selectedIndex) 1.2f else 0.8f

                    Box(
                        modifier = Modifier.width(250.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        ProductCardCarousel(
                            product = product,
                            scale = scale,
                            onClick = { onProductClick(product) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                products.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == selectedIndex) Color(0xFFf5c71b) else Color.Gray
                            )
                            .clickable {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(index)
                                }
                            }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3f3c38)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            androidx.compose.foundation.Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = product.name,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )

                Text(
                    text = product.price,
                    color = Color(0xFFf5c71b),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ProductCardGrid(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3f3c38)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            androidx.compose.foundation.Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.name,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )

            Text(
                text = product.price,
                color = Color(0xFFf5c71b),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ProductCardCarousel(product: Product, scale: Float, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(250.dp)
            .height(300.dp)
            .scale(scale)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3f3c38)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            androidx.compose.foundation.Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = product.name,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.price,
                color = Color(0xFFf5c71b),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AdCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFf5c71b).copy(alpha = 0.2f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎉 СПЕЦИАЛЬНОЕ ПРЕДЛОЖЕНИЕ 🎉",
                    color = Color(0xFFf5c71b),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Скидка 20% на все ножи!",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}