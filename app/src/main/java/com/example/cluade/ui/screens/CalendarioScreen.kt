package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.RegistroDiario
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarioScreen(
    registros: List<RegistroDiario>,
    onBack: () -> Unit
) {
    var mesSeleccionado by remember { mutableStateOf(Calendar.getInstance()) }
    val diasDelMes = remember(mesSeleccionado) { obtenerDiasDelMes(mesSeleccionado) }

    // Crear mapa de registros por fecha
    val registrosPorDia = remember(registros, mesSeleccionado) {
        registros.groupBy { registro ->
            val cal = Calendar.getInstance()
            cal.timeInMillis = registro.fecha
            Triple(
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Calendario de Estados de Ánimo",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Selector de mes
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    mesSeleccionado = Calendar.getInstance().apply {
                        timeInMillis = mesSeleccionado.timeInMillis
                        add(Calendar.MONTH, -1)
                    }
                }) {
                    Icon(Icons.Default.ChevronLeft, "Mes anterior")
                }

                Text(
                    text = SimpleDateFormat("MMMM yyyy", Locale("es")).format(mesSeleccionado.time),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(onClick = {
                    mesSeleccionado = Calendar.getInstance().apply {
                        timeInMillis = mesSeleccionado.timeInMillis
                        add(Calendar.MONTH, 1)
                    }
                }) {
                    Icon(Icons.Default.ChevronRight, "Mes siguiente")
                }
            }

            // Encabezados de días
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("L", "M", "M", "J", "V", "S", "D").forEach { dia ->
                    Text(
                        text = dia,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Grid de días
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(diasDelMes) { dia ->
                    if (dia != null) {
                        val registro = registrosPorDia[Triple(
                            mesSeleccionado.get(Calendar.YEAR),
                            mesSeleccionado.get(Calendar.MONTH),
                            dia
                        )]?.firstOrNull()

                        DiaCalendario(
                            dia = dia,
                            registro = registro
                        )
                    } else {
                        // Día vacío
                        Box(modifier = Modifier.aspectRatio(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Leyenda
            Text(
                "Leyenda",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EstadoAnimo.entries.forEach { estado ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(estado.color)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "${estado.emoji} ${estado.nombre}",
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DiaCalendario(
    dia: Int,
    registro: RegistroDiario?
) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (registro != null) {
                    registro.estadoAnimo.color.copy(alpha = 0.3f)
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            )
            .clickable(enabled = registro != null) {
                // Acción al hacer clic (puede mostrar detalles)
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = dia.toString(),
                fontSize = 14.sp,
                fontWeight = if (registro != null) FontWeight.Bold else FontWeight.Normal,
                color = if (registro != null) Color.Black else MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (registro != null) {
                Text(
                    text = registro.estadoAnimo.emoji,
                    fontSize = 16.sp
                )
            }
        }
    }
}

fun obtenerDiasDelMes(calendar: Calendar): List<Int?> {
    val cal = Calendar.getInstance()
    cal.timeInMillis = calendar.timeInMillis
    cal.set(Calendar.DAY_OF_MONTH, 1)

    val primerDiaSemana = cal.get(Calendar.DAY_OF_WEEK)
    val diasEnMes = cal.getActualMaximum(Calendar.DAY_OF_MONTH)

    // Ajustar para que lunes sea el primer día (Calendar usa domingo = 1)
    val offset = when (primerDiaSemana) {
        Calendar.SUNDAY -> 6
        else -> primerDiaSemana - 2
    }

    val dias = mutableListOf<Int?>()

    // Agregar espacios vacíos antes del primer día
    repeat(offset) {
        dias.add(null)
    }

    // Agregar los días del mes
    for (i in 1..diasEnMes) {
        dias.add(i)
    }

    return dias
}
