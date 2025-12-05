package com.example.cluade.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cluade.data.model.EstadoAnimo
import com.example.cluade.data.model.Publicacion
import com.example.cluade.ui.theme.*
import com.example.cluade.ui.viewmodel.AppViewModel

@Composable
fun ComunidadScreen(viewModel: AppViewModel) {
    val publicaciones by viewModel.publicaciones.collectAsState()
    val usuario by viewModel.usuario.collectAsState()
    var mostrarDialogoPublicar by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFFE))  // Fondo azul-verde muy pálido
    ) {
        // Header con botón de publicar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFE1F5FE),  // Azul muy muy claro
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Comunidad",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = BlueMain
                        )
                        Text(
                            text = "Comparte y conecta con otros",
                            fontSize = 14.sp,
                            color = TextSecondary
                        )
                    }

                    FloatingActionButton(
                        onClick = { mostrarDialogoPublicar = true },
                        containerColor = BlueMain,
                        contentColor = Cream,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Icon(Icons.Default.Add, "Crear publicación")
                    }
                }
            }
        }

        // Lista de publicaciones
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(publicaciones) { publicacion ->
                PostCard(
                    post = publicacion,
                    esPropio = publicacion.autorId == usuario?.id,
                    usuarioDioLike = viewModel.usuarioDioLike(publicacion.id),
                    onLike = { viewModel.darLike(publicacion.id) }
                )
            }
        }
    }

    // Diálogo para crear publicación
    if (mostrarDialogoPublicar) {
        DialogoPublicar(
            onDismiss = { mostrarDialogoPublicar = false },
            onPublicar = { contenido, estadoAnimo ->
                viewModel.crearPublicacion(contenido, estadoAnimo)
                mostrarDialogoPublicar = false
            }
        )
    }
}

@Composable
fun PostCard(
    post: Publicacion,
    esPropio: Boolean,
    usuarioDioLike: Boolean,
    onLike: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (esPropio)
                Color(0xFFB2DFDB)  // Menta muy claro para posts propios
            else
                Color(0xFFB3E5FC)  // Azul pálido fresco para posts de otros
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Header del post
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(BlueMain.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = post.avatarEmoji,
                        fontSize = 24.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = post.autorNombre,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A202C)  // Color oscuro para mejor visibilidad
                        )
                        if (esPropio) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = BlueMain.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "Tú",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = BlueMain,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = post.getTiempoTranscurrido(),
                        fontSize = 12.sp,
                        color = Color(0xFF4A5568)  // Color gris oscuro para mejor visibilidad
                    )
                }

                // Estado de ánimo
                post.estadoAnimo?.let { estado ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = estado.color.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = estado.emoji,
                            fontSize = 20.sp,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Contenido
            Text(
                text = post.contenido,
                fontSize = 15.sp,
                color = Color(0xFF1A202C),  // Color oscuro para mejor visibilidad
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Likes
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onLike
                ) {
                    Icon(
                        imageVector = if (usuarioDioLike) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Like",
                        tint = if (usuarioDioLike) BlueMain else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "${post.likes}",
                    fontSize = 14.sp,
                    color = Color(0xFF4A5568),  // Color gris oscuro para mejor visibilidad
                    fontWeight = if (usuarioDioLike) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun DialogoPublicar(
    onDismiss: () -> Unit,
    onPublicar: (String, EstadoAnimo?) -> Unit
) {
    var contenido by remember { mutableStateOf("") }
    var estadoSeleccionado by remember { mutableStateOf<EstadoAnimo?>(null) }
    var mostrarSelectorEstado by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Compartir en la Comunidad",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = contenido,
                    onValueChange = { contenido = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    placeholder = { Text("¿Cómo te sientes hoy? Comparte tu experiencia...") },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BlueMain,
                        focusedLabelColor = BlueMain
                    ),
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Selector de estado de ánimo
                Text(
                    text = "Estado de ánimo (opcional)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4A5568),  // Color gris oscuro para mejor visibilidad
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EstadoAnimo.values().forEach { estado ->
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (estadoSeleccionado == estado)
                                        estado.color.copy(alpha = 0.3f)
                                    else
                                        MaterialTheme.colorScheme.surfaceVariant
                                )
                                .clickable {
                                    estadoSeleccionado = if (estadoSeleccionado == estado) null else estado
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = estado.emoji,
                                fontSize = 24.sp
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (contenido.isNotBlank()) {
                        onPublicar(contenido.trim(), estadoSeleccionado)
                    }
                },
                enabled = contenido.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlueMain
                )
            ) {
                Text("Publicar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
