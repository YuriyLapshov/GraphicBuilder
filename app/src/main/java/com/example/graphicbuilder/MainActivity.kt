package com.example.graphicbuilder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.graphicbuilder.ui.theme.GraphicBuilderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GraphicBuilderTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainPage(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainPage(modifier: Modifier = Modifier) {
    var xmin by remember { mutableFloatStateOf(-3f) }
    var xmax by remember { mutableFloatStateOf(6f) }
    var xmin_str by remember { mutableStateOf("-3") }
    var xmax_str by remember { mutableStateOf("6") }
    Column(
        modifier = modifier
            .imePadding()
            .navigationBarsPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
       Box(modifier = Modifier
           .size(350.dp)
           .background(Color.White)) {
           Canvas(modifier = Modifier.fillMaxSize()) {
               val cx = size.width / 2
               val cy = size.height / 2
               val r: Float = ((size.width * 1) / 2).toFloat()
               drawLine(
                   color = Color.Blue,
                   start = Offset(x = (cx - (size.width * 0.9) / 2).toFloat(), y = cy),
                   end = Offset(x = (cx + (size.width * 0.9) / 2).toFloat(), y = cy),
                   strokeWidth = 2.0f
               )
               val xmin_pos = (cx - (size.width * 0.8) / 2).toFloat()
               val xmax_pos = (cx + (size.width * 0.8) / 2).toFloat()
               val one_x = ((xmax_pos - xmin_pos) / (xmax - xmin)).toFloat()
               val cycle_step = (xmax - xmin) / 100
               for (i in 0..100 ) {
                   val cir_x =  xmin_pos + (i * cycle_step) * one_x
                   val cur_x = xmin + i * cycle_step
                   val cir_y = cy - cur_x * 10
                   if (cir_x > 2f && cir_x < size.width - 2f &&
                       cir_y > 2f && cir_y < size.height - 2f) {
                       drawCircle(
                           color = Color.Red,
                           center = Offset(
                               x = cir_x,
                               y = cir_y
                           ),
                           radius = 2f
                       )
                   }

               }

               if ((xmin <= 0) && (xmax >=0))
               {
                   val ord_x = (xmin_pos - (xmin * one_x)) //Вычисляем X оси ординат
                   drawLine(color = Color.Blue,
                       start = Offset (x = ord_x, y = cy - (size.height * 0.9f) / 2),
                       end = Offset(x = ord_x,
                           y = cy + (size.height * 0.9f) / 2),
                   strokeWidth = 2.0f)
               }


           }

       }
        OutlinedTextField(
            value = xmin_str,
            onValueChange = { xmin_str = it },
            label = {Text(text = "Минимальный X") }
            )
        OutlinedTextField(
            value = xmax_str,
            onValueChange = { xmax_str = it },
            label = {Text(text = "Максимальный X") }
        )
        Button(onClick = {
            xmin = xmin_str.toFloatOrNull() ?: 0f
            xmax = xmax_str.toFloatOrNull() ?: 0f

        }) { Text(text = "Нарисовать")}

    }

}

