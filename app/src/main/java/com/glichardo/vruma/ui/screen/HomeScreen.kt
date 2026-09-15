package com.glichardo.vruma.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onAddVehicle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 24.dp)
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
            text = "MY VEHICLES",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        VehicleCard()

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "OVERVIEW",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        OverviewRow()

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "+ ADD VEHICLE",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onAddVehicle()
                }
                .padding(vertical = 20.dp)
        )
    }


}

@Composable
fun VehicleCard() {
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
            text = "PEUGEOT",
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )


        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "508 SW",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            VehicleData(title = "ENGINE", value = "1.6 e-HDi")
            VehicleData(title = "POWER", value = "82 kW")
            VehicleData(title = "FUEL", value = "DIESEL")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "289 421",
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
fun VehicleData(title: String, value: String) {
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
fun OverviewRow() {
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
fun OverviewItem(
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
