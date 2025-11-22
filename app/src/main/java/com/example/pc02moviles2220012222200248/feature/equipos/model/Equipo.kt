package com.example.pc02moviles2220012222200248.feature.equipos.model

data class Equipo(
    val id: String = "",
    val nombre: String = "",
    val logoUrl: String = "",
    val anioFundacion: Int? = null,
    val puntos: Int = 0
)
