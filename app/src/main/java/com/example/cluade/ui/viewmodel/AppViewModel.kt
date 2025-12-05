package com.example.cluade.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cluade.data.SessionManager
import com.example.cluade.data.database.AppDatabase
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.ProgresoSemanal
import com.example.cluade.data.model.RegistroDiario
import com.example.cluade.data.model.Usuario
import com.example.cluade.data.repository.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val sessionManager = SessionManager(application)

    // Inicializar la base de datos y repositorios
    private val database = AppDatabase.getDatabase(application)
    private val usuarioRepository = UsuarioRepository(database.usuarioDao())
    private val registroDiarioRepository = RegistroDiarioRepository(database.registroDiarioDao())
    private val publicacionRepository = PublicacionRepository(database.publicacionDao())
    private val resultadoTestRepository = ResultadoTestRepository(database.resultadoTestDao())
    private val ejercicioCompletadoRepository = EjercicioCompletadoRepository(database.ejercicioCompletadoDao())

    // Repositorios para nuevas funcionalidades
    private val psicologoRepository = PsicologoRepository(database.psicologoDao())
    private val citaRepository = CitaRepository(database.citaDao())
    private val reporteAnonimoRepository = ReporteAnonimoRepository(database.reporteAnonimoDao())

    private val _usuario = MutableStateFlow<Usuario?>(null)
    val usuario: StateFlow<Usuario?> = _usuario.asStateFlow()

    private val _estaLogueado = MutableStateFlow(false)
    val estaLogueado: StateFlow<Boolean> = _estaLogueado.asStateFlow()

    private val _estadoAnimoSeleccionado = MutableStateFlow<EstadoAnimo?>(null)
    val estadoAnimoSeleccionado: StateFlow<EstadoAnimo?> = _estadoAnimoSeleccionado.asStateFlow()

    private val _tipActual = MutableStateFlow("")
    val tipActual: StateFlow<String> = _tipActual.asStateFlow()

    private val _progresoSemanal = MutableStateFlow(
        ProgresoSemanal(
            diasActivos = 0,
            ejerciciosRealizados = 0,
            porcentajeBienestar = 0,
            semana = obtenerSemanaActual()
        )
    )
    val progresoSemanal: StateFlow<ProgresoSemanal> = _progresoSemanal.asStateFlow()

    private val _registrosDiarios = MutableStateFlow<List<RegistroDiario>>(emptyList())
    val registrosDiarios: StateFlow<List<RegistroDiario>> = _registrosDiarios.asStateFlow()

    private val _resultadosTests = MutableStateFlow<List<com.example.cluade.data.model.test.ResultadoTest>>(emptyList())
    val resultadosTests: StateFlow<List<com.example.cluade.data.model.test.ResultadoTest>> = _resultadosTests.asStateFlow()

    private val _publicaciones = MutableStateFlow<List<com.example.cluade.data.model.Publicacion>>(emptyList())
    val publicaciones: StateFlow<List<com.example.cluade.data.model.Publicacion>> = _publicaciones.asStateFlow()

    // Preferencias de usuario
    private val _notificacionesActivas = MutableStateFlow(true)
    val notificacionesActivas: StateFlow<Boolean> = _notificacionesActivas.asStateFlow()

    private val _idiomaSeleccionado = MutableStateFlow("Español")
    val idiomaSeleccionado: StateFlow<String> = _idiomaSeleccionado.asStateFlow()

    private val _temaOscuro = MutableStateFlow(false)
    val temaOscuro: StateFlow<Boolean> = _temaOscuro.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        verificarSesionGuardada()
        cargarPublicacionesIniciales()
        cargarPsicologosEjemplo()
    }

    // Funciones de autenticación
    fun iniciarSesion(nombre: String, email: String, contrasena: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                usuarioRepository.login(email, contrasena).fold(
                    onSuccess = { usuario ->
                        _usuario.value = usuario
                        _estaLogueado.value = true
                        sessionManager.saveSession(usuario.email, usuario.nombre, usuario.email)

                        // Cargar datos del usuario
                        cargarDatosUsuario(usuario.email)

                        _isLoading.value = false
                        onSuccess()
                    },
                    onFailure = { error ->
                        _isLoading.value = false
                        onError(error.message ?: "Error al iniciar sesión")
                    }
                )
            } catch (e: Exception) {
                _isLoading.value = false
                onError(e.message ?: "Error desconocido")
            }
        }
    }

    fun registrarUsuario(nombre: String, email: String, contrasena: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                usuarioRepository.registrarUsuario(nombre, email, contrasena).fold(
                    onSuccess = { usuario ->
                        _usuario.value = usuario
                        _estaLogueado.value = true
                        sessionManager.saveSession(usuario.email, usuario.nombre, usuario.email)

                        _isLoading.value = false
                        onSuccess()
                    },
                    onFailure = { error ->
                        _isLoading.value = false
                        onError(error.message ?: "Error al registrar usuario")
                    }
                )
            } catch (e: Exception) {
                _isLoading.value = false
                onError(e.message ?: "Error desconocido")
            }
        }
    }

    fun cerrarSesion() {
        _usuario.value = null
        _estaLogueado.value = false
        _estadoAnimoSeleccionado.value = null
        _tipActual.value = ""
        _registrosDiarios.value = emptyList()
        _resultadosTests.value = emptyList()

        sessionManager.clearSession()
    }

    // Funciones de estado de ánimo
    fun seleccionarEstadoAnimo(estado: EstadoAnimo) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch

            _estadoAnimoSeleccionado.value = estado
            val tips = EstadoAnimo.getTips(estado)
            _tipActual.value = tips.random()

            // Guardar en la base de datos
            registroDiarioRepository.guardarRegistro(email, estado)

            // Actualizar progreso
            actualizarProgreso()
        }
    }

    // Funciones de ejercicios
    fun incrementarEjercicios() {
        viewModelScope.launch {
            val progresoActual = _progresoSemanal.value
            _progresoSemanal.value = progresoActual.copy(
                ejerciciosRealizados = progresoActual.ejerciciosRealizados + 1
            )
            actualizarProgreso()
            guardarProgreso()
        }
    }

    fun registrarEjercicioCompletado(ejercicio: com.example.cluade.data.model.ejercicios.Ejercicio) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch
            ejercicioCompletadoRepository.registrarEjercicioCompletado(email, ejercicio)
            incrementarEjercicios()
        }
    }

    // Funciones de tests
    fun guardarResultadoTest(resultado: com.example.cluade.data.model.test.ResultadoTest) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch

            resultadoTestRepository.guardarResultado(
                email = email,
                resultado = resultado
            )

            _resultadosTests.value = _resultadosTests.value + resultado
            incrementarEjercicios()
        }
    }

    fun obtenerUltimoResultadoTest(tipo: com.example.cluade.data.model.test.TipoTest): com.example.cluade.data.model.test.ResultadoTest? {
        return _resultadosTests.value.filter { it.tipoTest == tipo }.maxByOrNull { it.fecha }
    }

    // Funciones de comunidad
    fun crearPublicacion(contenido: String, estadoAnimo: EstadoAnimo?) {
        viewModelScope.launch {
            val usuario = _usuario.value ?: return@launch

            publicacionRepository.crearPublicacion(
                autorEmail = usuario.email,
                autorNombre = usuario.nombre,
                contenido = contenido,
                estadoAnimo = estadoAnimo ?: EstadoAnimo.NORMAL
            )
        }
    }

    fun darLike(publicacionId: Long) {
        viewModelScope.launch {
            val publicacion = _publicaciones.value.find { it.id == publicacionId } ?: return@launch

            if (publicacion.likedByCurrentUser) {
                publicacionRepository.unlikePublicacion(publicacionId)
            } else {
                publicacionRepository.likePublicacion(publicacionId)
            }
        }
    }

    fun usuarioDioLike(publicacionId: String): Boolean {
        val usuario = _usuario.value ?: return false
        val id = publicacionId.toLongOrNull() ?: return false
        return _publicaciones.value.find { it.id == id }?.likedByCurrentUser ?: false
    }

    // Funciones de configuración
    fun cambiarNotificaciones(activas: Boolean) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch
            usuarioRepository.updateNotificaciones(email, activas)
            _notificacionesActivas.value = activas
            sessionManager.saveNotificacionesActivas(activas)
        }
    }

    fun cambiarIdioma(idioma: String) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch
            usuarioRepository.updateIdioma(email, idioma)
            _idiomaSeleccionado.value = idioma
            sessionManager.saveIdioma(idioma)
        }
    }

    fun cambiarTema(oscuro: Boolean) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch
            usuarioRepository.updateTema(email, oscuro)
            _temaOscuro.value = oscuro
            sessionManager.saveTemaOscuro(oscuro)
        }
    }

    fun cambiarContrasena(contrasenaActual: String, nuevaContrasena: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val email = _usuario.value?.email ?: return@launch

            usuarioRepository.cambiarPassword(email, contrasenaActual, nuevaContrasena).fold(
                onSuccess = {
                    onSuccess()
                },
                onFailure = { error ->
                    onError(error.message ?: "Error al cambiar contraseña")
                }
            )
        }
    }

    // Funciones privadas de utilidad
    private fun verificarSesionGuardada() {
        viewModelScope.launch {
            if (sessionManager.isLoggedIn()) {
                val userEmail = sessionManager.getUserEmail()
                val userName = sessionManager.getUserName()

                if (userEmail != null && userName != null) {
                    val usuario = usuarioRepository.getUsuarioByEmailSync(userEmail)
                    if (usuario != null) {
                        _usuario.value = usuario
                        _estaLogueado.value = true

                        // Cargar datos del usuario
                        cargarDatosUsuario(userEmail)
                    }
                }

                // Cargar preferencias guardadas
                cargarPreferencias()
            } else {
                cargarPreferencias()
            }
        }
    }

    private fun cargarDatosUsuario(email: String) {
        viewModelScope.launch {
            // Observar registros diarios
            registroDiarioRepository.getRegistrosUltimaSemana(email)
                .collect { registros ->
                    _registrosDiarios.value = registros
                    actualizarProgreso()
                }
        }

        viewModelScope.launch {
            // Observar publicaciones
            publicacionRepository.getAllPublicaciones()
                .collect { publicaciones ->
                    _publicaciones.value = publicaciones
                }
        }

        viewModelScope.launch {
            // Observar resultados de tests
            resultadoTestRepository.getResultadosByUsuario(email)
                .collect { resultados ->
                    _resultadosTests.value = resultados
                }
        }
    }

    private fun cargarPreferencias() {
        _temaOscuro.value = sessionManager.getTemaOscuro()
        _idiomaSeleccionado.value = sessionManager.getIdioma()
        _notificacionesActivas.value = sessionManager.getNotificacionesActivas()
    }

    private suspend fun actualizarProgreso() {
        val email = _usuario.value?.email ?: return

        val registrosEstaSemana = registroDiarioRepository.contarRegistrosUltimaSemana(email)
        val ejerciciosEstaSemana = ejercicioCompletadoRepository.contarEjerciciosUltimaSemana(email)

        _progresoSemanal.value = ProgresoSemanal(
            diasActivos = registrosEstaSemana,
            ejerciciosRealizados = ejerciciosEstaSemana,
            porcentajeBienestar = ProgresoSemanal.calcularPorcentajeBienestar(registrosEstaSemana),
            semana = obtenerSemanaActual()
        )

        guardarProgreso()
    }

    private fun guardarProgreso() {
        val progreso = _progresoSemanal.value
        sessionManager.saveProgreso(
            progreso.diasActivos,
            progreso.ejerciciosRealizados,
            progreso.porcentajeBienestar
        )
    }

    private fun obtenerSemanaActual(): String {
        val calendar = Calendar.getInstance()
        val format = SimpleDateFormat("dd MMM", Locale("es", "ES"))

        calendar.firstDayOfWeek = Calendar.MONDAY
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        val inicioSemana = format.format(calendar.time)

        calendar.add(Calendar.DAY_OF_YEAR, 6)
        val finSemana = format.format(calendar.time)

        return "Semana del $inicioSemana - $finSemana"
    }

    private fun cargarPublicacionesIniciales() {
        // Las publicaciones ahora vienen de la base de datos
        // Pero podemos agregar algunas iniciales para demostración
        viewModelScope.launch {
            val publicaciones = _publicaciones.value
            if (publicaciones.isEmpty()) {
                // Agregar publicaciones de ejemplo
                listOf(
                    Triple("María", "Hoy completé mi primera semana de meditación diaria. Me siento más tranquila y enfocada. ¡Gracias por el apoyo de esta comunidad!", EstadoAnimo.BIEN),
                    Triple("Carlos", "Compartiendo un tip: salir a caminar 10 minutos cuando me siento ansioso me ha ayudado muchísimo. ¿Qué hacen ustedes?", EstadoAnimo.NORMAL),
                    Triple("Ana", "Recuerden ser amables con ustedes mismos. Está bien tener días difíciles, es parte del proceso de crecimiento.", EstadoAnimo.TRISTE),
                    Triple("José", "¿Alguien más usa la técnica de respiración 4-7-8? Me ha funcionado genial para dormir mejor.", EstadoAnimo.ANSIOSO)
                ).forEach { (nombre, contenido, estado) ->
                    publicacionRepository.crearPublicacion(
                        autorEmail = "${nombre.lowercase()}@example.com",
                        autorNombre = nombre,
                        contenido = contenido,
                        estadoAnimo = estado
                    )
                }
            }
        }
    }

    fun obtenerEstadisticasDetalladas(): Map<String, Any> {
        val registrosEsteMes = _registrosDiarios.value.filter {
            val calendar = Calendar.getInstance()
            val mesActual = calendar.get(Calendar.MONTH)
            calendar.timeInMillis = it.fecha
            calendar.get(Calendar.MONTH) == mesActual
        }

        return mapOf(
            "totalRegistros" to _registrosDiarios.value.size,
            "registrosEsteMes" to registrosEsteMes.size,
            "ejerciciosCompletados" to _progresoSemanal.value.ejerciciosRealizados,
            "testsRealizados" to _resultadosTests.value.size,
            "publicacionesCreadas" to _publicaciones.value.filter {
                it.autor == _usuario.value?.nombre
            }.size
        )
    }

    fun clearError() {
        _errorMessage.value = null
    }

    // ============================================================================
    // NUEVAS FUNCIONES PARA PSICÓLOGOS, CITAS Y REPORTES ANÓNIMOS
    // ============================================================================

    // StateFlows para psicólogos
    val psicologosDisponibles: Flow<List<com.example.cluade.data.database.entities.PsicologoEntity>> =
        psicologoRepository.getAllPsicologosDisponibles()

    // Función para cargar psicólogos de ejemplo (llamar al inicio)
    fun cargarPsicologosEjemplo() {
        viewModelScope.launch {
            psicologoRepository.agregarPsicologosEjemplo()
        }
    }

    // Función para obtener psicólogo por ID
    suspend fun getPsicologoById(id: Long): com.example.cluade.data.database.entities.PsicologoEntity? {
        return psicologoRepository.getPsicologoById(id)
    }

    // Función para filtrar psicólogos por especialidad
    fun getPsicologosByEspecialidad(especialidad: String): Flow<List<com.example.cluade.data.database.entities.PsicologoEntity>> {
        return psicologoRepository.getPsicologosByEspecialidad(especialidad)
    }

    // StateFlows para citas
    fun getCitasUsuario(email: String): Flow<List<com.example.cluade.data.database.entities.CitaEntity>> {
        return citaRepository.getCitasByUsuario(email)
    }

    fun getCitasProximas(email: String): Flow<List<com.example.cluade.data.database.entities.CitaEntity>> {
        return citaRepository.getCitasProximas(email, System.currentTimeMillis())
    }

    // Función para agendar una cita
    fun agendarCita(
        psicologoId: Long,
        psicologoNombre: String,
        fechaHora: Long,
        motivo: String,
        modalidad: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            val email = _usuario.value?.email
            val nombre = _usuario.value?.nombre

            if (email == null || nombre == null) {
                onError("Debes iniciar sesión para agendar una cita")
                return@launch
            }

            citaRepository.agendarCita(
                usuarioEmail = email,
                usuarioNombre = nombre,
                psicologoId = psicologoId,
                psicologoNombre = psicologoNombre,
                fechaHora = fechaHora,
                motivo = motivo,
                modalidad = modalidad
            ).fold(
                onSuccess = { onSuccess() },
                onFailure = { error -> onError(error.message ?: "Error al agendar cita") }
            )
        }
    }

    // Función para cancelar una cita
    fun cancelarCita(citaId: Long, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                citaRepository.cancelarCita(citaId)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al cancelar cita")
            }
        }
    }

    // StateFlows para reportes anónimos
    val todosReportesAnonimos: Flow<List<com.example.cluade.data.database.entities.ReporteAnonimoEntity>> =
        reporteAnonimoRepository.getAllReportes()

    fun getReportesByEstado(estado: String): Flow<List<com.example.cluade.data.database.entities.ReporteAnonimoEntity>> {
        return reporteAnonimoRepository.getReportesByEstado(estado)
    }

    // Función para crear un reporte anónimo
    fun crearReporteAnonimo(
        nivelUrgencia: String,
        categoria: String,
        descripcion: String,
        edad: Int?,
        genero: String?,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            reporteAnonimoRepository.crearReporte(
                nivelUrgencia = nivelUrgencia,
                categoria = categoria,
                descripcion = descripcion,
                edad = edad,
                genero = genero
            ).fold(
                onSuccess = { codigo -> onSuccess(codigo) },
                onFailure = { error -> onError(error.message ?: "Error al crear reporte") }
            )
        }
    }

    // Función para buscar un reporte por código
    suspend fun getReporteByCodigo(codigo: String): com.example.cluade.data.database.entities.ReporteAnonimoEntity? {
        return reporteAnonimoRepository.getReporteByCodigo(codigo)
    }

    // Función para asignar un psicólogo a un reporte
    fun asignarPsicologoAReporte(reporteId: Long, psicologoEmail: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                reporteAnonimoRepository.asignarPsicologo(reporteId, psicologoEmail)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al asignar psicólogo")
            }
        }
    }

    // Función para responder a un reporte
    fun responderReporte(
        reporteId: Long,
        respuesta: String,
        recomendaciones: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                reporteAnonimoRepository.responderReporte(reporteId, respuesta, recomendaciones)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al responder reporte")
            }
        }
    }

    // Función para contar reportes críticos
    suspend fun contarReportesCriticos(): Int {
        return reporteAnonimoRepository.contarReportesCriticos()
    }
}
