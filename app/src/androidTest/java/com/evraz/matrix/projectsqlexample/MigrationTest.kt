package com.evraz.matrix.projectsqlexample

import android.database.Cursor
import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.evraz.matrix.projectsqlexample.db.AppDatabase
import com.evraz.matrix.projectsqlexample.db.MIGRATION_1_2
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


/**
 * Created by Konstantin Kroshkin on 27.02.2026.
 */

@RunWith(AndroidJUnit4::class)
class MigrationTest {

    companion object {
        private const val TEST_DB: String = "migration-test"
    }

    @get:Rule
    val helper: MigrationTestHelper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        AppDatabase::class.java.canonicalName,
        FrameworkSQLiteOpenHelperFactory()
    )

    @Test
    fun migrate1To2() {
        var db = helper.createDatabase(TEST_DB, 1)
        db.execSQL("INSERT INTO operating_systems VALUES (1, 'DOS')");
        db.execSQL("INSERT INTO operating_systems VALUES (2, 'WINDOWS')");
        db.execSQL("INSERT INTO operating_systems VALUES (3, 'MAC OS X')");
        db.execSQL("INSERT INTO operating_systems VALUES (4, 'UBUNTU')");

        db = helper.runMigrationsAndValidate(TEST_DB, 2, true, MIGRATION_1_2);

        val cursor: Cursor = db.query("select * from operating_systems")
        assertEquals(4, cursor.count)
    }
}