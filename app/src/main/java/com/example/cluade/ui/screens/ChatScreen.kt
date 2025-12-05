package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.chatbot.ChatbotEngine
import com.example.cluade.ui.theme.LightBlueLight
import com.example.cluade.ui.theme.BlueMain
import com.example.cluade.ui.theme.BlueLight
import com.example.cluade.ui.theme.TextPrimary
import com.example.cluade.ui.theme.TextSecondary
import com.example.cluade.ui.viewmodel.AppViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class Mensaje(
    val texto: String,
    val esUsuario: Boolean,
    val hora: String
)

@Composable
fun ChatScreen(viewModel: AppViewModel? = null) {
    val estadoAnimo = if (viewModel != null) {
        viewModel.estadoAnimoSeleccionado.collectAsState().value
    } else {
        null
    }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var mensajeTexto by remember { mutableStateOf("") }
    var mensajes by remember {
        mutableStateOf(
            listOf(
                Mensaje(
                    "¡Hola! Soy tu asistente de bienestar de SonrieCampeche. Estoy aquí para escucharte y apoyarte. ¿Cómo te sientes hoy? 😊",
                    false,
                    obtenerHoraActual()
                )
            )
        )
    }
    var estaEscribiendo by remember { mutableStateOf(false) }

    // Auto-scroll al último mensaje
    LaunchedEffect(mensajes.size) {
        if (mensajes.isNotEmpty()) {
            listState.animateScrollToItem(mensajes.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFE1F5FE),  // Azul muy muy claro
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Chat de Apoyo",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueMain
                )
                Text(
                    text = "Estamos aquí para ti",
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }
        }

        // Mensajes
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(mensajes) { mensaje ->
                MensajeBubble(mensaje = mensaje)
            }

            // Indicador de escritura
            if (estaEscribiendo) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFB3E5FC)),  // Azul pálido fresco
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🤖", fontSize = 20.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFB2EBF2)  // Celeste muy pálido
                        ) {
                            Text(
                                text = "escribiendo...",
                                modifier = Modifier.padding(12.dp),
                                fontSize = 15.sp,
                                color = TextPrimary.copy(alpha = 0.6f),
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            )
                        }
                    }
                }
            }
        }

        // Input de mensaje
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = mensajeTexto,
                    onValueChange = { mensajeTexto = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Escribe un mensaje...") },
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BlueMain,
                        focusedLabelColor = BlueMain
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = {
                        if (mensajeTexto.isNotBlank()) {
                            val mensajeUsuario = mensajeTexto
                            mensajes = mensajes + Mensaje(
                                texto = mensajeUsuario,
                                esUsuario = true,
                                hora = obtenerHoraActual()
                            )
                            mensajeTexto = ""

                            // Simular delay de escritura del bot
                            coroutineScope.launch {
                                estaEscribiendo = true
                                delay(1000 + (mensajeUsuario.length * 20L)) // Delay proporcional al mensaje

                                // Generar respuesta inteligente
                                val historial = mensajes.filter { it.esUsuario }.map { it.texto }
                                val respuesta = ChatbotEngine.generarRespuesta(
                                    mensajeUsuario,
                                    estadoAnimo,
                                    historial
                                )

                                mensajes = mensajes + Mensaje(
                                    texto = respuesta,
                                    esUsuario = false,
                                    hora = obtenerHoraActual()
                                )
                                estaEscribiendo = false

                                // Enviar pregunta de seguimiento ocasionalmente
                                if (mensajes.size % 5 == 0) {
                                    delay(2000)
                                    estaEscribiendo = true
                                    delay(800)

                                    val preguntaSeguimiento = ChatbotEngine.generarPreguntaSeguimiento("")
                                    mensajes = mensajes + Mensaje(
                                        texto = preguntaSeguimiento,
                                        esUsuario = false,
                                        hora = obtenerHoraActual()
                                    )
                                    estaEscribiendo = false
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(BlueMain)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Enviar",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}

@Composable
fun MensajeBubble(mensaje: Mensaje) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (mensaje.esUsuario) Arrangement.End else Arrangement.Start
    ) {
        if (!mensaje.esUsuario) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFB3E5FC)),  // Azul pálido fresco
                contentAlignment = Alignment.Center
            ) {
                Text(text = "🤖", fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = if (mensaje.esUsuario) 16.dp else 4.dp,
                    bottomEnd = if (mensaje.esUsuario) 4.dp else 16.dp
                ),
                color = if (mensaje.esUsuario) BlueMain else Color(0xFFB2EBF2)  // Celeste muy pálido para mensajes del bot
            ) {
                Text(
                    text = mensaje.texto,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 15.sp,
                    color = if (mensaje.esUsuario) Color(0xFFFFFFFF) else Color(0xFF212121)  // Blanco para usuario, negro para bot
                )
            }
            Text(
                text = mensaje.hora,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

fun obtenerHoraActual(): String {
    val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
    return formatter.format(Date())
}
