package com.example.ai_agentic_launcher

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager

class ToolManager(private val context: Context) {

    fun getInstalledApps(): String {
        val mainIntent = Intent(Intent.ACTION_MAIN, null)
        mainIntent.addCategory(Intent.CATEGORY_LAUNCHER)
        val pkgAppsList = context.packageManager.queryIntentActivities(mainIntent, 0)
        return pkgAppsList.joinToString(", ") { it.activityInfo.packageName }
    }

    fun launchApp(packageName: String): String {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
        return if (launchIntent != null) {
            context.startActivity(launchIntent)
            "Launched $packageName"
        } else {
            "Could not find app $packageName"
        }
    }

    // Example of a data-fetching tool
    fun getSystemInfo(): String {
        return "Model: ${android.os.Build.MODEL}, SDK: ${android.os.Build.VERSION.SDK_INT}"
    }
}
