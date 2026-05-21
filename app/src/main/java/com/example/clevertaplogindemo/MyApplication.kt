package com.example.clevertaplogindemo

import android.app.Application
import android.os.Build
import com.clevertap.android.sdk.ActivityLifecycleCallback
import com.clevertap.android.sdk.CleverTapAPI

class MyApplication : Application() {

    override fun onCreate() {
        // Register activity lifecycle callbacks BEFORE super.onCreate so
        // CleverTap can capture the very first activity create.
        ActivityLifecycleCallback.register(this)
        super.onCreate()

        // Verbose logs during development
        CleverTapAPI.setDebugLevel(CleverTapAPI.LogLevel.VERBOSE)

        // Create a default notification channel (Android 8.0+) so pushes show up
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CleverTapAPI.createNotificationChannel(
                applicationContext,
                "CleverTapChannel",
                "CleverTap Notifications",
                "Notifications from CleverTap",
                android.app.NotificationManager.IMPORTANCE_HIGH,
                true
            )
        }

        // Touch the default instance so CleverTap initializes from manifest meta-data.
        // Account ID, token, and region are read from AndroidManifest.xml.
        val instance = CleverTapAPI.getDefaultInstance(applicationContext)
        android.util.Log.d(
            "CleverTapDemo",
            "CleverTap default instance = $instance (null means manifest creds are missing/invalid)"
        )
    }
}
