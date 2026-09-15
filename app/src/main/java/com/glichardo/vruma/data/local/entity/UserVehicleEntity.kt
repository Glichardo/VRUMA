package com.glichardo.vruma.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_vehicles"
)
data class UserVehicleEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val brand: String,

    val model: String,

    val year: Int?,

    val engine: String?,

    val powerKw: Int?,

    val fuelType: String,

    val currentMileage: Int
)
