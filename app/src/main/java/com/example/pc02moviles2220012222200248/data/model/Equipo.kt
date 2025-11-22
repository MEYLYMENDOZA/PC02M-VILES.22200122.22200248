package com.example.pc02moviles2220012222200248.data.model

/**
 * Data class que representa un Equipo de fútbol
 * Los nombres de atributos coinciden exactamente con los campos en Firestore
 */
data class Equipo(
    val nombre: String = "",
    val fundacion: String = "",
    val titulos: String = "",
    val imagenUrl: String = ""
)

