package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReporteAnonimoScreen(
    onEnviar: (String, String, String, Int?, String?) -> Unit,
    onBack: () -> Unit,
    onVerReporte: (String) -> Unit
) {
    var nivelUrgencia by remember { mutableStateOf("MEDIA") }
    var categoria by remember { mutableStateOf("ANSIEDAD") }
    var descripcion by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("PREFIERO_NO_DECIR") }
    var mostrarConfirmacion by remember { mutableStateOf(false) }
    var codigoGenerado by remember { mutableStateOf("") }

    val nivelesUrgencia = listOf(
        Triple("BAJA", "Baja", Color(0xFF4CAF50)),
        Triple("MEDIA", "Media", Color(0xFFFF9800)),
        Triple("ALTA", "Alta", Color(0xFFFF5722)),
        Triple("CRITICA", "Crítica", Color(0xFFE53935))
    )

    val categorias = listOf(
        "ANSIEDAD",
        "DEPRESION",
        "CRISIS",
        "VIOLENCIA",
        "ADICCION",
        "OTRO"
    )

    val generos = listOf(
        "PREFIERO_NO_DECIR" to "Prefiero no decir",
        "MASCULINO" to "Masculino",
        "FEMENINO" to "Femenino",
        "OTRO" to "Otro"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Reporte Anónimo",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF9C27B0)
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Mensaje de privacidad
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = null,
                        tint = Color(0xFF9C27B0),
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            "Tu identidad está protegida",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF9C27B0)
                        )
                        Text(
                            "Este reporte es completamente anónimo. Recibirás un código para hacer seguimiento.",
                            fontSize = 13.sp,
                            color = Color(0xFF424242)
                        )
                    }
                }
            }

            // Nivel de Urgencia
            Column {
                Text(
                    "Nivel de Urgencia *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    nivelesUrgencia.forEach { (valor, label, color) ->
                        FilterChip(
                            selected = nivelUrgencia == valor,
                            onClick = { nivelUrgencia = valor },
                            label = { Text(label, fontSize = 12.sp) },
                            modifier = Modifier.weight(1f),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = color.copy(alpha = 0.3f),
                                selectedLabelColor = color
                            )
                        )
                    }
                }
                if (nivelUrgencia == "CRITICA") {
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Warning,
                                contentDescription = null,
                                tint = Color(0xFFE53935)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Si estás en crisis, llama al 988 (Línea Nacional de Prevención del Suicidio)",
                                fontSize = 12.sp,
                                color = Color(0xFFE53935)
                            )
                        }
                    }
                }
            }

            // Categoría
            Column {
                Text(
                    "Categoría *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    categorias.chunked(3).forEach { row ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            row.forEach { cat ->
                                FilterChip(
                                    selected = categoria == cat,
                                    onClick = { categoria = cat },
                                    label = { Text(cat, fontSize = 12.sp) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            repeat(3 - row.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // Descripción
            Column {
                Text(
                    "Descripción de la Situación *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    placeholder = {
                        Text(
                            "Describe tu situación de manera detallada. Recuerda que esto es anónimo y ayudará a que un profesional pueda orientarte mejor.",
                            fontSize = 13.sp
                        )
                    },
                    maxLines = 10,
                    supportingText = {
                        Text("${descripcion.length}/500", fontSize = 12.sp)
                    }
                )
            }

            // Información opcional
            Text(
                "Información Opcional (Ayuda a dar mejor orientación)",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Edad
            Column {
                Text("Edad", fontSize = 14.sp)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = edad,
                    onValueChange = { if (it.length <= 3) edad = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Opcional") },
                    singleLine = true
                )
            }

            // Género
            Column {
                Text("Género", fontSize = 14.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    generos.forEach { (valor, label) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = genero == valor,
                                onClick = { genero = valor }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(label, fontSize = 14.sp)
                        }
                    }
                }
            }

            // Botón enviar
            Button(
                onClick = {
                    val edadInt = edad.toIntOrNull()
                    onEnviar(
                        nivelUrgencia,
                        categoria,
                        descripcion,
                        edadInt,
                        genero
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = descripcion.isNotBlank() && descripcion.length >= 20,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0))
            ) {
                Icon(Icons.Default.Send, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Enviar Reporte Anónimo", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            // Información adicional
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null,
                            tint = Color(0xFF1976D2)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Qué esperar después",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1976D2)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "1. Recibirás un código único para hacer seguimiento\n" +
                                "2. Un psicólogo revisará tu reporte en 24-48 horas\n" +
                                "3. Podrás consultar la respuesta con tu código\n" +
                                "4. Tu identidad permanecerá siempre anónima",
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = Color(0xFF424242)
                    )
                }
            }
        }
    }
}
