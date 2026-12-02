package com.example.desembre2_projecte1

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.nio.charset.StandardCharsets

/** Fa una crida POST autenticada a l'API d'OpenAI i retorna el cos de la resposta. */
internal object OpenAiHttp {
    suspend fun post(apiKey: String, url: String, jsonBody: String): ByteArray =
        withContext(Dispatchers.IO) {
            require(apiKey.isNotBlank()) {
                "Afegeix OPENAI_API_KEY a local.properties abans de fer crides."
            }

            val connection = URL(url).openConnection() as HttpURLConnection
            try {
                connection.requestMethod = "POST"
                connection.connectTimeout = 15_000
                connection.readTimeout = 60_000
                connection.setRequestProperty("Authorization", "Bearer $apiKey")
                connection.setRequestProperty("Content-Type", "application/json")
                connection.doOutput = true
                connection.outputStream.use {
                    it.write(jsonBody.toByteArray(StandardCharsets.UTF_8))
                }

                val status = connection.responseCode
                val responseStream = if (status in 200..299) {
                    connection.inputStream
                } else {
                    connection.errorStream
                }
                val response = responseStream?.use { it.readBytes() } ?: byteArrayOf()
                if (status !in 200..299) {
                    val details = String(response, StandardCharsets.UTF_8)
                    throw IOException("OpenAI ha respost HTTP $status: $details")
                }
                response
            } finally {
                connection.disconnect()
            }
        }
}