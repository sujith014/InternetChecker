package com.sujith.myapplication

import android.Manifest
import android.app.NotificationManager
import android.content.Context
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.app.NotificationCompat
import com.sujith.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    val TAG = "MainActivity"
    val permissions = registerForActivityResult(ActivityResultContracts.RequestPermission()){ granted ->
        if(granted){
            Log.d(TAG, "onCreate: permission is accepted")
        }else{

            Log.d(TAG, "onCreate: permission is denied")
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {

                permissions.launch(Manifest.permission.POST_NOTIFICATIONS)

                registerReceiver(InternetCheck(),
                    IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"),
                    RECEIVER_EXPORTED
                )


                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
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
    MyApplicationTheme {
        Greeting("Android")
    }
}