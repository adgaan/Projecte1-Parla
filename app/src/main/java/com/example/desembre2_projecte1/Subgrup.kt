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
fun Subgrup(
    grupSeleccionat: String,
    onSubgrupSeleccionat: (String) -> Unit = {},
    onTornarEnrere: () -> Unit = {}
) {

    val context = LocalContext.current

    val subgrups = remember(grupSeleccionat) {
        val json = context.resources.openRawResource(R.raw.projecte1)
            .bufferedReader().use { it.readText() }

        val objecte = JSONObject(json)

        val grup = objecte.getJSONObject(grupSeleccionat)

        grup.keys().asSequence().toList()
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
                text = "Subgrup",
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
                onClick = {onSubgrupSeleccionat(subgrups[0])},
                modifier = Modifier.weight(1f)
            ) {
                Text(subgrups[0])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onSubgrupSeleccionat(subgrups[1])},
                modifier = Modifier.weight(1f)
            ) {
                Text(subgrups[1])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onSubgrupSeleccionat(subgrups[2])},
                modifier = Modifier.weight(1f)
            ) {
                Text(subgrups[2])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onSubgrupSeleccionat(subgrups[3])},
                modifier = Modifier.weight(1f)
            ) {
                Text(subgrups[3])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onSubgrupSeleccionat(subgrups[4])},
                modifier = Modifier.weight(1f)
            ) {
                Text(subgrups[4])
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SubgrupPreview() {
    MaterialTheme {
        Subgrup("treball")
    }
}