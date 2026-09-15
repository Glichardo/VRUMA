package com.glichardo.vruma.data.repository

import com.glichardo.vruma.data.local.dao.UserVehicleDao
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import kotlinx.coroutines.flow.Flow

class UserVehicleRepository(
    private val userVehicleDao: UserVehicleDao
) {

    val allVehicles: Flow<List<UserVehicleEntity>> =
        userVehicleDao.getAllVehicles()

    suspend fun insertVehicle(
        vehicle: UserVehicleEntity
    ): Long {
        return userVehicleDao.insertVehicle(vehicle)
    }

    suspend fun updateVehicle(
        vehicle: UserVehicleEntity
    ) {
        userVehicleDao.updateVehicle(vehicle)
    }

    suspend fun deleteVehicle(
        vehicle: UserVehicleEntity
    ) {
        userVehicleDao.deleteVehicle(vehicle)
    }

    fun getVehicleById(
        id: Long
    ): Flow<UserVehicleEntity?> {
        return userVehicleDao.getVehicleById(id)
    }
}