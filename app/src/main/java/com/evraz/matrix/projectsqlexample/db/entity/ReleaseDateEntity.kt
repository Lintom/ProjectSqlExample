package com.evraz.matrix.projectsqlexample.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Entity(tableName = "release_dates")
class ReleaseDateEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val year: String
)