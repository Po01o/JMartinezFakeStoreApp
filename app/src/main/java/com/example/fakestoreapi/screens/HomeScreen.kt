package com.example.fakestoreapi.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.fakestoreapi.components.ProductCard
import com.example.fakestoreapi.models.Product
import com.example.fakestoreapi.services.ProductService
import com.example.fakestoreapi.ui.theme.FakeStoreAPITheme
import com.example.fakestoreapi.ui.theme.ProductDetailScreenRoute
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun HomeScreen(
    navController: NavController
) {
    /*
    *
    *
    *
    *
     */
    var products by remember {
        mutableStateOf(listOf<Product>())
    }
    var loading by remember {
        mutableStateOf(true)
    }
    LaunchedEffect(true) { //Para que la llamada a la api se realice solo una vez, cuando esta cargando la app
        try {
            //1. Crear una instancia de retrofit
            val retrofit = Retrofit
                .Builder()
                .baseUrl("https://fakestoreapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            val service = retrofit.create(ProductService::class.java)
            val result = async(Dispatchers.IO) {
                service.getAllProducts()
            }
            Log.i("HomeScreen", "${result.await()}")
            products = result.await()
            loading = false
        }
        catch (e: Exception){
            loading = false
            Log.e("HomeScreen", e.toString())
        }
    }

    if(loading) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            CircularProgressIndicator()
        }
    }
    else {
        var search by remember { mutableStateOf("") }
        Column (
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFECEBF0))
        ){
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
                    .padding(top = 50.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "",
                    modifier = Modifier
                        .size(50.dp)
                )
                Text(
                    text = "FAKE STORE",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                /*Text(
                    text = "img",
                    color = Color.Black,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    textAlign = TextAlign.End
                )*/
                Box (
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                        .padding(3.dp),
                    contentAlignment = Alignment.Center
                ){
                    AsyncImage(
                        model = "https://dn721605.ca.archive.org/0/items/mbid-a58ae29f-bf43-4ef9-b8a5-d596d835b88b/mbid-a58ae29f-bf43-4ef9-b8a5-d596d835b88b-32528994057.jpg",
                        contentDescription = "Icon",
                        modifier = Modifier
                            .clip(CircleShape)

                    )
                }
            }

            Row (
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .padding(horizontal = 28.dp)
            ) {
                OutlinedTextField(
                    value = search,
                    onValueChange = {
                        search = it
                    },
                    placeholder = {
                        Text(
                            text = "Buscar"
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "search",
                            tint = Color.Gray
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        unfocusedPlaceholderColor = Color.Gray,
                        focusedPlaceholderColor = Color.Gray
                    )
                )
            }
            Text(
                text = "Found " + products.size +  " results",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(horizontal = 28.dp)
            )
            LazyVerticalGrid (
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .padding(vertical = 10.dp)
                    .padding(top = 8.dp, start = 8.dp, end = 8.dp)
                    .padding(top = 10.dp, bottom = 0.dp)
            ) {
                items(products) { product ->
                    ProductCard(
                        product = product,
                        onClick = {
                            navController.navigate(ProductDetailScreenRoute(product.id))
                        }
                    )
                }
            }
        }


    }

}

@Preview
@Composable
fun HomeScreenPreview() {
    FakeStoreAPITheme {
        HomeScreen(rememberNavController())
    }
}