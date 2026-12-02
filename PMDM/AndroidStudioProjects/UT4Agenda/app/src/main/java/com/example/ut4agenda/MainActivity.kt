package com.example.ut4agenda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.ut4agenda.data.ClavesAjustes
import com.example.ut4agenda.data.dataStore
import com.example.ut4agenda.pruebas.PruebaDataStore
import com.example.ut4agenda.ui.theme.UT4AgendaTheme
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if(savedInstanceState == null) {
            lifecycleScope.launch {
                dataStore.edit { ajustes ->
                    val actual = ajustes[ClavesAjustes.CONTADOR_APERTURAS] ?: 0
                    ajustes[ClavesAjustes.CONTADOR_APERTURAS] = actual + 1
                }
            }
        }

        setContent {
            UT4AgendaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PruebaDataStore(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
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
    UT4AgendaTheme {
        Greeting("Android")
    }
}

