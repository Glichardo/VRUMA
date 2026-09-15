package com.glichardo.vruma.ui.screen

import androidx.compose.runtime.Composable
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Composable
fun AddVehicleScreen(
    onBack: () -> Unit,
    onSaveVehicle: (UserVehicleEntity) -> Unit
) {
    VehicleFormScreen(
        title = "ADD VEHICLE",
        buttonText = "SAVE VEHICLE",
        onBack = onBack,
        onSave = onSaveVehicle
    )
}