package com.evraz.matrix.projectsqlexample

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.evraz.matrix.projectsqlexample.db.AppDatabase
import com.evraz.matrix.projectsqlexample.db.entity.OperatingSystemEntity
import com.evraz.matrix.projectsqlexample.ui.theme.ProjectSqlExampleTheme

class MainActivity : ComponentActivity() {
    private val TAG = MainActivity::class.simpleName
    private val db = AppDatabase.getInstance(App.instance)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProjectSqlExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        items(
                            items = getList(),
                            key = {
                                it.id
                            }) {
                            ListItem(item = it)
                        }
                    }
                }
            }
        }
    }

    private fun getList(): List<OperatingSystemEntity> {
        val list = db.operatingSystemDao().getAll()
        Log.d(TAG, "list $list")
        return list
    }
}

@Composable
fun ListItem(modifier: Modifier = Modifier, item: OperatingSystemEntity) {
    Row(modifier = modifier) {
        Text("${item.name}")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectSqlExampleTheme {
        Greeting("Android")
    }
}