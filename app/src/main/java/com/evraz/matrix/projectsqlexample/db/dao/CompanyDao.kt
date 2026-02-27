package com.evraz.matrix.projectsqlexample.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.evraz.matrix.projectsqlexample.db.entity.CompanyEntity

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Dao
interface CompanyDao {

    @Query("SELECT * FROM companies")
    fun getAll(): List<CompanyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(companyEntity: CompanyEntity): Long

    @Update
    fun update(companyEntity: CompanyEntity): Int

    @Delete
    fun delete(companyEntity: CompanyEntity): Int
}