package com.example.holamundoilz

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.holamundoilz.ui.theme.HolaMundoILZTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoILZTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                    TitleAct2(
                        modifier = Modifier.padding(innerPadding)
                    )
                    BackToAct1()
                    }
                }
            }
        }
    }
}

@Composable
fun TitleAct2(modifier: Modifier = Modifier) {
    Text(
        text = "ACTIVIDAD 2",
        modifier = modifier
    )
}

@Composable
fun BackToAct1(){
    val context = LocalContext.current as? Activity

    Button(onClick = {
        context?.finish()
    }) {
        Text(text = "Volver")
    }
}

