package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.database.entities.PsicologoEntity
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgendarCitaScreen(
    psicologo: PsicologoEntity?,
    onConfirmar: (Long, String, String) -> Unit,
    onBack: () -> Unit
) {
    var selectedDate by remember { mutableStateOf<Long?>(null) }
    var selectedTime by remember { mutableStateOf<String?>(null) }
    var selectedModalidad by remember { mutableStateOf("VIDEOLLAMADA") }
    var motivo by remember { mutableStateOf("") }
    var showDatePicker by remember { mutableStateOf(false) }

    val modalidades = listOf("PRESENCIAL", "VIDEOLLAMADA", "TELEFONO")
    val horariosDisponibles = listOf(
        "09:00", "10:00", "11:00", "12:00",
        "14:00", "15:00", "16:00", "17:00", "18:00"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agendar Cita", fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Información del psicólogo
            psicologo?.let { psi ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF4FC3F7)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                psi.nombre.take(2).uppercase(),
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(psi.nombre, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text(psi.especialidad, fontSize = 13.sp, color = Color.Gray)
                            Text(psi.tarifa, fontSize = 12.sp, color = Color(0xFF2E7D32))
                        }
                    }
                }
            }

            // Seleccionar Modalidad
            Column {
                Text(
                    "Modalidad de la Consulta",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    modalidades.forEach { modalidad ->
                        FilterChip(
                            selected = selectedModalidad == modalidad,
                            onClick = { selectedModalidad = modalidad },
                            label = { Text(modalidad) },
                            modifier = Modifier.weight(1f),
                            leadingIcon = if (selectedModalidad == modalidad) {
                                { Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp)) }
                            } else null
                        )
                    }
                }
            }

            // Seleccionar Fecha
            Column {
                Text(
                    "Selecciona la Fecha",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.CalendarMonth, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        selectedDate?.let {
                            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                        } ?: "Seleccionar fecha"
                    )
                }
            }

            // Seleccionar Hora
            if (selectedDate != null) {
                Column {
                    Text(
                        "Selecciona la Hora",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.height(200.dp)
                    ) {
                        items(horariosDisponibles) { hora ->
                            FilterChip(
                                selected = selectedTime == hora,
                                onClick = { selectedTime = hora },
                                label = { Text(hora, fontSize = 12.sp) },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }

            // Motivo de la consulta
            Column {
                Text(
                    "Motivo de la Consulta",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = motivo,
                    onValueChange = { motivo = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    placeholder = { Text("Describe brevemente el motivo de tu consulta...") },
                    maxLines = 5
                )
            }

            // Botón de confirmar
            Button(
                onClick = {
                    if (selectedDate != null && selectedTime != null && motivo.isNotBlank()) {
                        // Combinar fecha y hora
                        val calendar = Calendar.getInstance()
                        calendar.timeInMillis = selectedDate!!
                        val hora = selectedTime!!.split(":")[0].toInt()
                        calendar.set(Calendar.HOUR_OF_DAY, hora)
                        calendar.set(Calendar.MINUTE, 0)

                        onConfirmar(calendar.timeInMillis, motivo, selectedModalidad)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = selectedDate != null && selectedTime != null && motivo.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4FC3F7))
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Confirmar Cita", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            // Información adicional
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null,
                            tint = Color(0xFFFF6F00)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Información Importante",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFF6F00)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "• Tu cita será confirmada por el psicólogo\n" +
                                "• Recibirás una notificación de confirmación\n" +
                                "• Puedes cancelar con 24h de anticipación\n" +
                                "• Las sesiones tienen una duración de 60 minutos",
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = Color(0xFF424242)
                    )
                }
            }
        }
    }

    // DatePicker Dialog (simplificado)
    if (showDatePicker) {
        AlertDialog(
            onDismissRequest = { showDatePicker = false },
            title = { Text("Seleccionar Fecha") },
            text = {
                // Aquí se puede integrar un DatePicker real
                // Por ahora, mostrar opciones de ejemplo
                Column {
                    val calendar = Calendar.getInstance()
                    repeat(7) { day ->
                        calendar.add(Calendar.DAY_OF_YEAR, if (day == 0) 1 else 1)
                        val fecha = calendar.timeInMillis
                        TextButton(
                            onClick = {
                                selectedDate = fecha
                                showDatePicker = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                SimpleDateFormat("EEEE, dd 'de' MMMM", Locale("es")).format(Date(fecha))
                            )
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
