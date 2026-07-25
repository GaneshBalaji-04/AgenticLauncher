package com.example.agenticlauncher.di

import com.example.agenticlauncher.chat.manager.ChatManager
import com.example.agenticlauncher.chat.manager.MockChatManager
import com.example.agenticlauncher.launcher.manager.LauncherManager
import com.example.agenticlauncher.launcher.manager.LauncherManagerImpl
import com.example.agenticlauncher.llm.manager.MockModelManager
import com.example.agenticlauncher.llm.manager.ModelManager
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindLauncherManager(
        launcherManagerImpl: LauncherManagerImpl
    ): LauncherManager

    @Binds
    @Singleton
    abstract fun bindChatManager(
        mockChatManager: MockChatManager
    ): ChatManager

    @Binds
    @Singleton
    abstract fun bindModelManager(
        mockModelManager: MockModelManager
    ): ModelManager
}
