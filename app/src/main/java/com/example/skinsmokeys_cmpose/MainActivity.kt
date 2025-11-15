package com.example.skinsmonkeys_compose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SkinsMonkeyComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainApp()
                }
            }
        }
    }
}

@Composable
fun MainApp() {
    val navigationViewModel: NavigationViewModel = viewModel()
    val shopViewModel: ShopViewModel = viewModel()
    val currentScreen by navigationViewModel.currentScreen.collectAsState()

    when (currentScreen) {
        Screen.Main -> SkinsMonkeyScreen(
            onQuizClick = { navigationViewModel.navigateToQuiz() },
            onShopClick = { navigationViewModel.navigateToShop() },
            onShareClick = { shareApp() }
        )
        Screen.Quiz -> QuizScreen(
            onBackToMain = { navigationViewModel.navigateToMain() }
        )
        Screen.Shop -> ShopScreen(
            onBackToMain = { navigationViewModel.navigateToMain() },
            onProductClick = { product -> navigationViewModel.navigateToProductDetail(product) },
            shopViewModel = shopViewModel,
            navigationViewModel = navigationViewModel
        )
        is Screen.ProductDetail -> ProductDetailScreen(
            product = (currentScreen as Screen.ProductDetail).product,
            onBackClick = { navigationViewModel.navigateBack() },
            shopViewModel = shopViewModel
        )
        Screen.Cart -> CartScreen(
            onBackClick = { navigationViewModel.navigateBack() },
            onProductClick = { product -> navigationViewModel.navigateToProductDetail(product) },
            shopViewModel = shopViewModel
        )
        Screen.Favorites -> FavoritesScreen(
            onBackClick = { navigationViewModel.navigateBack() },
            onProductClick = { product -> navigationViewModel.navigateToProductDetail(product) },
            shopViewModel = shopViewModel
        )
    }
}

@Composable
fun SkinsMonkeyScreen(
    onQuizClick: () -> Unit,
    onShopClick: () -> Unit,
    onShareClick: () -> Unit
) {
    var feedbackText by remember { mutableStateOf("") }
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1a1a1a), Color(0xFF2d2d2d))
                )
            )
            .padding(16.dp)
    ) {

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Logo()

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "Skins Monkey",
                    color = Color(0xFFf5c71b),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .weight(1f)
                        .wrapContentHeight(),
                    textAlign = TextAlign.Left
                )
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(40.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Кнопка для запуска квиза
                    Button(
                        onClick = onQuizClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFf5c71b)
                        )
                    ) {
                        Text(
                            text = "Пройти квиз",
                            color = Color(0xFF3b2600),
                            fontSize = 18.sp
                        )
                    }

                    // Кнопка для поделиться
                    Button(
                        onClick = {
                            val shareIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, "Попробуйте Skins Monkey - лучший торговый сайт для CS:2 скинов!")
                                type = "text/plain"
                            }
                            context.startActivity(Intent.createChooser(shareIntent, "Поделиться приложением"))
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF3f3c38)
                        )
                    ) {
                        Text(
                            text = "Поделиться",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        item {
            ImageSection()
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text = "Самый надежный торговый сайт CS:2",
                    color = Color(0xFFf5c71b),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            OutlinedTextField(
                value = feedbackText,
                onValueChange = { feedbackText = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(top = 16.dp),
                placeholder = {
                    Text(
                        text = "Оставьте свой отзыв...",
                        color = Color(0xFF8a877f)
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color(0xFFaea89b),
                    unfocusedTextColor = Color(0xFFaea89b),
                    focusedContainerColor = Color(0xFF3f3c38),
                    unfocusedContainerColor = Color(0xFF3f3c38),
                    focusedIndicatorColor = Color(0xFFf5c71b),
                    unfocusedIndicatorColor = Color(0xFF5a574f),
                    cursorColor = Color(0xFFf5c71b)
                )
            )
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    listOf("Скины", "Перчатки", "Ножи", "Наклейки").forEachIndexed { index, tag ->
                        Text(
                            text = tag,
                            color = Color(0xFFaea89b),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .background(
                                    color = Color(0xFF3f3c38),
                                    shape = MaterialTheme.shapes.small
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                        if (index < listOf("Скины", "Перчатки", "Ножи", "Наклейки").size - 1) {
                            Spacer(modifier = Modifier.width(10.dp))
                        }
                    }
                }
            }
        }

        item {
            Button(
                onClick = onShopClick, // ← Теперь ведет в магазин!
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFf5c71b)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 32.dp)
            ) {
                Text(
                    text = "Торгуйте сейчас",
                    color = Color(0xFF3b2600),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// Функция для поделиться
private fun shareApp() {
    val shareIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, "Попробуйте Skins Monkey - лучший торговый сайт для CS:2 скинов!")
        type = "text/plain"
    }
}

@Composable
fun SkinsMonkeyComposeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        content = content
    )
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun DefaultPreview() {
    SkinsMonkeyComposeTheme {
        SkinsMonkeyScreen(
            onQuizClick = {},
            onShopClick = {},
            onShareClick = {}
        )
    }
}