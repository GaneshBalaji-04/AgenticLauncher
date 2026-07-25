package com.example.agenticlauncher.llm.manager

interface ModelManager {
    suspend fun loadModel()
    suspend fun unloadModel()
    suspend fun generate(prompt: String): String
}
