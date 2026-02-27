package com.evraz.matrix.projectsqlexample.helper

import android.content.Context
import com.evraz.matrix.projectsqlexample.db.AppDatabase
import com.evraz.matrix.projectsqlexample.db.entity.CompanyEntity
import com.evraz.matrix.projectsqlexample.db.entity.ReleaseDateEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

object DBHelper {

    fun populateDb(context: Context) {
        val db = AppDatabase.getInstance(context)
        CoroutineScope(Dispatchers.IO).launch {
            db.companyDao().apply {
                insert(CompanyEntity(1, "Microsoft"))
                insert(CompanyEntity(2, "Apple"))
                insert(CompanyEntity(3, "Canonical"))
            }

            db.operatingSystemDao().apply {
                insertManual(1, "DOS", 1, 1)
                insertManual(2, "Windows 1.0", 1, 2)
                insertManual(3, "System 1", 2, 3)
                insertManual(4, "Ubuntu 4.10",3, 4)
            }

            db.releaseDateDao().apply {
                insert(ReleaseDateEntity(1, "1981"))
                insert(ReleaseDateEntity(2, "1985"))
                insert(ReleaseDateEntity(3, "1984"))
                insert(ReleaseDateEntity(4, "2004"))
            }
        }
    }

    fun updateDb(context: Context) {
        val db = AppDatabase.getInstance(context)
        CoroutineScope(Dispatchers.IO).launch {
            db.operatingSystemDao().apply {
                updateCompanyIdManual(1, 1)
                updateCompanyIdManual(2, 1)
                updateCompanyIdManual(3, 2)
                updateCompanyIdManual(4, 3)

                updateReleaseDateIdIdManual(1, 1)
                updateReleaseDateIdIdManual(2, 2)
                updateReleaseDateIdIdManual(3, 3)
                updateReleaseDateIdIdManual(4, 4)
            }
        }
    }
}