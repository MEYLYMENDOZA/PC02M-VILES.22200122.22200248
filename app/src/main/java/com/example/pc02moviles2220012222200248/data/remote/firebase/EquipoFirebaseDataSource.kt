package com.example.pc02moviles2220012222200248.data.remote.firebase

import com.example.pc02moviles2220012222200248.data.model.Equipo
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class EquipoFirebaseDataSource(private val firestore: FirebaseFirestore) {

    suspend fun agregarEquipo(equipo: Equipo): Result<Unit> = try {
        firestore.collection("equipos")
            .add(equipo)
            .await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun obtenerEquipos(): Result<List<Equipo>> = try {
        val equipos = firestore.collection("equipos")
            .get()
            .await()
            .toObjects(Equipo::class.java)
        Result.success(equipos)
    } catch (e: Exception) {
        Result.failure(e)
    }
}

