package com.example.ai_agentic_launcher

import android.content.Context
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import java.io.File

class LlmManager(context: Context) {
    private var llmInference: LlmInference? = null
    private val modelPath = File(context.filesDir, "model.bin").absolutePath

    init {
        if (File(modelPath).exists()) {
            val options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(modelPath)
                .build()
            llmInference = LlmInference.createFromOptions(context, options)
        }
    }

    fun generateResponse(prompt: String): String {
        val inference = llmInference ?: return "Model not found at $modelPath. Please download a compatible model (e.g. Gemma 2B) and save it as 'model.bin' in the app's files directory."
        return try {
            inference.generateResponse(prompt)
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}
