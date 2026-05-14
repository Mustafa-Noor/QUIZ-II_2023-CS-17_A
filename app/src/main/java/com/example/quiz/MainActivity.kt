package com.example.quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.quiz.data.local.NewsDatabase
import com.example.quiz.data.service.NewsApiService
import com.example.quiz.data.repository.NewsRepository
import com.example.quiz.ui.screens.DetailScreen
import com.example.quiz.ui.screens.HomeScreen
import com.example.quiz.ui.screens.SplashScreen
import com.example.quiz.ui.theme.QuizTheme
import com.example.quiz.ui.viewmodel.NewsUiState
import com.example.quiz.ui.viewmodel.NewsViewModel
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val apiService = NewsApiService.create()
        val database = NewsDatabase.getDatabase(this)
        val repository = NewsRepository(apiService, database.newsDao())
        
        setContent {
            QuizTheme {
                val navController = rememberNavController()
                val viewModel: NewsViewModel = viewModel(
                    factory = NewsViewModel.Factory(repository)
                )

                NavHost(navController = navController, startDestination = "splash") {
                    composable("splash") {
                        SplashScreen(onTimeout = {
                            navController.navigate("home") {
                                popUpTo("splash") { inclusive = true }
                            }
                        })
                    }
                    composable("home") {
                        HomeScreen(
                            viewModel = viewModel,
                            onArticleClick = { article ->
                                val encodedUrl = URLEncoder.encode(article.url, StandardCharsets.UTF_8.toString())
                                navController.navigate("detail/$encodedUrl")
                            }
                        )
                    }
                    composable(
                        route = "detail/{articleUrl}",
                        arguments = listOf(navArgument("articleUrl") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val encodedUrl = backStackEntry.arguments?.getString("articleUrl") ?: ""
                        val url = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.toString())
                        
                        val uiState by viewModel.uiState.collectAsState()
                        if (uiState is NewsUiState.Success) {
                            val article = (uiState as NewsUiState.Success).articles.find { it.url == url }
                            article?.let {
                                DetailScreen(article = it, onBack = { navController.popBackStack() })
                            }
                        }
                    }
                }
            }
        }
    }
}
