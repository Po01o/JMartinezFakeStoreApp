package com.example.fakestoreapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.fakestoreapi.screens.HomeScreen
import com.example.fakestoreapi.screens.ProductDetailScreen
import com.example.fakestoreapi.ui.theme.FakeStoreAPITheme
import com.example.fakestoreapi.ui.theme.HomeScreenRoute
import com.example.fakestoreapi.ui.theme.ProductDetailScreenRoute

/*
* 1. Crear modelos
* 2. Crear servicios
* 3. Consumir servicios
* 4. Refrescar el UI
* */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FakeStoreAPITheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeScreenRoute
                    ){
                        composable<HomeScreenRoute> {
                            HomeScreen(
                                navController
                            )
                        }
                        composable<ProductDetailScreenRoute> { backStack ->
                            val args = backStack.toRoute<ProductDetailScreenRoute>()
                            ProductDetailScreen(args.id)
                        }
                    }
                }

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FakeStoreAPITheme {
        Greeting("Android")
    }
}