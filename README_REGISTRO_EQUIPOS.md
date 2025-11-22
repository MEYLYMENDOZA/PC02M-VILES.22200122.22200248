# 📱 Pantalla de Registro de Equipos - Android Compose + Firebase

## ✅ Archivos Creados

### 1. **Modelo de Datos**
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/model/Equipo.kt`
  - Data class con atributos: `nombre`, `fundacion`, `titulos`, `imagenUrl`
  - Constructor vacío para deserialización de Firestore

### 2. **Capa de Datos Remota**
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/remote/firebase/EquipoFirebaseDataSource.kt`
  - `agregarEquipo(equipo: Equipo)`: Agrega equipo a colección "equipos"
  - `obtenerEquipos()`: Obtiene lista de equipos
  - Manejo de excepciones con `Result<T>`

### 3. **Repositorio**
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/repository/EquipoRepository.kt`
  - Interfaz que define el contrato
  
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/repository/EquipoRepositoryImpl.kt`
  - Implementación que delega a Firebase

### 4. **ViewModel**
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/presentation/RegistroEquipoViewModel.kt`
  - Estado: `RegistroEquipoUiState`
  - Maneja 4 estados para campos de texto
  - Estados de UI: `isLoading`, `isSuccess`, `errorMessage`
  - Métodos: `onNombreChanged()`, `onFundacionChanged()`, `onTitulosChanged()`, `onImagenUrlChanged()`
  - Método: `guardarEquipo()` con validaciones

### 5. **Pantalla UI**
- `app/src/main/java/com/example/pc02moviles2220012222200248/data/presentation/RegistroEquipoScreen.kt`
  - Design Material 3
  - 4 `OutlinedTextField` con teclados apropiados:
    - Nombre: text
    - Fundación: numeric
    - Títulos: numeric
    - URL Imagen: uri
  - Botón que muestra `CircularProgressIndicator` mientras carga
  - Snackbar verde con mensaje "Equipo registrado correctamente"
  - Espera 1 segundo y navega automáticamente

### 6. **Inyección de Dependencias**
- `app/src/main/java/com/example/pc02moviles2220012222200248/di/ServiceLocator.kt`
  - Patrón Service Locator simple
  - Proporciona instancia única de `EquipoRepository`
  - Inicializa Firebase Firestore automáticamente

### 7. **MainActivity Actualizado**
- `app/src/main/java/com/example/pc02moviles2220012222200248/MainActivity.kt`
  - Integración con `RegistroEquipoScreen`
  - Factory para crear ViewModel con dependencias
  - Composable `AppContent()` lista para usar

## 🔧 Dependencias Agregadas

Se actualizaron los siguientes archivos:

### `gradle/libs.versions.toml`
- ✅ `firebaseBoM = "33.0.0"`
- ✅ `viewModelCompose = "2.8.0"`
- ✅ `firebase-firestore-ktx`
- ✅ `firebase-auth-ktx`
- ✅ `androidx-lifecycle-viewmodel-compose`

### `app/build.gradle.kts`
- ✅ Plugin: `com.google.gms.google-services`
- ✅ Todas las dependencias de Firebase y ViewModel

## 📋 Requisitos para Funcionar

### 1. Agregar google-services.json
Descarga desde Firebase Console y coloca en `app/google-services.json`

### 2. Configurar Firestore
- Crear colección llamada `"equipos"`
- Documentos con estructura:
  ```json
  {
    "nombre": "string",
    "fundacion": "string",
    "titulos": "string",
    "imagenUrl": "string"
  }
  ```

### 3. Reglas de Seguridad Firestore
```
match /equipos/{document=**} {
  allow read: if true;
  allow write: if request.auth != null;  // O true si es desarrollo
}
```

## 🎯 Flujo de Funcionamiento

```
Usuario ingresa datos en RegistroScreen
    ↓
ViewBinding → RegistroEquipoViewModel
    ↓
Validación de campos
    ↓
guardarEquipo() → equipoRepository.agregarEquipo()
    ↓
EquipoFirebaseDataSource.agregarEquipo()
    ↓
Firestore - Colección "equipos"
    ↓
UI actualiza: isLoading = false, isSuccess = true
    ↓
Snackbar verde aparece
    ↓
Delay 1 segundo
    ↓
onNavigateToHome() - Navega a pantalla principal
```

## 🚀 Cómo Usar en tu Proyecto

### Básico (ya está configurado en MainActivity)
```kotlin
@Composable
fun MiPantalla(onNavigateToHome: () -> Unit) {
    val equipoRepository = ServiceLocator.provideEquipoRepository()
    val viewModel: RegistroEquipoViewModel = viewModel(
        factory = RegistroEquipoViewModelFactory(equipoRepository)
    )
    
    RegistroEquipoScreen(
        viewModel = viewModel,
        onNavigateToHome = onNavigateToHome
    )
}
```

### Con Navigation (futura implementación)
```kotlin
// Ver archivo EJEMPLOS_EXTENSIONES.kt para más detalles
```

## 📚 Archivos de Documentación

- `REGISTRO_EQUIPOS_DOCUMENTACION.kt`: Documentación completa del sistema
- `EJEMPLOS_EXTENSIONES.kt`: Ejemplos de extensiones futuras

## 🎨 Características de la Pantalla

✅ Diseño limpio y moderno con Material Design 3  
✅ Validación de campos antes de guardar  
✅ Indicador de carga durante la operación  
✅ Feedback visual con Snackbar  
✅ Teclados específicos por tipo de dato  
✅ Soporte para scroll en pantallas pequeñas  
✅ Disable de campos mientras carga  
✅ Manejo de errores con mensajes claros  

## 🔍 Validaciones Implementadas

- ✅ Campos no vacíos (validación básica)
- ✅ Try-catch en Firebase para excepciones
- ✅ Estados de carga/error diferenciados
- ✅ Limpieza de campos después de guardar exitoso

## 💡 Próximas Mejoras Sugeridas

1. Agregar Hilt para DI más robusto
2. Integrar Coil para mostrar imágenes
3. Agregar Room para caché local
4. Navigation Compose para navegación entre pantallas
5. Validaciones más estrictas (URLs, años válidos, etc.)
6. Pantalla para listar equipos guardados
7. Edición de equipos existentes
8. Eliminación de equipos

## ✨ Notas Importantes

- Los nombres de atributos en `Equipo` coinciden exactamente con Firestore
- El constructor vacío en `Equipo` es NECESARIO para Firestore
- `ServiceLocator` maneja Singleton de `EquipoRepository`
- El snackbar espera 1 segundo antes de navegar (configurable)
- El ViewModel limpia campos automáticamente tras guardar
- Todos los errores se muestran en Snackbar rojo

## 📞 Soporte

Si tienes dudas sobre la implementación, revisa:
1. `REGISTRO_EQUIPOS_DOCUMENTACION.kt` - Explicación detallada
2. `EJEMPLOS_EXTENSIONES.kt` - Casos de uso adicionales
3. Los comentarios en cada archivo Kotlin

---

**¡Proyecto listo para funcionar! Solo falta configurar Firebase Console.** 🎉

