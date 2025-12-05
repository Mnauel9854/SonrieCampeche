package com.example.cluade.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.R
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.ejercicios.Ejercicio
import com.example.cluade.data.model.ejercicios.EjerciciosRepository
import com.example.cluade.ui.theme.*
import com.example.cluade.ui.viewmodel.AppViewModel

@Composable
fun InicioScreen(
    viewModel: AppViewModel,
    onNavigateToDirectorioPsicologos: () -> Unit = {},
    onNavigateToReporteAnonimo: () -> Unit = {}
) {
    val usuario by viewModel.usuario.collectAsState()
    val estadoAnimoSeleccionado by viewModel.estadoAnimoSeleccionado.collectAsState()
    val tipActual by viewModel.tipActual.collectAsState()
    val progresoSemanal by viewModel.progresoSemanal.collectAsState()

    var ejercicioSeleccionado by remember { mutableStateOf<Ejercicio?>(null) }
    val scrollState = rememberScrollState()

    if (ejercicioSeleccionado != null) {
        EjercicioDetalleScreen(
            ejercicio = ejercicioSeleccionado!!,
            onBack = { ejercicioSeleccionado = null },
            onComplete = {
                viewModel.incrementarEjercicios()
            }
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        // Logo con fondo suave
        Box(
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 16.dp)
                .clip(RoundedCornerShape(60.dp))
                .background(Color(0xFFB2EBF2))  // Celeste muy pálido
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo SonrieCampeche",
                modifier = Modifier.size(100.dp)
            )
        }

        // Mensaje de bienvenida
        usuario?.let { user ->
            Text(
                text = "Bienvenido, ${user.nombre}",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Text(
            text = "¿Cómo te sientes hoy?",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Título de selección de estado de ánimo
        Text(
            text = "Selecciona tu estado de ánimo",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Selector de estados de ánimo en grid 2x2
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EstadoAnimoCard(
                    estado = EstadoAnimo.BIEN,
                    isSelected = estadoAnimoSeleccionado == EstadoAnimo.BIEN,
                    onSelect = { viewModel.seleccionarEstadoAnimo(EstadoAnimo.BIEN) },
                    modifier = Modifier.weight(1f)
                )
                EstadoAnimoCard(
                    estado = EstadoAnimo.NORMAL,
                    isSelected = estadoAnimoSeleccionado == EstadoAnimo.NORMAL,
                    onSelect = { viewModel.seleccionarEstadoAnimo(EstadoAnimo.NORMAL) },
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EstadoAnimoCard(
                    estado = EstadoAnimo.TRISTE,
                    isSelected = estadoAnimoSeleccionado == EstadoAnimo.TRISTE,
                    onSelect = { viewModel.seleccionarEstadoAnimo(EstadoAnimo.TRISTE) },
                    modifier = Modifier.weight(1f)
                )
                EstadoAnimoCard(
                    estado = EstadoAnimo.ANSIOSO,
                    isSelected = estadoAnimoSeleccionado == EstadoAnimo.ANSIOSO,
                    onSelect = { viewModel.seleccionarEstadoAnimo(EstadoAnimo.ANSIOSO) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Mostrar tip si se seleccionó un estado de ánimo
        AnimatedVisibility(
            visible = tipActual.isNotEmpty(),
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically(),
            modifier = Modifier.padding(top = 24.dp)
        ) {
            TipCard(tip = tipActual)
        }

        // Sección de progreso semanal
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Progreso Semanal",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 16.dp)
        )

        ProgresoSemanalCard(
            diasActivos = progresoSemanal.diasActivos,
            ejerciciosRealizados = progresoSemanal.ejerciciosRealizados,
            porcentajeBienestar = progresoSemanal.porcentajeBienestar,
            semana = progresoSemanal.semana
        )

        // Apoyo Profesional
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Apoyo Profesional",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A202C),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Card Directorio de Psicólogos
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToDirectorioPsicologos() },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF4FC3F7).copy(alpha = 0.1f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "👨‍⚕️",
                        fontSize = 40.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Directorio de Psicólogos",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color(0xFF0277BD)
                    )
                    Text(
                        text = "Agendar cita",
                        fontSize = 11.sp,
                        color = Color(0xFF4A5568),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Card Reporte Anónimo
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigateToReporteAnonimo() },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF9C27B0).copy(alpha = 0.1f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "📝",
                        fontSize = 40.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Reporte Anónimo",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color(0xFF6A1B9A)
                    )
                    Text(
                        text = "100% confidencial",
                        fontSize = 11.sp,
                        color = Color(0xFF4A5568),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        // Ejercicios recomendados
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Ejercicios Recomendados",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
            modifier = Modifier.padding(bottom = 16.dp)
        )

        val ejerciciosRecomendados = remember {
            EjerciciosRepository.obtenerTodosLosEjercicios().take(3)
        }

        ejerciciosRecomendados.forEach { ejercicio ->
            EjercicioCard(
                ejercicio = ejercicio,
                onIniciar = { ejercicioSeleccionado = ejercicio }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun EjercicioCard(
    ejercicio: Ejercicio,
    onIniciar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFB2DFDB)  // Menta muy claro
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF81D4FA)),  // Azul muy claro
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = ejercicio.emoji,
                        fontSize = 32.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = ejercicio.titulo,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C),  // Texto oscuro para contraste
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = "${ejercicio.duracion} minutos",
                        fontSize = 13.sp,
                        color = Color(0xFF4A5568)  // Texto secundario oscuro
                    )
                }
            }

            Button(
                onClick = onIniciar,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlueMain
                ),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text("Iniciar", fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun EstadoAnimoCard(
    estado: EstadoAnimo,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.05f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale"
    )

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .scale(scale)
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (isSelected) {
                    Brush.verticalGradient(
                        colors = listOf(
                            estado.color.copy(alpha = 0.2f),
                            estado.color.copy(alpha = 0.3f)
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFAFAFA),
                            Color(0xFFFFFFFF)
                        )
                    )
                }
            )
            .border(
                width = if (isSelected) 3.dp else 1.dp,
                color = if (isSelected) estado.color else SoftGray,
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = estado.emoji,
                fontSize = 48.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = estado.titulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun TipCard(tip: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFA5D6A7)  // Verde muy pálido
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = "💡",
                    fontSize = 24.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "Tip para ti",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF57C00)  // Naranja oscuro cálido
                )
            }
            Text(
                text = tip,
                fontSize = 16.sp,
                color = Color(0xFF212121),  // Negro para mejor legibilidad
                lineHeight = 24.sp
            )
        }
    }
}

@Composable
fun ProgresoSemanalCard(
    diasActivos: Int,
    ejerciciosRealizados: Int,
    porcentajeBienestar: Int,
    semana: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFB3E5FC)  // Azul pálido fresco
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = semana,
                fontSize = 14.sp,
                color = TextSecondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Días activos
            ProgresoItem(
                emoji = "📅",
                label = "Días activos",
                valor = "$diasActivos/7",
                color = BlueMain
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Ejercicios realizados
            ProgresoItem(
                emoji = "🏃",
                label = "Ejercicios realizados",
                valor = "$ejerciciosRealizados",
                color = SkyBlue
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Porcentaje de bienestar
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "💚",
                            fontSize = 24.sp,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "Bienestar general",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }
                    Text(
                        text = "$porcentajeBienestar%",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = BlueDark
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Barra de progreso
                LinearProgressIndicator(
                    progress = { porcentajeBienestar / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = BlueMain,
                    trackColor = Cream.copy(alpha = 0.3f)
                )
            }
        }
    }
}

@Composable
fun ProgresoItem(
    emoji: String,
    label: String,
    valor: String,
    color: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = emoji,
                fontSize = 24.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = label,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        }
        Text(
            text = valor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}
