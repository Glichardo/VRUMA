package com.glichardo.vruma.ui.screen

import androidx.compose.runtime.Composable
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Composable
fun EditVehicleScreen(
    vehicle: UserVehicleEntity,
    onBack: () -> Unit,
    onSave: (UserVehicleEntity) -> Unit
) {
    VehicleFormScreen(
        title = "EDIT VEHICLE",
        buttonText = "SAVE CHANGES",
        initialVehicle = vehicle,
        onBack = onBack,
        onSave = onSave
    )
}