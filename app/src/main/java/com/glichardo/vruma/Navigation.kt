package com.glichardo.vruma

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.glichardo.vruma.data.local.VRUMADatabase
import com.glichardo.vruma.data.repository.AppSettingsRepository
import com.glichardo.vruma.data.repository.UserVehicleRepository
import com.glichardo.vruma.ui.components.VRUMABottomBar
import com.glichardo.vruma.ui.screen.AddVehicleScreen
import com.glichardo.vruma.ui.screen.EditVehicleScreen
import com.glichardo.vruma.ui.screen.HomeScreen
import com.glichardo.vruma.ui.screen.MaintenanceScreen
import com.glichardo.vruma.ui.screen.SettingsScreen
import com.glichardo.vruma.ui.screen.VehicleDetailScreen
import com.glichardo.vruma.ui.screen.VehiclesScreen
import com.glichardo.vruma.ui.viewmodel.UserVehicleViewModel

sealed class VRUMAScreen(
    val route: String
) {
    data object Home : VRUMAScreen("home")

    data object Vehicles : VRUMAScreen("vehicles")

    data object Maintenance : VRUMAScreen("maintenance")

    data object Settings : VRUMAScreen("settings")

    data object AddVehicle : VRUMAScreen("add_vehicle")

    data object VehicleDetail :
        VRUMAScreen("vehicle_detail/{vehicleId}") {

        fun createRoute(
            vehicleId: Long
        ): String {
            return "vehicle_detail/$vehicleId"
        }
    }

    data object EditVehicle :
        VRUMAScreen("edit_vehicle/{vehicleId}") {

        fun createRoute(
            vehicleId: Long
        ): String {
            return "edit_vehicle/$vehicleId"
        }
    }
}

@Composable
fun VRUMANavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current

    val database = remember {
        VRUMADatabase.getInstance(
            context.applicationContext
        )
    }

    val vehicleRepository = remember {
        UserVehicleRepository(
            database.userVehicleDao()
        )
    }

    val settingsRepository = remember {
        AppSettingsRepository(
            database.appSettingsDao()
        )
    }

    val vehicleViewModel: UserVehicleViewModel =
        viewModel(
            factory = UserVehicleViewModel.Factory(
                vehicleRepository = vehicleRepository,
                settingsRepository = settingsRepository
            )
        )

    val navBackStackEntry =
        navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry.value
            ?.destination
            ?.route
            ?: VRUMAScreen.Home.route

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        NavHost(
            navController = navController,
            startDestination = VRUMAScreen.Home.route,
            modifier = Modifier.weight(1f)
        ) {

            composable(
                VRUMAScreen.Home.route
            ) {
                HomeScreen(
                    onAddVehicle = {
                        navController.navigate(
                            VRUMAScreen.AddVehicle.route
                        )
                    },
                    viewModel = vehicleViewModel
                )
            }

            composable(
                VRUMAScreen.Vehicles.route
            ) {
                VehiclesScreen(
                    onAddVehicle = {
                        navController.navigate(
                            VRUMAScreen.AddVehicle.route
                        )
                    },
                    onVehicleClick = { vehicleId ->
                        navController.navigate(
                            VRUMAScreen.VehicleDetail
                                .createRoute(vehicleId)
                        )
                    },
                    viewModel = vehicleViewModel
                )
            }

            composable(
                VRUMAScreen.AddVehicle.route
            ) {
                AddVehicleScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    onSaveVehicle = { vehicle ->
                        vehicleViewModel.addVehicle(
                            vehicle
                        )

                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = VRUMAScreen.VehicleDetail.route,
                arguments = listOf(
                    navArgument("vehicleId") {
                        type = NavType.LongType
                    }
                )
            ) { backStackEntry ->

                val vehicleId =
                    backStackEntry.arguments
                        ?.getLong("vehicleId")

                if (vehicleId != null) {

                    val vehicleState =
                        vehicleRepository
                            .getVehicleById(vehicleId)
                            .collectAsStateWithLifecycle(
                                initialValue = null
                            )

                    val vehicle =
                        vehicleState.value

                    val activeVehicle by
                    vehicleViewModel.activeVehicle
                        .collectAsStateWithLifecycle()

                    if (vehicle != null) {

                        VehicleDetailScreen(
                            vehicle = vehicle,
                            isActive =
                                activeVehicle?.id ==
                                        vehicle.id,
                            onBack = {
                                navController.popBackStack()
                            },
                            onSetActive = {
                                vehicleViewModel
                                    .setActiveVehicle(
                                        vehicle.id
                                    )
                            },
                            onEdit = {
                                navController.navigate(
                                    VRUMAScreen.EditVehicle
                                        .createRoute(
                                            vehicle.id
                                        )
                                )
                            },
                            onDelete = {
                                vehicleViewModel
                                    .deleteVehicle(
                                        vehicle
                                    )

                                navController.popBackStack()
                            }
                        )
                    }
                }
            }

            composable(
                route = VRUMAScreen.EditVehicle.route,
                arguments = listOf(
                    navArgument("vehicleId") {
                        type = NavType.LongType
                    }
                )
            ) { backStackEntry ->

                val vehicleId =
                    backStackEntry.arguments
                        ?.getLong("vehicleId")

                if (vehicleId != null) {

                    val vehicleState =
                        vehicleRepository
                            .getVehicleById(vehicleId)
                            .collectAsStateWithLifecycle(
                                initialValue = null
                            )

                    val vehicle =
                        vehicleState.value

                    if (vehicle != null) {

                        EditVehicleScreen(
                            vehicle = vehicle,
                            onBack = {
                                navController.popBackStack()
                            },
                            onSave = { updatedVehicle ->

                                vehicleViewModel
                                    .updateVehicle(
                                        updatedVehicle
                                    )

                                navController.popBackStack()
                            }
                        )
                    }
                }
            }

            composable(
                VRUMAScreen.Maintenance.route
            ) {
                MaintenanceScreen()
            }

            composable(
                VRUMAScreen.Settings.route
            ) {
                SettingsScreen()
            }
        }

        if (
            currentRoute != VRUMAScreen.AddVehicle.route &&
            currentRoute != VRUMAScreen.VehicleDetail.route &&
            currentRoute != VRUMAScreen.EditVehicle.route
        ) {
            VRUMABottomBar(
                currentRoute = currentRoute,
                onNavigate = { route ->

                    navController.navigate(route) {

                        popUpTo(
                            navController.graph
                                .startDestinationId
                        ) {
                            saveState = true
                        }

                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}