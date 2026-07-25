package com.example.agenticlauncher.launcher.manager

import com.example.agenticlauncher.launcher.model.AppInfo

interface LauncherManager {
    fun launch(packageName: String)
    fun getInstalledApps(): List<AppInfo>
}
