package com.evraz.matrix.projectsqlexample.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Entity(tableName = "operating_systems")
data class OperatingSystemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    @ColumnInfo(name = "company_id")
    val companyId: Long,
    @ColumnInfo(name = "release_date_id")
    val releaseDateId: Long,
)