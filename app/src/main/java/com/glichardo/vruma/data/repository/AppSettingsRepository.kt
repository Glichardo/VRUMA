package com.glichardo.vruma.data.repository

import com.glichardo.vruma.data.local.dao.AppSettingsDao
import com.glichardo.vruma.data.local.entity.AppSettingsEntity
import kotlinx.coroutines.flow.Flow

class AppSettingsRepository(
    private val appSettingsDao: AppSettingsDao
) {

    val settings: Flow<AppSettingsEntity?> =
        appSettingsDao.getSettings()

    suspend fun getActiveVehicleId(): Long? {
        return appSettingsDao.getActiveVehicleId()
    }

    suspend fun setActiveVehicleId(vehicleId: Long?) {
        appSettingsDao.saveSettings(
            AppSettingsEntity(
                id = 1,
                activeVehicleId = vehicleId
            )
        )
    }
}