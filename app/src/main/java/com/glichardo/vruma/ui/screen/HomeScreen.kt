package com.glichardo.vruma.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import com.glichardo.vruma.ui.components.AddVehicleButton
import com.glichardo.vruma.ui.viewmodel.UserVehicleViewModel

@Composable
fun HomeScreen(
    onAddVehicle: () -> Unit,
    viewModel: UserVehicleViewModel
) {
    val activeVehicle by viewModel.activeVehicle.collectAsStateWithLifecycle()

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
                text = "VRUMA",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White
            )

            Text(
                text = "•••",
                color = Color.White,
                fontSize = 18.sp,
                letterSpacing = 3.sp
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "ACTIVE VEHICLE",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (activeVehicle != null) {

            val vehicle = activeVehicle

            if (vehicle != null) {
                VehicleCard(
                    vehicle = vehicle
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "OVERVIEW",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(16.dp))

                OverviewRow()
            }

        } else {
            NoActiveVehicle()
        }

        Spacer(modifier = Modifier.weight(1f))

        AddVehicleButton(
            onClick = onAddVehicle
        )
    }
}

@Composable
private fun VehicleCard(
    vehicle: UserVehicleEntity
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF181818),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Text(
            text = vehicle.brand.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = vehicle.model,
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            VehicleData(
                title = "ENGINE",
                value = vehicle.engine ?: "—"
            )

            VehicleData(
                title = "POWER",
                value = vehicle.powerKw?.let {
                    "$it kW"
                } ?: "—"
            )

            VehicleData(
                title = "FUEL",
                value = vehicle.fuelType
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = formatMileage(vehicle.currentMileage),
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )

        Text(
            text = "CURRENT KM",
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
    }
}

@Composable
private fun NoActiveVehicle() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF181818),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Text(
            text = "NO ACTIVE VEHICLE",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "SELECT A VEHICLE FROM YOUR GARAGE",
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
    }
}

@Composable
private fun VehicleData(
    title: String,
    value: String
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}

@Composable
private fun OverviewRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OverviewItem(
            modifier = Modifier.weight(1f),
            value = "03",
            label = "DUE"
        )

        OverviewItem(
            modifier = Modifier.weight(1f),
            value = "12",
            label = "RECORDS"
        )

        OverviewItem(
            modifier = Modifier.weight(1f),
            value = "742 €",
            label = "EXPENSES"
        )
    }
}

@Composable
private fun OverviewItem(
    modifier: Modifier = Modifier,
    value: String,
    label: String
) {
    Column(
        modifier = modifier
            .background(
                color = Color(0xFF181818),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
            )
            .padding(14.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
    }
}

private fun formatMileage(
    mileage: Int
): String {
    return "%,d".format(mileage).replace(",", " ")
}