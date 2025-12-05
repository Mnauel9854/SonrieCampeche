package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.database.entities.ReporteAnonimoEntity
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PsicologoReportesScreen(
    reportes: List<ReporteAnonimoEntity>,
    onReporteClick: (Long) -> Unit,
    onBack: () -> Unit
) {
    var filtroEstado by remember { mutableStateOf<String?>(null) }

    val estados = listOf("Todos", "NUEVO", "EN_REVISION", "ATENDIDO")

    val reportesFiltrados = if (filtroEstado == null || filtroEstado == "Todos") {
        reportes
    } else {
        reportes.filter { it.estado == filtroEstado }
    }

    val reportesNuevos = reportes.count { it.estado == "NUEVO" }
    val reportesCriticos = reportes.count { it.nivelUrgencia == "CRITICA" && it.estado != "ATENDIDO" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Panel de Reportes Anónimos",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "$reportesNuevos nuevos • $reportesCriticos críticos",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF9C27B0),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Estadísticas rápidas
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EstadisticaCard(
                    titulo = "Nuevos",
                    valor = reportesNuevos.toString(),
                    color = Color(0xFF2196F3),
                    modifier = Modifier.weight(1f)
                )
                EstadisticaCard(
                    titulo = "En Revisión",
                    valor = reportes.count { it.estado == "EN_REVISION" }.toString(),
                    color = Color(0xFFFF9800),
                    modifier = Modifier.weight(1f)
                )
                EstadisticaCard(
                    titulo = "Críticos",
                    valor = reportesCriticos.toString(),
                    color = Color(0xFFE53935),
                    modifier = Modifier.weight(1f)
                )
            }

            // Filtros
            ScrollableTabRow(
                selectedTabIndex = estados.indexOf(filtroEstado ?: "Todos"),
                modifier = Modifier.fillMaxWidth(),
                edgePadding = 16.dp
            ) {
                estados.forEach { estado ->
                    Tab(
                        selected = (filtroEstado ?: "Todos") == estado,
                        onClick = { filtroEstado = if (estado == "Todos") null else estado },
                        text = {
                            Text(
                                estado.replace("_", " "),
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }

            // Lista de reportes
            if (reportesFiltrados.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = Color(0xFF4CAF50)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "No hay reportes en esta categoría",
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(reportesFiltrados.sortedByDescending { it.fechaCreacion }) { reporte ->
                        ReporteCard(
                            reporte = reporte,
                            onClick = { onReporteClick(reporte.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EstadisticaCard(
    titulo: String,
    valor: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                valor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                titulo,
                fontSize = 12.sp,
                color = color
            )
        }
    }
}

@Composable
fun ReporteCard(
    reporte: ReporteAnonimoEntity,
    onClick: () -> Unit
) {
    val urgenciaColor = when (reporte.nivelUrgencia) {
        "BAJA" -> Color(0xFF4CAF50)
        "MEDIA" -> Color(0xFFFF9800)
        "ALTA" -> Color(0xFFFF5722)
        "CRITICA" -> Color(0xFFE53935)
        else -> Color.Gray
    }

    val estadoColor = when (reporte.estado) {
        "NUEVO" -> Color(0xFF2196F3)
        "EN_REVISION" -> Color(0xFFFF9800)
        "ATENDIDO" -> Color(0xFF4CAF50)
        else -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header con código y urgencia
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Badge,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        reporte.codigoAnonimo,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                }

                Surface(
                    color = urgenciaColor,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        reporte.nivelUrgencia,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Categoría
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Category,
                    contentDescription = null,
                    tint = Color(0xFF9C27B0),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    reporte.categoria,
                    fontSize = 13.sp,
                    color = Color(0xFF9C27B0),
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Descripción (preview)
            Text(
                reporte.descripcion,
                fontSize = 14.sp,
                maxLines = 3,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Info adicional
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                            .format(Date(reporte.fechaCreacion)),
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    reporte.edad?.let {
                        Text(
                            "Edad: $it años",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                    }
                }

                Surface(
                    color = estadoColor.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        reporte.estado.replace("_", " "),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = estadoColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Psicólogo asignado
            reporte.psicologoAsignado?.let { psi ->
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color(0xFFE3F2FD),
                            RoundedCornerShape(8.dp)
                        )
                        .padding(8.dp)
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF1976D2),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Asignado a: $psi",
                        fontSize = 12.sp,
                        color = Color(0xFF1976D2)
                    )
                }
            }
        }
    }
}
