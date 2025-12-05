package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.ui.theme.LightBlueLight
import com.example.cluade.ui.theme.BlueMain
import com.example.cluade.ui.theme.BlueLight
import com.example.cluade.ui.viewmodel.AppViewModel

@Composable
fun AjustesScreen(
    viewModel: AppViewModel,
    onLogout: () -> Unit
) {
    val usuario by viewModel.usuario.collectAsState()
    val notificacionesActivas by viewModel.notificacionesActivas.collectAsState()
    val idiomaSeleccionado by viewModel.idiomaSeleccionado.collectAsState()
    val temaOscuro by viewModel.temaOscuro.collectAsState()

    var mostrarDialogoSalir by remember { mutableStateOf(false) }
    var mostrarDialogoNotificaciones by remember { mutableStateOf(false) }
    var mostrarDialogoIdioma by remember { mutableStateOf(false) }
    var mostrarDialogoTema by remember { mutableStateOf(false) }
    var mostrarDialogoCambiarContrasena by remember { mutableStateOf(false) }
    var mostrarDialogoAcercaDe by remember { mutableStateOf(false) }
    var mostrarDialogoEstadisticas by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "Ajustes",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Perfil del usuario
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFB3E5FC)  // Azul pálido fresco
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(BlueMain),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = usuario?.nombre?.first()?.uppercase() ?: "U",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = usuario?.nombre ?: "Usuario",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)  // Color oscuro para mejor visibilidad
                    )
                    Text(
                        text = usuario?.email ?: "",
                        fontSize = 14.sp,
                        color = Color(0xFF4A5568)  // Color gris oscuro para mejor visibilidad
                    )
                }
            }
        }

        // Estadísticas
        Text(
            text = "Mi Progreso",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 12.dp)
        )

        AjusteItem(
            icono = Icons.Default.Assessment,
            titulo = "Ver estadísticas detalladas",
            descripcion = "Progreso, tests y actividad",
            onClick = { mostrarDialogoEstadisticas = true }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "General",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Opciones generales
        AjusteItem(
            icono = Icons.Default.Notifications,
            titulo = "Notificaciones",
            descripcion = if (notificacionesActivas) "Activadas" else "Desactivadas",
            onClick = { mostrarDialogoNotificaciones = true }
        )

        AjusteItem(
            icono = Icons.Default.Language,
            titulo = "Idioma",
            descripcion = idiomaSeleccionado,
            onClick = { mostrarDialogoIdioma = true }
        )

        AjusteItem(
            icono = Icons.Default.DarkMode,
            titulo = "Tema",
            descripcion = if (temaOscuro) "Oscuro" else "Claro",
            onClick = { mostrarDialogoTema = true }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Privacidad y Seguridad",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 12.dp)
        )

        AjusteItem(
            icono = Icons.Default.Lock,
            titulo = "Cambiar contraseña",
            descripcion = "Actualiza tu contraseña",
            onClick = { mostrarDialogoCambiarContrasena = true }
        )

        AjusteItem(
            icono = Icons.Default.Security,
            titulo = "Privacidad",
            descripcion = "Controla tu información"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Soporte",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 12.dp)
        )

        AjusteItem(
            icono = Icons.Default.Help,
            titulo = "Ayuda y soporte",
            descripcion = "Preguntas frecuentes"
        )

        AjusteItem(
            icono = Icons.Default.Info,
            titulo = "Acerca de",
            descripcion = "Versión 1.0.0",
            onClick = { mostrarDialogoAcercaDe = true }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botón de cerrar sesión
        Button(
            onClick = { mostrarDialogoSalir = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Logout,
                contentDescription = "Cerrar sesión",
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = "Cerrar Sesión",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }

    // Diálogos
    if (mostrarDialogoSalir) {
        DialogoCerrarSesion(
            onDismiss = { mostrarDialogoSalir = false },
            onConfirm = {
                viewModel.cerrarSesion()
                onLogout()
                mostrarDialogoSalir = false
            }
        )
    }

    if (mostrarDialogoNotificaciones) {
        DialogoNotificaciones(
            activadas = notificacionesActivas,
            onDismiss = { mostrarDialogoNotificaciones = false },
            onConfirm = { activas ->
                viewModel.cambiarNotificaciones(activas)
                mostrarDialogoNotificaciones = false
            }
        )
    }

    if (mostrarDialogoIdioma) {
        DialogoIdioma(
            idiomaActual = idiomaSeleccionado,
            onDismiss = { mostrarDialogoIdioma = false },
            onConfirm = { idioma ->
                viewModel.cambiarIdioma(idioma)
                mostrarDialogoIdioma = false
            }
        )
    }

    if (mostrarDialogoTema) {
        DialogoTema(
            temaOscuro = temaOscuro,
            onDismiss = { mostrarDialogoTema = false },
            onConfirm = { oscuro ->
                viewModel.cambiarTema(oscuro)
                mostrarDialogoTema = false
            }
        )
    }

    if (mostrarDialogoCambiarContrasena) {
        DialogoCambiarContrasena(
            onDismiss = { mostrarDialogoCambiarContrasena = false },
            onConfirm = { actual, nueva ->
                viewModel.cambiarContrasena(
                    actual,
                    nueva,
                    onSuccess = { mostrarDialogoCambiarContrasena = false },
                    onError = { /* Mostrar error */ }
                )
            }
        )
    }

    if (mostrarDialogoAcercaDe) {
        DialogoAcercaDe(
            onDismiss = { mostrarDialogoAcercaDe = false }
        )
    }

    if (mostrarDialogoEstadisticas) {
        DialogoEstadisticas(
            viewModel = viewModel,
            onDismiss = { mostrarDialogoEstadisticas = false }
        )
    }
}

@Composable
fun AjusteItem(
    icono: ImageVector,
    titulo: String,
    descripcion: String,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFB2DFDB)  // Menta muy claro
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icono,
                contentDescription = titulo,
                tint = BlueMain,
                modifier = Modifier.size(28.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1A202C)  // Texto oscuro para contraste
                )
                Text(
                    text = descripcion,
                    fontSize = 13.sp,
                    color = Color(0xFF4A5568)  // Texto secundario oscuro
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Ir",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun DialogoCerrarSesion(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Cerrar Sesión") },
        text = { Text("¿Estás seguro de que quieres cerrar sesión?") },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Sí, cerrar sesión")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DialogoNotificaciones(
    activadas: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (Boolean) -> Unit
) {
    var notifActivas by remember { mutableStateOf(activadas) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Configurar Notificaciones") },
        text = {
            Column {
                Text(
                    text = "Recibe recordatorios y motivación diaria",
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Notificaciones", fontSize = 16.sp)
                    Switch(
                        checked = notifActivas,
                        onCheckedChange = { notifActivas = it }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(notifActivas) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DialogoIdioma(
    idiomaActual: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var idiomaSeleccionado by remember { mutableStateOf(idiomaActual) }
    val idiomas = listOf("Español", "English", "Français")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Seleccionar Idioma") },
        text = {
            Column {
                idiomas.forEach { idioma ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { idiomaSeleccionado = idioma }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = idiomaSeleccionado == idioma,
                            onClick = { idiomaSeleccionado = idioma }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(idioma, fontSize = 16.sp)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(idiomaSeleccionado) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DialogoTema(
    temaOscuro: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (Boolean) -> Unit
) {
    var temaSeleccionado by remember { mutableStateOf(temaOscuro) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Seleccionar Tema") },
        text = {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { temaSeleccionado = false }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = !temaSeleccionado,
                        onClick = { temaSeleccionado = false }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Tema Claro", fontSize = 16.sp)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { temaSeleccionado = true }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = temaSeleccionado,
                        onClick = { temaSeleccionado = true }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Tema Oscuro", fontSize = 16.sp)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(temaSeleccionado) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DialogoCambiarContrasena(
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var contrasenaActual by remember { mutableStateOf("") }
    var nuevaContrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Cambiar Contraseña") },
        text = {
            Column {
                OutlinedTextField(
                    value = contrasenaActual,
                    onValueChange = { contrasenaActual = it },
                    label = { Text("Contraseña actual") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    singleLine = true
                )
                OutlinedTextField(
                    value = nuevaContrasena,
                    onValueChange = { nuevaContrasena = it },
                    label = { Text("Nueva contraseña") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    singleLine = true
                )
                OutlinedTextField(
                    value = confirmarContrasena,
                    onValueChange = { confirmarContrasena = it },
                    label = { Text("Confirmar contraseña") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                if (error.isNotEmpty()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    when {
                        contrasenaActual.isEmpty() || nuevaContrasena.isEmpty() -> {
                            error = "Completa todos los campos"
                        }
                        nuevaContrasena.length < 6 -> {
                            error = "La contraseña debe tener al menos 6 caracteres"
                        }
                        nuevaContrasena != confirmarContrasena -> {
                            error = "Las contraseñas no coinciden"
                        }
                        else -> {
                            onConfirm(contrasenaActual, nuevaContrasena)
                        }
                    }
                }
            ) {
                Text("Cambiar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DialogoAcercaDe(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Acerca de SonrieCampeche") },
        text = {
            Column {
                Text(
                    text = "Versión 1.0.0",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "SonrieCampeche es tu aplicación de bienestar mental diseñada para ayudarte a mantener un seguimiento de tu estado emocional y brindarte herramientas para mejorar tu bienestar.\n\n" +
                            "Características:\n" +
                            "• Seguimiento de estado de ánimo\n" +
                            "• Tests psicológicos\n" +
                            "• Ejercicios de bienestar\n" +
                            "• Comunidad de apoyo\n" +
                            "• Chat motivacional\n\n" +
                            "© 2024 SonrieCampeche. Todos los derechos reservados.",
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun DialogoEstadisticas(
    viewModel: AppViewModel,
    onDismiss: () -> Unit
) {
    val estadisticas = remember { viewModel.obtenerEstadisticasDetalladas() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Mis Estadísticas") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EstadisticaItem(
                    icono = "📊",
                    titulo = "Total de registros",
                    valor = "${estadisticas["totalRegistros"]}"
                )
                EstadisticaItem(
                    icono = "📅",
                    titulo = "Registros este mes",
                    valor = "${estadisticas["registrosEsteMes"]}"
                )
                EstadisticaItem(
                    icono = "🏃",
                    titulo = "Ejercicios completados",
                    valor = "${estadisticas["ejerciciosCompletados"]}"
                )
                EstadisticaItem(
                    icono = "📝",
                    titulo = "Tests realizados",
                    valor = "${estadisticas["testsRealizados"]}"
                )
                EstadisticaItem(
                    icono = "💬",
                    titulo = "Publicaciones creadas",
                    valor = "${estadisticas["publicacionesCreadas"]}"
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
fun EstadisticaItem(
    icono: String,
    titulo: String,
    valor: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFB3E5FC))  // Azul pálido fresco
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icono,
            fontSize = 24.sp,
            modifier = Modifier.padding(end = 12.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = titulo,
                fontSize = 14.sp,
                color = Color(0xFF1A202C)  // Texto oscuro para contraste
            )
        }
        Text(
            text = valor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = BlueMain
        )
    }
}
