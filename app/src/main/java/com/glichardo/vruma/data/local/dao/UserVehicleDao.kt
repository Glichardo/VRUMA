package com.glichardo.vruma.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.glichardo.vruma.data.local.entity.UserVehicleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserVehicleDao {

    @Query(
        "SELECT * FROM user_vehicles ORDER BY id DESC"
    )
    fun getAllVehicles(): Flow<List<UserVehicleEntity>>

    @Query(
        "SELECT * FROM user_vehicles WHERE id = :id"
    )
    fun getVehicleById(
        id: Long
    ): Flow<UserVehicleEntity?>

    @Insert
    suspend fun insertVehicle(
        vehicle: UserVehicleEntity
    ): Long

    @Update
    suspend fun updateVehicle(
        vehicle: UserVehicleEntity
    )

    @Delete
    suspend fun deleteVehicle(
        vehicle: UserVehicleEntity
    )
}