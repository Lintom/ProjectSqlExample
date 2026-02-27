package com.evraz.matrix.projectsqlexample

import android.app.Application
import com.evraz.matrix.projectsqlexample.db.AppDatabase
import com.evraz.matrix.projectsqlexample.db.entity.CompanyEntity
import com.evraz.matrix.projectsqlexample.db.entity.ReleaseDateEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

class App: Application() {

    companion object {

        @JvmStatic
        lateinit var instance: App
            private set

    }

    override fun onCreate() {
        super.onCreate()

        instance = this

        populateDb()
    }

    private fun populateDb() {
        val db = AppDatabase.getInstance(this)
        CoroutineScope(Dispatchers.IO).launch {
            db.companyDao().apply {
                insert(CompanyEntity(1, "Microsoft"))
                insert(CompanyEntity(2, "Apple"))
                insert(CompanyEntity(3, "Canonical"))
            }

            db.operatingSystemDao().apply {
                insertManual(1, "DOS")
                insertManual(2, "Windows 1.0")
                insertManual(3, "System 1")
                insertManual(4, "Ubuntu 4.10")
            }

            db.releaseDateDao().apply {
                insert(ReleaseDateEntity(1, "1981"))
                insert(ReleaseDateEntity(2, "1985"))
                insert(ReleaseDateEntity(3, "1984"))
                insert(ReleaseDateEntity(4, "2004"))
            }
        }
    }
}