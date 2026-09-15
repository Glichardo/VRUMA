package com.glichardo.vruma.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Composable
fun VehicleDetailScreen(
    vehicle: UserVehicleEntity,
    isActive: Boolean,
    onBack: () -> Unit,
    onSetActive: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .padding(
                horizontal = 20.dp,
                vertical = 24.dp
            )
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "VEHICLE",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White
            )

            Text(
                text = "BACK",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray,
                modifier = Modifier.clickable {
                    onBack()
                }
            )
        }

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        VehicleHeader(
            vehicle = vehicle,
            isActive = isActive
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        VehicleSpecifications(
            vehicle = vehicle
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        if (!isActive) {

            SetActiveButton(
                onClick = onSetActive
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )
        }

        ActionButton(
            text = "EDIT VEHICLE",
            backgroundColor = Color(0xFF181818),
            textColor = Color.White,
            onClick = onEdit
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        ActionButton(
            text = "DELETE VEHICLE",
            backgroundColor = Color(0xFF181818),
            textColor = Color(0xFFAAAAAA),
            onClick = {
                showDeleteDialog = true
            }
        )
    }

    if (showDeleteDialog) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            containerColor = Color(0xFF181818),
            titleContentColor = Color.White,
            textContentColor = Color.LightGray,
            title = {
                Text(
                    text = "DELETE VEHICLE",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
            },
            text = {
                Text(
                    text = "Delete ${vehicle.brand} ${vehicle.model}? This action cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDelete()
                    }
                ) {
                    Text(
                        text = "DELETE",
                        color = Color.White
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text(
                        text = "CANCEL",
                        color = Color.Gray
                    )
                }
            }
        )
    }
}

@Composable
private fun VehicleHeader(
    vehicle: UserVehicleEntity,
    isActive: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF181818),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Text(
            text = vehicle.brand.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = vehicle.model,
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        if (isActive) {
            Text(
                text = "● ACTIVE VEHICLE",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}

@Composable
private fun VehicleSpecifications(
    vehicle: UserVehicleEntity
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF181818),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        SpecificationRow(
            label = "YEAR",
            value = vehicle.year?.toString() ?: "—"
        )

        SpecificationRow(
            label = "ENGINE / MOTOR",
            value = vehicle.engine ?: "—"
        )

        SpecificationRow(
            label = "POWER",
            value = vehicle.powerKw?.let {
                "$it kW"
            } ?: "—"
        )

        SpecificationRow(
            label = "FUEL / ENERGY",
            value = vehicle.fuelType
        )

        SpecificationRow(
            label = "CURRENT KM",
            value = formatMileage(
                vehicle.currentMileage
            )
        )
    }
}

@Composable
private fun SpecificationRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 9.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}

@Composable
private fun SetActiveButton(
    onClick: () -> Unit
) {
    ActionButton(
        text = "SET AS ACTIVE",
        backgroundColor = Color.White,
        textColor = Color.Black,
        onClick = onClick
    )
}

@Composable
private fun ActionButton(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                onClick = onClick
            )
            .padding(vertical = 18.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = textColor
        )
    }
}

private fun formatMileage(
    mileage: Int
): String {
    return "%,d KM"
        .format(mileage)
        .replace(",", " ")
}