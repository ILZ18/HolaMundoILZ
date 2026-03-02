package com.example.holamundoilz

import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.holamundoilz.ui.theme.HolaMundoILZTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoILZTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    SimpleImage()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Surface(color= Color.Green) {
        Text(
            text = "Hello, my name is Ignacio",
            modifier = modifier.padding(24.dp)
        )
    }
}

@Composable
fun SimpleImage() {
    Image(
        painter = painterResource(id = R.drawable.elbicho), contentDescription = "",
        modifier = Modifier
            .padding(top = 100.dp)
            .border(2.dp, Color.Black)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HolaMundoILZTheme {
        Greeting("Android")
    }
}