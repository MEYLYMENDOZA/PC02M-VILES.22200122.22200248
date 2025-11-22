package com.example.pc02moviles2220012222200248

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pc02moviles2220012222200248.data.presentation.RegistroEquipoScreen
import com.example.pc02moviles2220012222200248.data.presentation.RegistroEquipoViewModel
import com.example.pc02moviles2220012222200248.data.repository.EquipoRepository
import com.example.pc02moviles2220012222200248.di.ServiceLocator
import com.example.pc02moviles2220012222200248.ui.theme.PC02MOVILES2220012222200248Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC02MOVILES2220012222200248Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppContent(
                        onNavigateToHome = {
                            // Aquí puedes navegar a la pantalla principal
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AppContent(onNavigateToHome: () -> Unit) {
    val equipoRepository = ServiceLocator.provideEquipoRepository()
    val registroViewModel: RegistroEquipoViewModel = viewModel(
        factory = RegistroEquipoViewModelFactory(equipoRepository)
    )

    RegistroEquipoScreen(
        viewModel = registroViewModel,
        onNavigateToHome = onNavigateToHome
    )
}

@Preview(showBackground = true)
@Composable
fun AppContentPreview() {
    PC02MOVILES2220012222200248Theme {
        AppContent(onNavigateToHome = {})
    }
}

class RegistroEquipoViewModelFactory(
    private val equipoRepository: EquipoRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : androidx.lifecycle.ViewModel> create(
        modelClass: Class<T>,
        extras: CreationExtras
    ): T {
        if (modelClass.isAssignableFrom(RegistroEquipoViewModel::class.java)) {
            return RegistroEquipoViewModel(equipoRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
