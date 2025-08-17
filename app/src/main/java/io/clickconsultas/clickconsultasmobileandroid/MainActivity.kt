package io.clickconsultas.clickconsultasmobileandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import io.clickconsultas.clickconsultasmobileandroid.core.di.initKoin
import io.clickconsultas.clickconsultasmobileandroid.navigation.ClickConsultasNavGraph
import io.clickconsultas.clickconsultasmobileandroid.ui.theme.ClickConsultasMobileAndroidTheme
import timber.log.Timber

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Koin
        initKoin()
        
        // Initialize Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        
        enableEdgeToEdge()
        setContent {
            ClickConsultasMobileAndroidTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    ClickConsultasNavGraph(navController = navController)
                }
            }
        }
    }
}