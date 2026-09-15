package com.glichardo.vruma.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import com.glichardo.vruma.data.repository.AppSettingsRepository
import com.glichardo.vruma.data.repository.UserVehicleRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserVehicleViewModel(
    private val vehicleRepository: UserVehicleRepository,
    private val settingsRepository: AppSettingsRepository
) : ViewModel() {

    val vehicles: StateFlow<List<UserVehicleEntity>> =
        vehicleRepository.allVehicles.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val activeVehicle: StateFlow<UserVehicleEntity?> =
        combine(
            vehicles,
            settingsRepository.settings
        ) { vehicleList, settings ->

            val activeId =
                settings?.activeVehicleId

            vehicleList.firstOrNull { vehicle ->
                vehicle.id == activeId
            }

        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    init {
        viewModelScope.launch {

            val currentActiveId =
                settingsRepository.getActiveVehicleId()

            if (currentActiveId == null) {

                val firstVehicle =
                    vehicleRepository.allVehicles
                        .first()
                        .firstOrNull()

                if (firstVehicle != null) {
                    settingsRepository.setActiveVehicleId(
                        firstVehicle.id
                    )
                }
            }
        }
    }

    fun addVehicle(
        vehicle: UserVehicleEntity
    ) {
        viewModelScope.launch {

            val insertedId =
                vehicleRepository.insertVehicle(vehicle)

            val currentActiveId =
                settingsRepository.getActiveVehicleId()

            if (currentActiveId == null) {
                settingsRepository.setActiveVehicleId(
                    insertedId
                )
            }
        }
    }

    fun updateVehicle(
        vehicle: UserVehicleEntity
    ) {
        viewModelScope.launch {
            vehicleRepository.updateVehicle(vehicle)
        }
    }

    fun setActiveVehicle(
        vehicleId: Long
    ) {
        viewModelScope.launch {
            settingsRepository.setActiveVehicleId(
                vehicleId
            )
        }
    }

    fun deleteVehicle(
        vehicle: UserVehicleEntity
    ) {
        viewModelScope.launch {

            val activeId =
                settingsRepository.getActiveVehicleId()

            vehicleRepository.deleteVehicle(
                vehicle
            )

            if (activeId == vehicle.id) {

                val remainingVehicles =
                    vehicleRepository.allVehicles.first()

                val newActiveVehicle =
                    remainingVehicles.firstOrNull()

                settingsRepository.setActiveVehicleId(
                    newActiveVehicle?.id
                )
            }
        }
    }

    class Factory(
        private val vehicleRepository: UserVehicleRepository,
        private val settingsRepository: AppSettingsRepository
    ) : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {

            if (
                modelClass.isAssignableFrom(
                    UserVehicleViewModel::class.java
                )
            ) {
                return UserVehicleViewModel(
                    vehicleRepository,
                    settingsRepository
                ) as T
            }

            throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )
        }
    }
}