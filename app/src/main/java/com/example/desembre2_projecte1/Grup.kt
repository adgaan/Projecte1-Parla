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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.json.JSONObject

@Composable
fun Grup(onGrupSeleccionat: (String) -> Unit = {}){

    val context = LocalContext.current

    val grups = remember {
        val json = context.resources.openRawResource(R.raw.projecte1)
            .bufferedReader().use { it.readText() }

        val objecte = JSONObject(json)

        objecte.keys().asSequence().toList()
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
                onClick = {onGrupSeleccionat(grups[0])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[0])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[1])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[1])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[2])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[2])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onGrupSeleccionat(grups[3])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[3])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[4])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[4])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[5])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[5])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onGrupSeleccionat(grups[6])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[6])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[7])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[7])
            }

            Button(
                onClick = {onGrupSeleccionat(grups[8])},
                modifier = Modifier.weight(1f)
            ) {
                Text(grups[8])
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GrupPreview() {
    MaterialTheme {
        Grup()
    }
}