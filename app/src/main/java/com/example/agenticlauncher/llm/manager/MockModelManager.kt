package com.example.agenticlauncher.llm.manager

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockModelManager @Inject constructor() : ModelManager {
    override suspend fun loadModel() {
        delay(500)
    }

    override suspend fun unloadModel() {
        delay(100)
    }

    override suspend fun generate(prompt: String): String {
        delay(1000)
        return "Mock generated response for: $prompt"
    }
}
