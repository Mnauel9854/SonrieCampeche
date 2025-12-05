package com.example.cluade.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.model.ejercicios.Ejercicio
import com.example.cluade.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioDetalleScreen(
    ejercicio: Ejercicio,
    onBack: () -> Unit,
    onComplete: () -> Unit
) {
    var pasoActual by remember { mutableStateOf(0) }
    var enProgreso by remember { mutableStateOf(false) }
    var completado by remember { mutableStateOf(false) }
    var tiempoRestante by remember { mutableStateOf(0) }
    val coroutineScope = rememberCoroutineScope()

    if (completado) {
        EjercicioCompletadoScreen(
            ejercicio = ejercicio,
            onBack = {
                onComplete()
                onBack()
            }
        )
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(ejercicio.titulo) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = BlueMain,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
                    .padding(padding)
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Emoji y descripción
                Text(
                    text = ejercicio.emoji,
                    fontSize = 64.sp,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(bottom = 16.dp)
                )

                Text(
                    text = ejercicio.descripcion,
                    fontSize = 16.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp)
                )

                // Progreso
                Text(
                    text = "Paso ${pasoActual + 1} de ${ejercicio.pasos.size}",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LinearProgressIndicator(
                    progress = { (pasoActual + 1) / ejercicio.pasos.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = BlueMain,
                    trackColor = SoftGray
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Paso actual
                val paso = ejercicio.pasos[pasoActual]

                AnimatedContent(
                    targetState = pasoActual,
                    transitionSpec = {
                        slideInHorizontally { it } + fadeIn() togetherWith
                                slideOutHorizontally { -it } + fadeOut()
                    },
                    label = "paso"
                ) { _ ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFA5D6A7)  // Verde muy pálido
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Paso ${paso.numero}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = BlueMain,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )

                            Text(
                                text = paso.instruccion,
                                fontSize = 18.sp,
                                color = Color(0xFF1A202C),  // Texto oscuro para contraste
                                lineHeight = 28.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 24.dp)
                            )

                            // Temporizador si el paso tiene duración
                            if (paso.duracionSegundos > 0 && enProgreso) {
                                Text(
                                    text = "${tiempoRestante}s",
                                    fontSize = 48.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BlueMain,
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )

                                LinearProgressIndicator(
                                    progress = { 1 - (tiempoRestante.toFloat() / paso.duracionSegundos) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(4.dp)),
                                    color = BlueMain,
                                    trackColor = SoftGray
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Botón de acción
                Button(
                    onClick = {
                        if (paso.duracionSegundos > 0 && !enProgreso) {
                            // Iniciar temporizador
                            enProgreso = true
                            tiempoRestante = paso.duracionSegundos
                            coroutineScope.launch {
                                while (tiempoRestante > 0) {
                                    delay(1000)
                                    tiempoRestante--
                                }
                                enProgreso = false
                                // Auto avanzar al siguiente paso
                                if (pasoActual < ejercicio.pasos.size - 1) {
                                    pasoActual++
                                } else {
                                    completado = true
                                }
                            }
                        } else {
                            // Avanzar al siguiente paso
                            if (pasoActual < ejercicio.pasos.size - 1) {
                                pasoActual++
                                enProgreso = false
                            } else {
                                completado = true
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BlueMain
                    ),
                    enabled = !enProgreso || paso.duracionSegundos == 0
                ) {
                    Text(
                        text = if (enProgreso) "En progreso..." else if (pasoActual < ejercicio.pasos.size - 1) "Siguiente" else "Finalizar",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Botón para saltar (solo si no está en progreso)
                if (!enProgreso && paso.duracionSegundos > 0) {
                    TextButton(
                        onClick = {
                            if (pasoActual < ejercicio.pasos.size - 1) {
                                pasoActual++
                            } else {
                                completado = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Text("Saltar este paso")
                    }
                }
            }
        }
    }
}

@Composable
fun EjercicioCompletadoScreen(
    ejercicio: Ejercicio,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icono de éxito
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(60.dp))
                .background(SuccessGreen.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Completado",
                modifier = Modifier.size(64.dp),
                tint = SuccessGreen
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "¡Ejercicio Completado!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = ejercicio.titulo,
            fontSize = 20.sp,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Beneficios
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFB3E5FC)  // Azul pálido fresco
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Text(
                        text = "✨",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "Beneficios",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)  // Texto oscuro para contraste
                    )
                }

                ejercicio.beneficios.forEachIndexed { index, beneficio ->
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp)
                    ) {
                        Text(
                            text = "• ",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = BlueMain
                        )
                        Text(
                            text = beneficio,
                            fontSize = 16.sp,
                            color = Color(0xFF1A202C),  // Texto oscuro para contraste
                            lineHeight = 24.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Botón volver
        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BlueMain
            )
        ) {
            Text(
                text = "Volver al Inicio",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
