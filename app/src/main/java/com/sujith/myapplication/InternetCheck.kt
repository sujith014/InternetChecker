package com.sujith.myapplication

import android.Manifest
import android.app.Notification
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

class InternetCheck : BroadcastReceiver() {
    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onReceive(context: Context, p1: Intent?) {
        val isConnected = isInternetAvailable(context)

        Log.d("InternetCheck", "onReceive: $isConnected")

        if(ContextCompat.checkSelfPermission(context , Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED){
            if(isConnected){
                Log.d("InternetCheck", "onReceive: Internet available")
                shownotification(context, "Internet Available" , "Connected")
            }else{
                Log.d("InternetCheck", "onReceive: Internet not available")
                shownotification(context, "Internet Not Available" , "Not Connected")
            }
        }


    }

    private fun isInternetAvailable(context: Context) : Boolean{
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false

        val capabilities = cm.getNetworkCapabilities(network) ?: return false;
        return when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }
    }

    private fun shownotification(
        context: Context?,
        tile: String,
        body: String
    ) {
        val safeContext = context ?: return

        val channelId = "internet_status_channel"
        val channelName = "Internet Status"

        val notificationManager = safeContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Create channel for Android O and above
        val channel = android.app.NotificationChannel(
            channelId,
            channelName,
            NotificationManager.IMPORTANCE_DEFAULT
        )
        notificationManager.createNotificationChannel(channel)

        val notification = NotificationCompat.Builder(safeContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_background)
            .setContentTitle(tile)
            .setContentText(body)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notification)
    }

}