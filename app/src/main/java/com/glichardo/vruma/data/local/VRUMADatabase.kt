package com.glichardo.vruma.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.glichardo.vruma.data.local.dao.UserVehicleDao
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Database(
    entities = [
        UserVehicleEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class VRUMADatabase : RoomDatabase() {

    abstract fun userVehicleDao(): UserVehicleDao

    companion object {

        @Volatile
        private var INSTANCE: VRUMADatabase? = null

        fun getInstance(context: Context): VRUMADatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VRUMADatabase::class.java,
                    "vruma.db"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}