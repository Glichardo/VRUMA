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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Composable
fun VehicleFormScreen(
    title: String,
    buttonText: String,
    initialVehicle: UserVehicleEntity? = null,
    onBack: () -> Unit,
    onSave: (UserVehicleEntity) -> Unit
) {
    var brand by remember {
        mutableStateOf(initialVehicle?.brand ?: "")
    }

    var model by remember {
        mutableStateOf(initialVehicle?.model ?: "")
    }

    var year by remember {
        mutableStateOf(
            initialVehicle?.year?.toString() ?: ""
        )
    }

    var engine by remember {
        mutableStateOf(initialVehicle?.engine ?: "")
    }

    var power by remember {
        mutableStateOf(
            initialVehicle?.powerKw?.toString() ?: ""
        )
    }

    var mileage by remember {
        mutableStateOf(
            initialVehicle?.currentMileage?.toString() ?: ""
        )
    }

    var fuelType by remember {
        mutableStateOf(
            initialVehicle?.fuelType ?: "DIESEL"
        )
    }

    LaunchedEffect(initialVehicle?.id) {
        brand = initialVehicle?.brand ?: ""
        model = initialVehicle?.model ?: ""
        year = initialVehicle?.year?.toString() ?: ""
        engine = initialVehicle?.engine ?: ""
        power = initialVehicle?.powerKw?.toString() ?: ""
        mileage =
            initialVehicle?.currentMileage?.toString() ?: ""
        fuelType =
            initialVehicle?.fuelType ?: "DIESEL"
    }

    val canSave =
        brand.isNotBlank() &&
                model.isNotBlank() &&
                mileage.toIntOrNull() != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(
                rememberScrollState()
            )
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
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White
            )

            Text(
                text = "CLOSE",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray,
                modifier = Modifier.clickable {
                    onBack()
                }
            )
        }

        Spacer(
            modifier = Modifier.height(36.dp)
        )

        VehicleTextField(
            label = "BRAND",
            value = brand,
            onValueChange = {
                brand = it
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        VehicleTextField(
            label = "MODEL",
            value = model,
            onValueChange = {
                model = it
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        VehicleTextField(
            label = "YEAR",
            value = year,
            onValueChange = {
                year = it
            },
            keyboardType = KeyboardType.Number
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        VehicleTextField(
            label = "ENGINE / MOTOR",
            value = engine,
            onValueChange = {
                engine = it
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        VehicleTextField(
            label = "POWER (kW)",
            value = power,
            onValueChange = {
                power = it
            },
            keyboardType = KeyboardType.Number
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        VehicleTextField(
            label = "CURRENT KM",
            value = mileage,
            onValueChange = {
                mileage = it
            },
            keyboardType = KeyboardType.Number
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Text(
            text = "FUEL / ENERGY",
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        FuelSelector(
            selectedFuel = fuelType,
            onFuelSelected = {
                fuelType = it
            }
        )

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = if (canSave) {
                        Color.White
                    } else {
                        Color(0xFF444444)
                    },
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable(
                    enabled = canSave
                ) {

                    val vehicle = UserVehicleEntity(
                        id = initialVehicle?.id ?: 0,
                        brand = brand.trim(),
                        model = model.trim(),
                        year = year.toIntOrNull(),
                        engine = engine
                            .trim()
                            .ifBlank { null },
                        powerKw = power.toIntOrNull(),
                        fuelType = fuelType,
                        currentMileage = mileage.toInt()
                    )

                    onSave(vehicle)
                }
                .padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buttonText,
                style = MaterialTheme.typography.labelLarge,
                color = if (canSave) {
                    Color.Black
                } else {
                    Color.Gray
                }
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )
    }
}

@Composable
private fun VehicleTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF181818),
                unfocusedContainerColor = Color(0xFF181818),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.White,
                unfocusedIndicatorColor = Color(0xFF555555),
                cursorColor = Color.White
            )
        )
    }
}

@Composable
private fun FuelSelector(
    selectedFuel: String,
    onFuelSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        FuelOption(
            text = "PETROL",
            selected = selectedFuel == "PETROL",
            onClick = {
                onFuelSelected("PETROL")
            }
        )

        FuelOption(
            text = "DIESEL",
            selected = selectedFuel == "DIESEL",
            onClick = {
                onFuelSelected("DIESEL")
            }
        )

        FuelOption(
            text = "HYBRID",
            selected = selectedFuel == "HYBRID",
            onClick = {
                onFuelSelected("HYBRID")
            }
        )

        FuelOption(
            text = "ELECTRIC",
            selected = selectedFuel == "ELECTRIC",
            onClick = {
                onFuelSelected("ELECTRIC")
            }
        )
    }
}

@Composable
private fun FuelOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .background(
                color = if (selected) {
                    Color.White
                } else {
                    Color(0xFF181818)
                },
                shape = RoundedCornerShape(8.dp)
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 12.dp,
                vertical = 12.dp
            ),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) {
                Color.Black
            } else {
                Color.White
            }
        )
    }
}