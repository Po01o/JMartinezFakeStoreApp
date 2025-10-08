package com.example.fakestoreapi.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.fakestoreapi.models.Product
import com.example.fakestoreapi.models.Rating
import com.example.fakestoreapi.ui.theme.FakeStoreAPITheme


@Composable
fun ProductCard(
    product: Product,
    onClick : () -> Unit){
    Column (
        modifier = Modifier
            .height(310.dp)
            .padding(vertical = 10.dp)
            .padding(horizontal = 10.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color.White)
            .padding(10.dp)
            .clickable(){
                onClick()
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        AsyncImage(
            model = product.image,
            contentDescription = product.title,
            modifier = Modifier
                .size(150.dp)
                .background(Color.White)
        )
        Column (
            modifier = Modifier
                .fillMaxSize()
        ){
            Text(
                text = product.title,
                color = Color.Black,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                product.category,
                color = Color.Gray
            )
            Text(
                "$${product.price}",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }


    }
}

@Preview
@Composable
fun ProductCardView(){
    val testProduct = Product(
        id = 1,
        title = "Camiseta de prueba",
        price = 19.99,
        description = "Camiseta cómoda y de alta calidad.",
        category = "Ropa",
        image = "https://ejemplo.com/camiseta.png",
        rating = Rating(rate = 4.5, count = 120)
    )
    FakeStoreAPITheme {
        ProductCard(
            product = testProduct,
            onClick = {  }
        )
    }
}