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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import com.glichardo.vruma.ui.components.AddVehicleButton
import com.glichardo.vruma.ui.viewmodel.UserVehicleViewModel

@Composable
fun VehiclesScreen(
    onAddVehicle: () -> Unit,
    onVehicleClick: (Long) -> Unit,
    viewModel: UserVehicleViewModel
) {
    val vehicles by viewModel.vehicles.collectAsStateWithLifecycle()
    val activeVehicle by viewModel.activeVehicle.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(
                    modifier = Modifier.padding(
                        top = 24.dp,
                        bottom = 8.dp
                    )
                ) {
                    Text(
                        text = "VEHICLES",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "MY VEHICLES",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.Gray
                    )
                }
            }

            if (vehicles.isEmpty()) {
                item {
                    Text(
                        text = "NO VEHICLES",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray,
                        modifier = Modifier.padding(
                            top = 12.dp
                        )
                    )
                }
            } else {
                items(
                    items = vehicles,
                    key = { vehicle ->
                        vehicle.id
                    }
                ) { vehicle ->

                    VehicleListItem(
                        vehicle = vehicle,
                        isActive =
                            activeVehicle?.id == vehicle.id,
                        onClick = {
                            onVehicleClick(vehicle.id)
                        }
                    )
                }
            }

            item {
                Spacer(
                    modifier = Modifier.height(12.dp)
                )
            }
        }

        AddVehicleButton(
            onClick = onAddVehicle
        )
    }
}

@Composable
private fun VehicleListItem(
    vehicle: UserVehicleEntity,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isActive) {
                    Color(0xFF242424)
                } else {
                    Color(0xFF181818)
                },
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(
                onClick = onClick
            )
            .padding(18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = vehicle.brand.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Gray
                )

                if (isActive) {
                    Text(
                        text = "  ·  ACTIVE",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = vehicle.model,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = buildConfigurationText(vehicle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }

        Text(
            text = formatMileage(vehicle.currentMileage),
            style = MaterialTheme.typography.labelMedium,
            color = Color.White
        )
    }
}

private fun buildConfigurationText(
    vehicle: UserVehicleEntity
): String {
    val parts = mutableListOf<String>()

    vehicle.engine
        ?.takeIf { it.isNotBlank() }
        ?.let {
            parts.add(it)
        }

    if (vehicle.fuelType.isNotBlank()) {
        parts.add(vehicle.fuelType)
    }

    return parts.joinToString(" · ")
}

private fun formatMileage(
    mileage: Int
): String {
    return "%,d KM".format(mileage).replace(",", " ")
}