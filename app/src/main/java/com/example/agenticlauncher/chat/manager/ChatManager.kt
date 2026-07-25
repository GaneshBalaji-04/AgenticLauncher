package com.example.agenticlauncher.chat.manager

interface ChatManager {
    suspend fun sendMessage(prompt: String): String
}
