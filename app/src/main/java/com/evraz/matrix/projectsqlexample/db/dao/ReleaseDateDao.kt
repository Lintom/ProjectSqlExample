package com.evraz.matrix.projectsqlexample.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.evraz.matrix.projectsqlexample.db.entity.ReleaseDateEntity

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Dao
interface ReleaseDateDao {
    @Query("SELECT * FROM release_dates")
    fun getAll(): List<ReleaseDateEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(companyEntity: ReleaseDateEntity): Long

    @Update
    fun update(companyEntity: ReleaseDateEntity): Int

    @Delete
    fun delete(companyEntity: ReleaseDateEntity): Int
}