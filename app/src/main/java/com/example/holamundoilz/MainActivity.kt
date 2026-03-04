package com.example.holamundoilz

import android.content.Intent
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
import androidx.compose.ui.unit.dp
import com.example.holamundoilz.ui.theme.HolaMundoILZTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.material3.Button
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoILZTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                    SimpleImage()
                    NavBtnToAct2()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    Surface(color= Color.Green) {
        Text(
            text = "Hello, my name is Ignacio",
            modifier = modifier.padding(24.dp)
        )
    }
}

@Composable
fun NavBtnToAct2(){
    val context = LocalContext.current
    Button(onClick = {
        val intent = Intent(context, SecondActivity::class.java)
        context.startActivity(intent)
    }) {
        Text(text = "Navegar a Actividad 2")
    }
}

@Composable
fun SimpleImage() {
    Image(
        painter = painterResource(id = R.drawable.elbicho), contentDescription = "",
        modifier = Modifier
            .border(2.dp, Color.Black)
    )
}

