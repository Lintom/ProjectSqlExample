package com.evraz.matrix.projectsqlexample.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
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

@Database(entities = [OperatingSystemEntity::class, CompanyEntity::class, ReleaseDateEntity::class],
    version = 2, exportSchema = true)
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
                    .addMigrations(MIGRATION_1_2)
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

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE operating_systems ADD COLUMN company_id INTEGER DEFAULT 0 NOT NULL");
        database.execSQL("ALTER TABLE operating_systems ADD COLUMN release_date_id INTEGER DEFAULT 0 NOT NULL");
    }
}