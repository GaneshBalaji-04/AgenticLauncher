package com.example.ai_agentic_launcher

import android.content.Context

class Agent(private val context: Context, private val llmManager: LlmManager) {

    private val toolManager = ToolManager(context)
    private val memoryManager = MemoryManager(context)
    private val shortTermMemory = mutableListOf<Message>()

    data class Message(val role: String, val content: String)

    suspend fun processRequest(userInput: String): String {
        shortTermMemory.add(Message("user", userInput))
        
        var response = llmManager.generateResponse(buildPrompt())
        
        // Tool Loop (limited to 3 iterations to prevent infinite loops)
        var iterations = 0
        while (response.contains("ACTION:") && iterations < 3) {
            val actionLine = response.lines().find { it.startsWith("ACTION:") }
            if (actionLine != null) {
                val actionResult = executeAction(actionLine)
                
                shortTermMemory.add(Message("assistant", response))
                shortTermMemory.add(Message("system", "OBSERVATION: $actionResult"))
                
                response = llmManager.generateResponse(buildPrompt())
            }
            iterations++
        }

        shortTermMemory.add(Message("assistant", response))
        return response
    }

    private fun executeAction(actionLine: String): String {
        val parts = actionLine.removePrefix("ACTION:").trim().split(" ", limit = 2)
        val action = parts[0]
        val arg = if (parts.size > 1) parts[1] else ""

        return when (action) {
            "LIST_APPS" -> toolManager.getInstalledApps()
            "LAUNCH_APP" -> toolManager.launchApp(arg)
            "GET_INFO" -> toolManager.getSystemInfo()
            "SAVE_MEMORY" -> {
                val kv = arg.split(":", limit = 2)
                if (kv.size == 2) {
                    memoryManager.saveInfo(kv[0].trim(), kv[1].trim())
                    "Saved to long-term memory"
                } else "Invalid format. Use SAVE_MEMORY key:value"
            }
            "SEARCH_OFFERS" -> {
                // Mock tool for the food app use case
                "Zomato: 20% off on Pizza, Swiggy: 30% off on Burgers. Swiggy has better offers currently."
            }
            "READ_SCREEN" -> {
                AgentAccessibilityService.instance?.getScreenContent() ?: "Accessibility Service not enabled."
            }
            "CLICK_TEXT" -> {
                val success = AgentAccessibilityService.instance?.findTextAndClick(arg) ?: false
                if (success) "Clicked on '$arg'" else "Could not find or click '$arg'"
            }
            else -> "Unknown action: $action"
        }
    }

    private fun buildPrompt(): String {
        val history = shortTermMemory.takeLast(10).joinToString("\n") { "${it.role}: ${it.content}" }
        val longTermMemory = memoryManager.getAllMemory()
        
        return """
            You are a Mobile Agentic Launcher. You can perform actions on the phone.
            Available Actions:
            - LIST_APPS: Returns a list of installed app package names.
            - LAUNCH_APP [package_name]: Launches the specified app.
            - GET_INFO: Returns system information.
            - SAVE_MEMORY [key:value]: Saves important user info to long-term memory.
            - SEARCH_OFFERS [food_item]: Scans food apps for the best offers.
            - READ_SCREEN: Scrapes the current screen for text and elements.
            - CLICK_TEXT [text]: Clicks on an element with the given text.

            To use an action, output exactly: ACTION: [ACTION_NAME] [ARG]
            Example: ACTION: LAUNCH_APP com.google.android.youtube

            Strategy for Food Ordering:
            1. LIST_APPS to see if Zomato/Swiggy are installed.
            2. LAUNCH_APP to open them.
            3. READ_SCREEN to see offers and items.
            4. CLICK_TEXT to select items and proceed to checkout.

            Long-Term Memory (User Preferences):
            $longTermMemory

            Recent Conversation History:
            $history
            
            Assistant Thought: (Internal reasoning)
            Assistant:
        """.trimIndent()
    }
}


