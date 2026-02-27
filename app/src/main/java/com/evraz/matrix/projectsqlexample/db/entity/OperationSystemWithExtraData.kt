package com.evraz.matrix.projectsqlexample.db.entity

import androidx.room.Embedded

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

data class OperationSystemWithExtraData constructor(
    @Embedded
    val os: OperatingSystemEntity,
    val companyName: String,
    val year: String
)