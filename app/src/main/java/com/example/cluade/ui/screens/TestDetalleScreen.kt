package com.example.cluade.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.example.cluade.data.model.test.*
import com.example.cluade.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestDetalleScreen(
    test: TestPsicologico,
    onBack: () -> Unit,
    onTestCompletado: (ResultadoTest) -> Unit
) {
    var preguntaActual by remember { mutableStateOf(0) }
    var respuestas by remember { mutableStateOf(mutableListOf<Int>()) }
    var mostrarResultado by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf<ResultadoTest?>(null) }

    if (mostrarResultado && resultado != null) {
        ResultadoTestScreen(
            resultado = resultado!!,
            test = test,
            onBack = onBack
        )
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(test.titulo) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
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
                // Progreso
                Text(
                    text = "Pregunta ${preguntaActual + 1} de ${test.preguntas.size}",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LinearProgressIndicator(
                    progress = { (preguntaActual + 1) / test.preguntas.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = BlueMain,
                    trackColor = SoftGray
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Pregunta actual
                val pregunta = test.preguntas[preguntaActual]

                AnimatedContent(
                    targetState = preguntaActual,
                    transitionSpec = {
                        slideInHorizontally { it } + fadeIn() togetherWith
                                slideOutHorizontally { -it } + fadeOut()
                    },
                    label = "pregunta"
                ) { _ ->
                    Column {
                        Text(
                            text = pregunta.texto,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            lineHeight = 32.sp,
                            modifier = Modifier.padding(bottom = 32.dp)
                        )

                        // Opciones de respuesta
                        pregunta.opciones.forEachIndexed { index, opcion ->
                            OpcionRespuestaCard(
                                texto = opcion.texto,
                                onClick = {
                                    // Guardar respuesta
                                    if (respuestas.size <= preguntaActual) {
                                        respuestas.add(opcion.puntos)
                                    } else {
                                        respuestas[preguntaActual] = opcion.puntos
                                    }

                                    // Siguiente pregunta o calcular resultado
                                    if (preguntaActual < test.preguntas.size - 1) {
                                        preguntaActual++
                                    } else {
                                        // Calcular y mostrar resultado
                                        resultado = TestRepository.calcularResultado(test, respuestas)
                                        onTestCompletado(resultado!!)
                                        mostrarResultado = true
                                    }
                                }
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OpcionRespuestaCard(
    texto: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFB2DFDB)  // Menta muy claro
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = texto,
            fontSize = 16.sp,
            color = Color(0xFF1A202C),  // Texto oscuro para contraste
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ResultadoTestScreen(
    resultado: ResultadoTest,
    test: TestPsicologico,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Emoji grande
        Text(
            text = test.emoji,
            fontSize = 80.sp,
            modifier = Modifier.padding(top = 32.dp, bottom = 16.dp)
        )

        Text(
            text = "Resultado del Test",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = test.titulo,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Nivel resultado
        val colorNivel = when (resultado.nivel) {
            NivelResultado.MUY_BAJO -> BlueMain
            NivelResultado.BAJO -> BlueLight
            NivelResultado.MODERADO -> EmotionNeutral
            NivelResultado.ALTO -> EmotionAnxious
            NivelResultado.MUY_ALTO -> MaterialTheme.colorScheme.error
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorNivel.copy(alpha = 0.2f)
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Nivel: ${resultado.nivel.name.replace("_", " ")}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorNivel,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Puntuación: ${resultado.puntuacionTotal}",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Mensaje
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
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
                        text = "💭",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "Interpretación",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)  // Texto oscuro para contraste
                    )
                }
                Text(
                    text = resultado.mensaje,
                    fontSize = 16.sp,
                    color = Color(0xFF1A202C),  // Texto oscuro para contraste
                    lineHeight = 24.sp
                )
            }
        }

        // Recomendaciones
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFA5D6A7)  // Verde muy pálido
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
                        text = "Recomendaciones",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C)  // Texto oscuro para contraste
                    )
                }

                resultado.recomendaciones.forEachIndexed { index, rec ->
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = "${index + 1}. ",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A202C)  // Texto oscuro para contraste
                        )
                        Text(
                            text = rec,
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
