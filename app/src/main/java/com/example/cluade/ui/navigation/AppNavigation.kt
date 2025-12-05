package com.example.cluade.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cluade.ui.screens.*
import com.example.cluade.ui.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(viewModel: AppViewModel) {
    val navController = rememberNavController()
    val estaLogueado by viewModel.estaLogueado.collectAsState()

    // Determinar pantalla inicial basada en si hay sesión
    val startDestination = if (estaLogueado) Screen.Inicio.route else Screen.Login.route

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Inicio.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Registro.route)
                }
            )
        }

        composable(Screen.Registro.route) {
            RegistroScreen(
                viewModel = viewModel,
                onRegisterSuccess = {
                    navController.navigate(Screen.Inicio.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Inicio.route) {
            MainScaffold(navController, viewModel) {
                InicioScreen(
                    viewModel = viewModel,
                    onNavigateToDirectorioPsicologos = {
                        navController.navigate(Screen.DirectorioPsicologos.route)
                    },
                    onNavigateToReporteAnonimo = {
                        navController.navigate(Screen.ReporteAnonimo.route)
                    }
                )
            }
        }

        composable(Screen.Test.route) {
            MainScaffold(navController, viewModel) {
                TestScreen(viewModel = viewModel)
            }
        }

        composable(Screen.Comunidad.route) {
            MainScaffold(navController, viewModel) {
                ComunidadScreen(viewModel = viewModel)
            }
        }

        composable(Screen.Chat.route) {
            MainScaffold(navController, viewModel) {
                ChatScreen(viewModel = viewModel)
            }
        }

        composable(Screen.Ajustes.route) {
            MainScaffold(navController, viewModel) {
                AjustesScreen(viewModel = viewModel, onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                })
            }
        }

        // Nuevas pantallas de psicólogos y reportes
        composable(Screen.DirectorioPsicologos.route) {
            MainScaffold(navController, viewModel) {
                val psicologos by viewModel.psicologosDisponibles.collectAsState(initial = emptyList())
                DirectorioPsicologosScreen(
                    psicologos = psicologos,
                    onPsicologoClick = { psicologoId ->
                        navController.navigate(Screen.AgendarCita.createRoute(psicologoId))
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable(
            route = Screen.AgendarCita.route,
            arguments = listOf(
                androidx.navigation.navArgument("psicologoId") {
                    type = androidx.navigation.NavType.LongType
                }
            )
        ) { backStackEntry ->
            MainScaffold(navController, viewModel) {
                val psicologoId = backStackEntry.arguments?.getLong("psicologoId") ?: 0L
                var psicologo by remember { mutableStateOf<com.example.cluade.data.database.entities.PsicologoEntity?>(null) }

                LaunchedEffect(psicologoId) {
                    psicologo = viewModel.getPsicologoById(psicologoId)
                }

                AgendarCitaScreen(
                    psicologo = psicologo,
                    onConfirmar = { fechaHora, motivo, modalidad ->
                        psicologo?.let { psi ->
                            viewModel.agendarCita(
                                psicologoId = psi.id,
                                psicologoNombre = psi.nombre,
                                fechaHora = fechaHora,
                                motivo = motivo,
                                modalidad = modalidad,
                                onSuccess = {
                                    navController.popBackStack()
                                },
                                onError = { /* Mostrar error */ }
                            )
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable(Screen.ReporteAnonimo.route) {
            MainScaffold(navController, viewModel) {
                var codigoGenerado by remember { mutableStateOf<String?>(null) }

                ReporteAnonimoScreen(
                    onEnviar = { urgencia, categoria, descripcion, edad, genero ->
                        viewModel.crearReporteAnonimo(
                            nivelUrgencia = urgencia,
                            categoria = categoria,
                            descripcion = descripcion,
                            edad = edad,
                            genero = genero,
                            onSuccess = { codigo ->
                                codigoGenerado = codigo
                            },
                            onError = { /* Mostrar error */ }
                        )
                    },
                    onBack = { navController.popBackStack() },
                    onVerReporte = { codigo ->
                        // Aquí podrías navegar a una pantalla de detalle del reporte
                    }
                )
            }
        }

        composable(Screen.PsicologoReportes.route) {
            MainScaffold(navController, viewModel) {
                val reportes by viewModel.todosReportesAnonimos.collectAsState(initial = emptyList())
                PsicologoReportesScreen(
                    reportes = reportes,
                    onReporteClick = { reporteId ->
                        // Aquí podrías navegar a una pantalla de detalle del reporte
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    navController: androidx.navigation.NavHostController,
    viewModel: AppViewModel,
    content: @Composable () -> Unit
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(modifier = Modifier.padding(innerPadding)) {
            content()
        }
    }
}
