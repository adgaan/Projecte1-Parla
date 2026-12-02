package com.example.desembre2_projecte1

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File

/** Demana a l'API de text a veu un fitxer d'àudio MP3. */
class TtsApi(private val apiKey: String) {
    /** Genera l'àudio en segon pla i el desa temporalment a la memòria cau de l'app. */
    suspend fun generateSpeech(text: String, cacheDir: File): File {
        val request = JSONObject()
            .put("model", "gpt-4o-mini-tts")
            .put("voice", "alloy")
            .put("input", text)
            .put("instructions", "Parla en català, amb pronunciació natural de Catalunya.")
            .put("response_format", "mp3")

        val audio = OpenAiHttp.post(
            apiKey = apiKey,
            url = "https://api.openai.com/v1/audio/speech",
            jsonBody = request.toString()
        )
        return withContext(Dispatchers.IO) {
            File.createTempFile("openai-speech-", ".mp3", cacheDir).apply {
                writeBytes(audio)
            }
        }
    }
}