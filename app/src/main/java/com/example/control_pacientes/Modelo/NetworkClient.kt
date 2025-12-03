package com.example.control_pacientes.Modelo



import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody

object NetworkClient {
    val client = OkHttpClient()

    fun get(url: String): String {
        val req = Request.Builder().url(url).build()
        val res = client.newCall(req).execute()
        return res.body?.string() ?: ""
    }

    fun post(url: String, form: RequestBody): String {
        val req = Request.Builder().url(url).post(form).build()
        val res = client.newCall(req).execute()
        return res.body?.string() ?: ""
    }
}
