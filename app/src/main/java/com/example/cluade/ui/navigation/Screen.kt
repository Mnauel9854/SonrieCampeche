package com.example.cluade.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Login : Screen("login", "Login", Icons.Default.Home)
    object Registro : Screen("registro", "Registro", Icons.Default.Home)
    object Inicio : Screen("inicio", "Inicio", Icons.Default.Home)
    object Test : Screen("test", "Test", Icons.Default.Quiz)
    object Comunidad : Screen("comunidad", "Comunidad", Icons.Default.Group)
    object Chat : Screen("chat", "Chat", Icons.Default.Chat)
    object Ajustes : Screen("ajustes", "Ajustes", Icons.Default.Settings)

    // Nuevas pantallas de psicólogos y reportes
    object DirectorioPsicologos : Screen("directorio_psicologos", "Directorio de Psicólogos", Icons.Default.Psychology)
    object AgendarCita : Screen("agendar_cita/{psicologoId}", "Agendar Cita", Icons.Default.CalendarMonth) {
        fun createRoute(psicologoId: Long) = "agendar_cita/$psicologoId"
    }
    object ReporteAnonimo : Screen("reporte_anonimo", "Reporte Anónimo", Icons.Default.Report)
    object PsicologoReportes : Screen("psicologo_reportes", "Panel de Reportes", Icons.Default.Dashboard)
}

val bottomNavItems = listOf(
    Screen.Inicio,
    Screen.Test,
    Screen.Comunidad,
    Screen.Chat,
    Screen.Ajustes
)
