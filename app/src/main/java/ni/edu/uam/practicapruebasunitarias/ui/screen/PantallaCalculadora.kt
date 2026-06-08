package ni.edu.uam.practicapruebasunitarias.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import ni.edu.uam.practicapruebasunitarias.model.Calculadora

@Composable
fun PantallaCalculadora() {

    val calculadora = Calculadora()

    var resultado by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = {
                resultado = calculadora.sumar(5, 3).toString()
            }
        ) {
            Text("Sumar")
        }

        Button(
            onClick = {
                resultado = calculadora.restar(5, 3).toString()
            }
        ) {
            Text("Restar")
        }

        Text(
            text = resultado,
            modifier = Modifier.testTag("resultado")
        )
    }
}