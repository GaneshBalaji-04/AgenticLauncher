package com.example.agenticlauncher.chat.manager

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockChatManager @Inject constructor() : ChatManager {
    override suspend fun sendMessage(prompt: String): String {
        delay(1000) // Simulate network/processing delay
        return "This is a mock response to: \"$prompt\". AI integration will be added in future phases."
    }
}
