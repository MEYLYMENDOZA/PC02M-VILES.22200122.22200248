package com.example.pc02moviles2220012222200248

/**
 * EJEMPLOS ADICIONALES Y POSIBLES EXTENSIONES
 */

/**
 * EJEMPLO 1: Si quieres agregar navegación con Navigation Compose
 *
 * En build.gradle.kts agregar:
 *
 * implementation("androidx.navigation:navigation-compose:2.8.0")
 *
 * Luego crear un archivo NavGraph.kt:
 *
 * @Composable
 * fun AppNavigation(navController: NavHostController) {
 *     NavHost(navController = navController, startDestination = "registro") {
 *         composable("registro") {
 *             val equipoRepository = ServiceLocator.provideEquipoRepository()
 *             val viewModel: RegistroEquipoViewModel = viewModel(
 *                 factory = RegistroEquipoViewModelFactory(equipoRepository)
 *             )
 *             RegistroEquipoScreen(
 *                 viewModel = viewModel,
 *                 onNavigateToHome = { navController.navigate("home") }
 *             )
 *         }
 *         composable("home") {
 *             HomeScreen()
 *         }
 *     }
 * }
 *
 * Y en MainActivity:
 *
 * @Composable
 * fun AppContent() {
 *     val navController = rememberNavController()
 *     AppNavigation(navController = navController)
 * }
 */

/**
 * EJEMPLO 2: Si quieres validar emails en Firebase Auth
 *
 * En EquipoViewModel agregar método:
 *
 * suspend fun autenticarUsuario(email: String, password: String) {
 *     try {
 *         val task = FirebaseAuth.getInstance()
 *             .signInWithEmailAndPassword(email, password)
 *         task.await()
 *         _uiState.value = _uiState.value.copy(isAuthenticated = true)
 *     } catch (e: Exception) {
 *         _uiState.value = _uiState.value.copy(
 *             errorMessage = e.message ?: "Error de autenticación"
 *         )
 *     }
 * }
 */

/**
 * EJEMPLO 3: Para agregar imagen desde URL usando Coil
 *
 * En build.gradle.kts agregar:
 *
 * implementation("io.coil-kt.coil3:coil-compose:3.0.0")
 *
 * En RegistroEquipoScreen, dentro de la Column:
 *
 * if (uiState.imagenUrl.isNotEmpty()) {
 *     AsyncImage(
 *         model = uiState.imagenUrl,
 *         contentDescription = "Imagen del equipo",
 *         modifier = Modifier
 *             .size(200.dp)
 *             .clip(RoundedCornerShape(8.dp)),
 *         contentScale = ContentScale.Crop
 *     )
 * }
 */

/**
 * EJEMPLO 4: Para mostrar lista de equipos guardados
 *
 * Crear new file: ListaEquiposScreen.kt
 *
 * @Composable
 * fun ListaEquiposScreen(
 *     viewModel: RegistroEquipoViewModel,
 *     onNavigateToRegistro: () -> Unit
 * ) {
 *     val uiState = viewModel.uiState.collectAsState().value
 *
 *     LazyColumn {
 *         items(equipos) { equipo ->
 *             EquipoCard(equipo = equipo)
 *         }
 *     }
 * }
 */

/**
 * EJEMPLO 5: Para guardar datos locales con Room
 *
 * En build.gradle.kts agregar:
 *
 * implementation("androidx.room:room-runtime:2.6.1")
 * implementation("androidx.room:room-ktx:2.6.1")
 * kapt("androidx.room:room-compiler:2.6.1")
 *
 * Luego crear:
 *
 * @Entity(tableName = "equipos")
 * data class EquipoEntity(
 *     @PrimaryKey(autoGenerate = true) val id: Int = 0,
 *     val nombre: String,
 *     val fundacion: String,
 *     val titulos: String,
 *     val imagenUrl: String
 * )
 */

/**
 * EJEMPLO 6: Para agregar Hilt en lugar de ServiceLocator
 *
 * En build.gradle.kts agregar:
 *
 * plugins {
 *     id("com.google.dagger.hilt.android") version "2.48"
 * }
 *
 * implementation("com.google.dagger:hilt-android:2.48")
 * kapt("com.google.dagger:hilt-compiler:2.48")
 *
 * Crear di/RepositoryModule.kt:
 *
 * @Module
 * @InstallIn(SingletonComponent::class)
 * object RepositoryModule {
 *     @Singleton
 *     @Provides
 *     fun provideEquipoRepository(
 *         firebaseDataSource: EquipoFirebaseDataSource
 *     ): EquipoRepository = EquipoRepositoryImpl(firebaseDataSource)
 *
 *     @Singleton
 *     @Provides
 *     fun provideEquipoFirebaseDataSource(
 *         firestore: FirebaseFirestore
 *     ): EquipoFirebaseDataSource = EquipoFirebaseDataSource(firestore)
 *
 *     @Singleton
 *     @Provides
 *     fun provideFirebaseFirestore(): FirebaseFirestore = Firebase.firestore
 * }
 */

// Este archivo es solo referencia de ejemplos

