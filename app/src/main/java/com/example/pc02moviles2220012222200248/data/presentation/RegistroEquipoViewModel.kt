package com.example.pc02moviles2220012222200248.data.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pc02moviles2220012222200248.data.model.Equipo
import com.example.pc02moviles2220012222200248.data.repository.EquipoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RegistroEquipoUiState(
    val nombre: String = "",
    val fundacion: String = "",
    val titulos: String = "",
    val imagenUrl: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class RegistroEquipoViewModel(
    private val equipoRepository: EquipoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegistroEquipoUiState())
    val uiState: StateFlow<RegistroEquipoUiState> = _uiState.asStateFlow()

    fun onNombreChanged(nombre: String) {
        _uiState.value = _uiState.value.copy(nombre = nombre)
    }

    fun onFundacionChanged(fundacion: String) {
        _uiState.value = _uiState.value.copy(fundacion = fundacion)
    }

    fun onTitulosChanged(titulos: String) {
        _uiState.value = _uiState.value.copy(titulos = titulos)
    }

    fun onImagenUrlChanged(imagenUrl: String) {
        _uiState.value = _uiState.value.copy(imagenUrl = imagenUrl)
    }

    fun guardarEquipo() {
        val currentState = _uiState.value

        // Validación básica
        if (currentState.nombre.isBlank() || currentState.fundacion.isBlank() ||
            currentState.titulos.isBlank() || currentState.imagenUrl.isBlank()
        ) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Todos los campos son requeridos"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            val equipo = Equipo(
                nombre = currentState.nombre.trim(),
                fundacion = currentState.fundacion.trim(),
                titulos = currentState.titulos.trim(),
                imagenUrl = currentState.imagenUrl.trim()
            )

            val result = equipoRepository.agregarEquipo(equipo)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isSuccess = true,
                    errorMessage = null
                )
                // Limpiar los campos después del éxito
                limpiarCampos()
            }.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = exception.message ?: "Error al guardar el equipo"
                )
            }
        }
    }

    fun limpiarCampos() {
        _uiState.value = RegistroEquipoUiState()
    }

    fun limpiarError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

