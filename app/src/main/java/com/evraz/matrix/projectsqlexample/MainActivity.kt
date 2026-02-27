package com.evraz.matrix.projectsqlexample

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.evraz.matrix.projectsqlexample.db.AppDatabase
import com.evraz.matrix.projectsqlexample.db.entity.OperatingSystemEntity
import com.evraz.matrix.projectsqlexample.db.entity.OperationSystemWithExtraData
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
                                it.os.id
                            }) {
                            ListItem(item = it)
                        }
                    }
                }
            }
        }
    }

    private fun getList(): List<OperationSystemWithExtraData> {
        val list = db.operatingSystemDao().getAllWithCompanyAndYear()
        Log.d(TAG, "list $list")
        return list
    }
}

@Composable
fun ListItem(modifier: Modifier = Modifier, item: OperationSystemWithExtraData) {
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
        Text("${item.os.name}")
        Text("${item.companyName}")
        Text("${item.year}")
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