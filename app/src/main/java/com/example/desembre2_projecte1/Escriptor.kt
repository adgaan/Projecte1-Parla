package com.example.desembre2_projecte1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Escriptor(
    text: String,
    onTextChange: (String) -> Unit,
    onParlar: () -> Unit = {},
    carregant: Boolean = false
) {

    Column(
        modifier = Modifier
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 50.dp,
                bottom = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { onParlar() },
                enabled = text.isNotBlank() && !carregant,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7E57C2),
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFFD1C4E9),
                    disabledContentColor = Color.White
                ),
                modifier = Modifier.weight(1f).height(60.dp)
            ) {
                Text(
                    if (carregant) "…" else "\uD83D\uDD0A",
                    fontSize = 30.sp
                )
            }

            Button(
                onClick = {
                    if (text.isNotEmpty()) {
                        onTextChange(text.dropLast(1))
                    }
                },
                modifier = Modifier.weight(1f).height(60.dp)
            ) {
                Text(
                    "⌫",
                    fontSize = 30.sp
                )
            }

            Button(
                onClick = {
                    onTextChange("")
                },
                modifier = Modifier.weight(1f).height(60.dp)
            ) {
                Text(
                    "\uD83D\uDDD1\uFE0F",
                    fontSize = 30.sp
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun EscriptorPreview() {
    MaterialTheme {
        Escriptor(
            text = "",
            onTextChange = {}
        )
    }
}