package com.example.cluade.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class RecursoEmergencia(
    val nombre: String,
    val descripcion: String,
    val telefono: String,
    val tipo: TipoRecurso,
    val disponibilidad: String,
    val icon: ImageVector = Icons.Default.Phone
)

enum class TipoRecurso(val color: Color, val nombre: String) {
    EMERGENCIA(Color(0xFFE53935), "Emergencia"),
    LINEA_AYUDA(Color(0xFFFB8C00), "Línea de Ayuda"),
    PROFESIONAL(Color(0xFF43A047), "Profesional"),
    APOYO(Color(0xFF1E88E5), "Apoyo")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecursosEmergenciaScreen(onBack: () -> Unit) {
    val recursos = remember {
        listOf(
            RecursoEmergencia(
                nombre = "Línea Nacional de Prevención del Suicidio",
                descripcion = "Ayuda inmediata y confidencial para personas en crisis suicida",
                telefono = "988",
                tipo = TipoRecurso.EMERGENCIA,
                disponibilidad = "24/7",
                icon = Icons.Default.Emergency
            ),
            RecursoEmergencia(
                nombre = "Cruz Roja Mexicana",
                descripcion = "Atención de emergencias médicas y psicológicas",
                telefono = "065",
                tipo = TipoRecurso.EMERGENCIA,
                disponibilidad = "24/7",
                icon = Icons.Default.LocalHospital
            ),
            RecursoEmergencia(
                nombre = "SAPTEL - Salud Mental",
                descripcion = "Sistema Nacional de Apoyo, Consejo Psicológico e Intervención en Crisis",
                telefono = "5525855121",
                tipo = TipoRecurso.LINEA_AYUDA,
                disponibilidad = "24/7",
                icon = Icons.Default.SupportAgent
            ),
            RecursoEmergencia(
                nombre = "Línea de la Vida",
                descripcion = "Consejería y apoyo psicológico telefónico",
                telefono = "8009112000",
                tipo = TipoRecurso.LINEA_AYUDA,
                disponibilidad = "24/7",
                icon = Icons.Default.Favorite
            ),
            RecursoEmergencia(
                nombre = "CONADIC - Atención Psicológica",
                descripcion = "Comisión Nacional contra las Adicciones - Orientación y apoyo",
                telefono = "8008552800",
                tipo = TipoRecurso.PROFESIONAL,
                disponibilidad = "Lun-Vie 8:00-20:00",
                icon = Icons.Default.Psychology
            ),
            RecursoEmergencia(
                nombre = "Instituto Nacional de Psiquiatría",
                descripcion = "Atención especializada en salud mental",
                telefono = "5541605000",
                tipo = TipoRecurso.PROFESIONAL,
                disponibilidad = "Lun-Vie 8:00-16:00",
                icon = Icons.Default.MedicalServices
            ),
            RecursoEmergencia(
                nombre = "Locatel - Orientación Psicológica",
                descripcion = "Apoyo y orientación en crisis emocionales (CDMX)",
                telefono = "5556581111",
                tipo = TipoRecurso.APOYO,
                disponibilidad = "24/7",
                icon = Icons.Default.Phone
            ),
            RecursoEmergencia(
                nombre = "DIF Nacional",
                descripcion = "Orientación y apoyo familiar",
                telefono = "8000374343",
                tipo = TipoRecurso.APOYO,
                disponibilidad = "24/7",
                icon = Icons.Default.FamilyRestroom
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Recursos de Emergencia",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE53935),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                AlertaEmergencia()
            }

            item {
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }

            // Agrupar por tipo
            TipoRecurso.entries.forEach { tipo ->
                val recursosDelTipo = recursos.filter { it.tipo == tipo }
                if (recursosDelTipo.isNotEmpty()) {
                    item {
                        Text(
                            text = tipo.nombre,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = tipo.color,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    items(recursosDelTipo) { recurso ->
                        RecursoCard(recurso)
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }

            item {
                InformacionAdicional()
            }
        }
    }
}

@Composable
fun AlertaEmergencia() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Warning,
                    contentDescription = null,
                    tint = Color(0xFFE53935),
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    "¿Necesitas ayuda urgente?",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE53935)
                )
            }

            Text(
                "Si estás en crisis o tienes pensamientos suicidas, por favor contacta inmediatamente a una de las líneas de emergencia a continuación.",
                fontSize = 14.sp,
                color = Color(0xFF424242)
            )

            Text(
                "No estás solo. Hay personas que quieren ayudarte.",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1976D2)
            )
        }
    }
}

@Composable
fun RecursoCard(recurso: RecursoEmergencia) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // Abrir marcador con el número de teléfono
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${recurso.telefono}")
                }
                context.startActivity(intent)
            },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        recurso.tipo.color.copy(alpha = 0.1f),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    recurso.icon,
                    contentDescription = null,
                    tint = recurso.tipo.color,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = recurso.nombre,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = recurso.descripcion,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = recurso.telefono,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = recurso.tipo.color
                    )

                    Text(
                        text = "•",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        text = recurso.disponibilidad,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Icon(
                Icons.Default.Call,
                contentDescription = "Llamar",
                tint = recurso.tipo.color,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun InformacionAdicional() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Info,
                    contentDescription = null,
                    tint = Color(0xFF1976D2),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Información importante",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1976D2)
                )
            }

            Text(
                "• Todos estos servicios son confidenciales y profesionales",
                fontSize = 13.sp,
                color = Color(0xFF424242)
            )

            Text(
                "• Las líneas 24/7 están disponibles en cualquier momento",
                fontSize = 13.sp,
                color = Color(0xFF424242)
            )

            Text(
                "• No dudes en llamar si necesitas hablar con alguien",
                fontSize = 13.sp,
                color = Color(0xFF424242)
            )

            Text(
                "• Estos recursos son solo una primera línea de ayuda. Para atención continua, consulta a un profesional de salud mental.",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1976D2)
            )
        }
    }
}
