package com.moviles.eventify.network

import com.google.gson.Gson
import com.moviles.eventify.model.DniResponse
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Call
import okhttp3.Callback
import java.io.IOException

class ApiDniService {
    private val client = OkHttpClient()

    fun buscarDni(
        dni: String,
        callback: (String) -> Unit
    ) {
        val request = Request.Builder()
            .url("https://api.factiliza.com/v1/dni/info/$dni")
            .addHeader(
                "Authorization",
                "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI0MTU3MSJ9.0y-uhnoaOzghs8IYkmexw-aquJBWk1rjWh51kDH8-Co"
            )
            .build()

        client.newCall(request).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {
                callback("Error: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                if (body == null) { // [CORREGIDO] Se cambió '=' por '==' para la comparación
                    callback("Sin Respuesta") // [CORREGIDO] Se cambió 'Callback' (mayúscula) por 'callback' (la función lambda enviada como parámetro)
                    return
                }
                try {
                    val gson = Gson()
                    val persona = gson.fromJson(
                        body,
                        DniResponse::class.java
                    )

                    if (persona.data == null) {
                        callback("DNI no encontrado")
                        return
                    }

                    // Se mapearon los campos recibidos y se invocó el callback
                    val nombreCompleto =
                        "${persona.data.nombres} " +
                                "${persona.data.apellidoPaterno} " +
                                "${persona.data.apellidoMaterno}"
                    callback(nombreCompleto)

                } catch (e: Exception) {
                    callback("Error: ${e.message}")
                }
            }
        })
    }
}