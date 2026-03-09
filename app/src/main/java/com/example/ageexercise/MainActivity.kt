package com.example.ageexercise

import android.R.attr.button
import android.R.attr.name
import android.R.attr.text
import android.os.Bundle
import android.util.Log
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap.Companion.Butt
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ageexercise.ui.theme.AgeExerciseTheme
import kotlin.dec

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgeExerciseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val scrollState = rememberScrollState()
                    Column(
                        Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                            .padding(bottom = 30.dp),
                        verticalArrangement = Arrangement.SpaceAround
                    ) {
                        MainScreen(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}


@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .padding()
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Qual é a sua idade?",
                    color = Color.Blue,
                    fontSize = 26.sp
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Aperte os botões para informar a sua idade",
                    color = Color.Black,
                    fontSize = 18.sp
                )
            }

            var contador by remember {
                mutableStateOf(0)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = contador.toString(),
                    color = Color.Blue,
                    fontSize = 40.sp
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Button("-", modifier = Modifier.clickable {
                    if (contador > 0)
                        contador--

                })
                Spacer(modifier = Modifier.width(10.dp))
                Button("+", modifier = Modifier.clickable {
                    if (contador < 180)
                        contador++

                })
            }

            var mensagem: String = when {
                contador > 60 -> "Você é considerado IDOSO"
                contador >= 18 -> "Você é MAIOR de idade"
                else -> "Você é MENOR de idade"
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = mensagem,
                    fontSize = 28.sp,
                    color = Color.Blue
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                var emoji: String
                if(contador >= 100){
                     emoji = "☠️"
                }else if(contador >= 60){
                    emoji = "\uD83C\uDF85"
                }else if(contador >= 18){
                    emoji = "\uD83E\uDDD1\uD83C\uDFFD\u200D\uD83E\uDDB1"
                }else{
                    emoji = "\uD83D\uDC66"
                }

                Text(
                    text = emoji,
                    fontSize = 28.sp,
                    color = Color.Blue
                )
            }

        }
    }
}

@Composable
fun Button(texto: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.Blue)
            .size(45.dp),
        Arrangement.Center,
        Alignment.CenterHorizontally,

        ) {

        Text(
            text = texto,
            fontSize = 35.sp,
            color = Color.White
        )
    }
}
