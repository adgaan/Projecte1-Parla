package com.example.desembre2_projecte1

import org.json.JSONArray
import org.json.JSONObject
import java.nio.charset.StandardCharsets

private const val PROMPT_SISTEMA =
    "En el context d'una aplicació CAA per a persones afasiques et passaré una llista de " +
            "paraules ordenades que ha escollit l'usuari i cal que hi afegeixis la gramatica " +
            "necessària per a que tingui sentit. dona només la frase sense res addicional."

/** Converteix la llista de paraules escollides en una frase gramaticalment correcta. */
class FraseApi(private val apiKey: String) {
    suspend fun afegirGramatica(paraules: String): String {
        val request = JSONObject()
            .put("model", "openai/gpt-oss-20b") // el mateix model que fa servir a TextApi
            .put(
                "messages",
                JSONArray()
                    .put(JSONObject().put("role", "system").put("content", PROMPT_SISTEMA))
                    .put(JSONObject().put("role", "user").put("content", paraules))
            )

        val responseBytes = OpenAiHttp.post(
            apiKey = apiKey,
            url = "https://api.groq.com/openai/v1/chat/completions",
            jsonBody = request.toString()
        )
        return JSONObject(String(responseBytes, StandardCharsets.UTF_8))
            .getJSONArray("choices")
            .getJSONObject(0)
            .getJSONObject("message")
            .getString("content")
            .trim()
    }
}