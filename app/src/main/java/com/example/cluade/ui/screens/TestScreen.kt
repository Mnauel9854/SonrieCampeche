package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.model.test.*
import com.example.cluade.ui.theme.BlueMain
import com.example.cluade.ui.theme.SkyBlueLight
import com.example.cluade.ui.viewmodel.AppViewModel

@Composable
fun TestScreen(viewModel: AppViewModel? = null) {
    var testSeleccionado by remember { mutableStateOf<TestPsicologico?>(null) }

    if (testSeleccionado != null) {
        TestDetalleScreen(
            test = testSeleccionado!!,
            onBack = { testSeleccionado = null },
            onTestCompletado = { resultado ->
                viewModel?.guardarResultadoTest(resultado)
            }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "Test de Bienestar",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Descubre más sobre tu estado mental",
                fontSize = 16.sp,
                color = Color(0xFF4A5568),  // Color gris oscuro para mejor visibilidad
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Test de ansiedad
            TestCard(
                emoji = "😰",
                titulo = "Test de Ansiedad",
                descripcion = "Evalúa tu nivel de ansiedad y recibe recomendaciones personalizadas",
                duracion = "5 min",
                onIniciar = { testSeleccionado = TestRepository.obtenerTestAnsiedad() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Test de depresión
            TestCard(
                emoji = "😢",
                titulo = "Test de Estado Anímico",
                descripcion = "Conoce tu estado emocional actual y obtén consejos útiles",
                duracion = "7 min",
                onIniciar = { testSeleccionado = TestRepository.obtenerTestEstadoAnimico() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Test de estrés
            TestCard(
                emoji = "😫",
                titulo = "Test de Estrés",
                descripcion = "Mide tus niveles de estrés y aprende a manejarlo mejor",
                duracion = "4 min",
                onIniciar = { testSeleccionado = TestRepository.obtenerTestEstres() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Test de autoestima
            TestCard(
                emoji = "💪",
                titulo = "Test de Autoestima",
                descripcion = "Descubre tu nivel de autoestima y cómo fortalecerla",
                duracion = "6 min",
                onIniciar = { testSeleccionado = TestRepository.obtenerTestAutoestima() }
            )
        }
    }
}

@Composable
fun TestCard(
    emoji: String,
    titulo: String,
    descripcion: String,
    duracion: String,
    onIniciar: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFB2DFDB)  // Menta muy claro
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = emoji,
                    fontSize = 48.sp,
                    modifier = Modifier.padding(end = 16.dp)
                )

                Column {
                    Text(
                        text = titulo,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A202C),  // Texto oscuro para contraste
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = descripcion,
                        fontSize = 14.sp,
                        color = Color(0xFF4A5568),  // Texto secundario oscuro
                        lineHeight = 20.sp
                    )
                    Text(
                        text = "⏱ $duracion",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Button(
                onClick = onIniciar,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlueMain
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Iniciar")
            }
        }
    }
}
