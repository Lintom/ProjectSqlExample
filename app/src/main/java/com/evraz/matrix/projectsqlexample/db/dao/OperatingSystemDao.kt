package com.evraz.matrix.projectsqlexample.db.dao

import androidx.room.Dao
import androidx.room.Query
import com.evraz.matrix.projectsqlexample.db.entity.OperatingSystemEntity

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Dao
interface OperatingSystemDao {

    @Query("SELECT * FROM operating_systems")
    fun getAll(): List<OperatingSystemEntity>

    @Query("INSERT OR IGNORE INTO operating_systems (id, name) VALUES (:id, :name)")
    fun insertManual(id: Long, name: String): Long

    @Query("UPDATE operating_systems SET name = :name WHERE id = :id")
    fun updateManual(id: String, name: String): Int

    @Query("DELETE FROM operating_systems")
    fun deleteManual(): Int
}