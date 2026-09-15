package com.glichardo.vruma.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.glichardo.vruma.data.local.dao.AppSettingsDao
import com.glichardo.vruma.data.local.dao.UserVehicleDao
import com.glichardo.vruma.data.local.entity.AppSettingsEntity
import com.glichardo.vruma.data.local.entity.UserVehicleEntity

@Database(
    entities = [
        UserVehicleEntity::class,
        AppSettingsEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class VRUMADatabase : RoomDatabase() {

    abstract fun userVehicleDao(): UserVehicleDao

    abstract fun appSettingsDao(): AppSettingsDao

    companion object {

        @Volatile
        private var INSTANCE: VRUMADatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {

            override fun migrate(
                db: SupportSQLiteDatabase
            ) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS app_settings (
                        id INTEGER NOT NULL,
                        activeVehicleId INTEGER,
                        PRIMARY KEY(id)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): VRUMADatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VRUMADatabase::class.java,
                    "vruma.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}