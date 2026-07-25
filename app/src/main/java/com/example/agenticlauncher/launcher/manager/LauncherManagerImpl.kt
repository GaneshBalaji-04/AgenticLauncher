package com.example.agenticlauncher.launcher.manager

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import com.example.agenticlauncher.launcher.model.AppInfo
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LauncherManagerImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : LauncherManager {

    private val packageManager: PackageManager = context.packageManager

    override fun launch(packageName: String) {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        intent?.let {
            it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(it)
        }
    }

    override fun getInstalledApps(): List<AppInfo> {
        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        return packageManager.queryIntentActivities(intent, 0).map { resolveInfo ->
            AppInfo(
                packageName = resolveInfo.activityInfo.packageName,
                label = resolveInfo.loadLabel(packageManager).toString(),
                icon = resolveInfo.loadIcon(packageManager)
            )
        }.sortedBy { it.label.lowercase() }
    }
}
