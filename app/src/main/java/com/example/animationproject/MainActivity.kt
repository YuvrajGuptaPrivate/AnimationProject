package com.example.animationproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.animationproject.ui.theme.AnimationProjectTheme

class MainActivity : ComponentActivity() {

    private var isReturningFromDoubtActivity by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimationProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    screenOne(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun screenOne(name: String, modifier: Modifier = Modifier) {

    var enabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.padding(16.dp)
    )
    {
         Text(
             text = "Hello $name!",
             modifier = modifier
         )

        AskDoubtButtonWithHand(
            {
                enabled = !enabled
            }  ,
            enabled
        )
     }
}

