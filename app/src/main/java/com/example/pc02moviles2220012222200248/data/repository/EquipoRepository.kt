package com.example.pc02moviles2220012222200248.data.repository

import com.example.pc02moviles2220012222200248.data.model.Equipo

interface EquipoRepository {
    suspend fun agregarEquipo(equipo: Equipo): Result<Unit>
    suspend fun obtenerEquipos(): Result<List<Equipo>>
}

