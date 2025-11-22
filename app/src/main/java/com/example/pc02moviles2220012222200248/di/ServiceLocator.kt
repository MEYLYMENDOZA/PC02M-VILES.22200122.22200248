package com.example.pc02moviles2220012222200248.di

import com.example.pc02moviles2220012222200248.data.remote.firebase.EquipoFirebaseDataSource
import com.example.pc02moviles2220012222200248.data.repository.EquipoRepository
import com.example.pc02moviles2220012222200248.data.repository.EquipoRepositoryImpl
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

/**
 * Contenedor de inyección de dependencias simple
 * En una app más grande, considera usar Hilt
 */
object ServiceLocator {

    private var equipoRepository: EquipoRepository? = null

    fun provideEquipoRepository(): EquipoRepository {
        return equipoRepository ?: run {
            val firestore = Firebase.firestore
            val firebaseDataSource = EquipoFirebaseDataSource(firestore)
            EquipoRepositoryImpl(firebaseDataSource).also {
                equipoRepository = it
            }
        }
    }
}

