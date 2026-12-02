package com.example.desembre2_projecte1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject

@Composable
fun Paraules(
    grupSeleccionat: String,
    subgrupSeleccionat: String,
    onTornarEnrere: () -> Unit = {},
    onParaulaSeleccionada: (String) -> Unit = {}
) {

    val context = LocalContext.current

    val paraules = remember {
        val json = context.resources.openRawResource(R.raw.projecte1)
            .bufferedReader().use { it.readText() }

        val objecte = JSONObject(json)

        val grup = objecte.getJSONObject(grupSeleccionat)

        val subgrup = grup.getJSONArray(subgrupSeleccionat)

        (0 until subgrup.length()).map {
            subgrup.getString(it)
        }
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onTornarEnrere()},
                modifier = Modifier
            ) {
                Text("<")
            }
            Text(
                text = "Paraules",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada(paraules[0])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[0])
            }

            Button(
                onClick = {onParaulaSeleccionada(paraules[1])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[1])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada(paraules[2])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[2])
            }

            Button(
                onClick = {onParaulaSeleccionada(paraules[3])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[3])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada(paraules[4])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[4])
            }

            Button(
                onClick = {onParaulaSeleccionada(paraules[5])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[5])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada(paraules[6])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[6])
            }

            Button(
                onClick = {onParaulaSeleccionada(paraules[7])},
                modifier = Modifier.weight(1f)
            ) {
                Text(paraules[7])
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ParaulesPreview() {
    MaterialTheme {
        Paraules(
            grupSeleccionat = "treball",
            subgrupSeleccionat = "professions"
        )
    }
}