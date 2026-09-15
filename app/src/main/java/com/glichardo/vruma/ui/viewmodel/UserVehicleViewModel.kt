package com.glichardo.vruma.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import com.glichardo.vruma.data.repository.UserVehicleRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserVehicleViewModel(
    private val repository: UserVehicleRepository
) : ViewModel() {

    val vehicles: StateFlow<List<UserVehicleEntity>> =
        repository.allVehicles.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addVehicle(vehicle: UserVehicleEntity) {
        viewModelScope.launch {
            repository.insertVehicle(vehicle)
        }
    }

    fun deleteVehicle(vehicle: UserVehicleEntity) {
        viewModelScope.launch {
            repository.deleteVehicle(vehicle)
        }
    }

    class Factory(
        private val repository: UserVehicleRepository
    ) : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {
            if (modelClass.isAssignableFrom(UserVehicleViewModel::class.java)) {
                return UserVehicleViewModel(repository) as T
            }

            throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )
        }
    }
}