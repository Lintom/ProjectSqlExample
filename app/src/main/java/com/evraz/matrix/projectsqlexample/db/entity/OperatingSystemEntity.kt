package com.evraz.matrix.projectsqlexample.db.entity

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
)