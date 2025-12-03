package com.example.control_pacientes.api
import android.util.Log
import com.example.control_pacientes.Vista.Noticia
import org.json.JSONException

suspend fun fetchNoticias(): List<Noticia> {
    val lista = mutableListOf<Noticia>()
    val response = ApiService.getNoticias()

    if (!response.has("NOTICIAS")) return emptyList()

    val noticiasJson = response.getJSONArray("NOTICIAS")
    for (i in 0 until noticiasJson.length()) {
        val obj = noticiasJson.getJSONObject(i)
        lista.add(
            Noticia(
                id = obj.optString("id_noticia", "-1").toInt(),
                titulo = obj.optString("titulo", ""),
                descripcion = obj.optString("descripcion", ""),
                imagen = obj.optString("imagen", ""),
                enlace = obj.optString("enlace", ""),
                fechaPublicacion = obj.optString("fecha_publicacion", "")
            )
        )
    }
    return lista
}