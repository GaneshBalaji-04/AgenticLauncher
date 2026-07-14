package com.example.ai_agentic_launcher

import android.content.Context
import org.json.JSONObject
import java.io.File

class MemoryManager(context: Context) {
    private val memoryFile = File(context.filesDir, "long_term_memory.json")
    private var data = JSONObject()

    init {
        if (memoryFile.exists()) {
            data = JSONObject(memoryFile.readText())
        }
    }

    fun saveInfo(key: String, value: String) {
        data.put(key, value)
        memoryFile.writeText(data.toString())
    }

    fun getInfo(key: String): String? {
        return if (data.has(key)) data.getString(key) else null
    }

    fun getAllMemory(): String {
        return data.toString(2)
    }
}
