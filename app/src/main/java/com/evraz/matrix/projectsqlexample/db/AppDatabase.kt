package com.evraz.matrix.projectsqlexample.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.evraz.matrix.projectsqlexample.db.dao.CompanyDao
import com.evraz.matrix.projectsqlexample.db.dao.OperatingSystemDao
import com.evraz.matrix.projectsqlexample.db.dao.ReleaseDateDao
import com.evraz.matrix.projectsqlexample.db.entity.CompanyEntity
import com.evraz.matrix.projectsqlexample.db.entity.OperatingSystemEntity
import com.evraz.matrix.projectsqlexample.db.entity.ReleaseDateEntity
import net.sqlcipher.database.SupportFactory

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Database(entities = [OperatingSystemEntity::class, CompanyEntity::class, ReleaseDateEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    companion object {
        // Только для демонстрации.
        private const val PASSPHRASE = "passphrase"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "encrypted_app_database.db"
                )
                    .allowMainThreadQueries() // Используем главный поток только для примера на тестовом проекте
                    // Используем SupportFactory для передачи пароля
                    .openHelperFactory(SupportFactory(PASSPHRASE.toByteArray()))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    abstract fun operatingSystemDao(): OperatingSystemDao
    abstract fun companyDao(): CompanyDao
    abstract fun releaseDateDao(): ReleaseDateDao
}