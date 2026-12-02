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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Basic(onParaulaSeleccionada: (String) -> Unit = {}){
    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada("Sí")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Sí")
            }

            Button(
                onClick = {onParaulaSeleccionada("No")},
                modifier = Modifier.weight(1f)
            ) {
                Text("No")
            }

            Button(
                onClick = {onParaulaSeleccionada("Vull")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Vull")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada("No vull")},
                modifier = Modifier.weight(1f)
            ) {
                Text("No vull")
            }

            Button(
                onClick = {onParaulaSeleccionada("Necessito")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Necessito")
            }

            Button(
                onClick = {onParaulaSeleccionada("Ajuda")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Ajuda")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {onParaulaSeleccionada("Gràcies")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Gràcies")
            }

            Button(
                onClick = {onParaulaSeleccionada("Tu")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Tu")
            }

            Button(
                onClick = {onParaulaSeleccionada("Nosaltres")},
                modifier = Modifier.weight(1f)
            ) {
                Text("Nosaltres")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BasicPreview() {
    MaterialTheme {
        Basic()
    }
}