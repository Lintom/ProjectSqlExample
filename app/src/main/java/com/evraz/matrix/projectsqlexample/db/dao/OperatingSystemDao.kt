package com.evraz.matrix.projectsqlexample.db.dao

import androidx.room.Dao
import androidx.room.Query
import com.evraz.matrix.projectsqlexample.db.entity.OperatingSystemEntity
import com.evraz.matrix.projectsqlexample.db.entity.OperationSystemWithExtraData

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Dao
interface OperatingSystemDao {

    @Query("SELECT * FROM operating_systems")
    fun getAll(): List<OperatingSystemEntity>

    @Query("INSERT OR IGNORE INTO operating_systems (id, name, company_id, release_date_id) VALUES (:id, :name, :companyId, :releaseDateId)")
    fun insertManual(id: Long, name: String, companyId: Long, releaseDateId: Long): Long

    @Query("UPDATE operating_systems SET name = :name WHERE id = :id")
    fun updateNameManual(id: Long, name: String): Int

    @Query("UPDATE operating_systems SET company_id = :companyId WHERE id = :id")
    fun updateCompanyIdManual(id: Long, companyId: Long): Int

    @Query("UPDATE operating_systems SET release_date_id = :releaseDateId WHERE id = :id")
    fun updateReleaseDateIdIdManual(id: Long, releaseDateId: Long): Int

    @Query("DELETE FROM operating_systems")
    fun deleteManual(): Int

    @Query("SELECT operating_systems.*, companies.name AS companyName, release_dates.year  FROM operating_systems JOIN companies ON companies.id = company_id JOIN release_dates ON release_dates.id = release_date_id")
    fun getAllWithCompanyAndYear(): List<OperationSystemWithExtraData>
}