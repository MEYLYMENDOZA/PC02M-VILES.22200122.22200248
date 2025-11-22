package com.example.pc02moviles2220012222200248.data.repository

import com.example.pc02moviles2220012222200248.data.model.Equipo
import com.example.pc02moviles2220012222200248.data.remote.firebase.EquipoFirebaseDataSource

class EquipoRepositoryImpl(
    private val firebaseDataSource: EquipoFirebaseDataSource
) : EquipoRepository {

    override suspend fun agregarEquipo(equipo: Equipo): Result<Unit> {
        return firebaseDataSource.agregarEquipo(equipo)
    }

    override suspend fun obtenerEquipos(): Result<List<Equipo>> {
        return firebaseDataSource.obtenerEquipos()
    }
}

