package com.example.desembre2_projecte1

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun App() {

    var mostrarGrup by remember { mutableStateOf(true) }
    var mostrarSubgrup by remember { mutableStateOf(false) }
    var mostrarParaules by remember { mutableStateOf(false) }

    var grupSeleccionat by remember { mutableStateOf("") }
    var subgrupSeleccionat by remember { mutableStateOf("") }

    var text by remember { mutableStateOf("") }

    // --- LLM + TTS ---
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val fraseApi = remember { FraseApi(BuildConfig.OPENAI_API_KEY) }
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var carregant by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        var motor: TextToSpeech? = null
        motor = TextToSpeech(context) { estat ->
            if (estat == TextToSpeech.SUCCESS) {
                motor?.language = Locale("ca", "ES")
            }
        }
        tts = motor
        onDispose {
            motor.stop()
            motor.shutdown()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Escriptor(
            text = text,
            onTextChange = { text = it },
            carregant = carregant,
            onParlar = {
                scope.launch {
                    carregant = true
                    try {
                        // 1) El LLM afegeix la gramàtica (si falla, es llegeixen les paraules tal qual)
                        val frase = try {
                            fraseApi.afegirGramatica(text)
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            text
                        }

                        // 2) TTS d'Android
                        tts?.speak(frase, TextToSpeech.QUEUE_FLUSH, null, "frase")
                    } finally {
                        carregant = false
                    }
                }
            }
        )

        Basic(
            onParaulaSeleccionada = { paraula ->
                text = text + paraula + " "
            }
        )

        if (mostrarGrup) {
            Grup(
                onGrupSeleccionat = { grup ->
                    grupSeleccionat = grup
                    mostrarGrup = false
                    mostrarSubgrup = true
                }
            )
        }

        if (mostrarSubgrup) {
            Subgrup(
                grupSeleccionat = grupSeleccionat,
                onSubgrupSeleccionat = { subgrup ->
                    subgrupSeleccionat = subgrup
                    mostrarSubgrup = false
                    mostrarParaules = true
                },
                onTornarEnrere = {
                    mostrarSubgrup = false
                    mostrarGrup = true
                }
            )
        }

        if (mostrarParaules) {
            Paraules(
                grupSeleccionat = grupSeleccionat,
                subgrupSeleccionat = subgrupSeleccionat,
                onParaulaSeleccionada = { paraula ->
                    text = text + paraula + " "
                },
                onTornarEnrere = {
                    mostrarParaules = false
                    mostrarSubgrup = true
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    MaterialTheme {
        App()
    }
}