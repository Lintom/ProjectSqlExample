package com.evraz.matrix.projectsqlexample

import android.app.Application
import com.evraz.matrix.projectsqlexample.helper.DBHelper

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

        DBHelper.populateDb(instance)
        DBHelper.updateDb(instance)
    }
}