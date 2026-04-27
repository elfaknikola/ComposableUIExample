package com.example.composableuiexample

import android.R.attr.top
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composableuiexample.ui.theme.ComposableUIExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposableUIExampleTheme {
                //Counter()
                var count by remember { mutableStateOf(0) }
                Counter2(count, onIncrement = { count++ })
            }
        }
    }
}

@Composable
fun Counter() {
    //var count  = 0
    var count by rememberSaveable {mutableStateOf(0)}
    //var count by remember { mutableStateOf(0) }


    Column {
        Text("Count: $count", modifier = Modifier.padding(top = 25.dp), fontSize = 25.sp)

        Button(onClick = { count++ }) {
            Text("Increase")
        }
    }
}

@Composable
fun Counter2(
    count: Int,
    onIncrement: () -> Unit
) {
    Column {
        Text("Count: $count")
        Button(onClick = onIncrement) {
            Text("Increase")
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
    ComposableUIExampleTheme {
        //Greeting("Android")
    }
}