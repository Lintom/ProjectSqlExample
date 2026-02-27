package com.evraz.matrix.projectsqlexample.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@Entity(tableName = "companies")
data class CompanyEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name: String
)