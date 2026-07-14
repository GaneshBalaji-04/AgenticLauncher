package com.example.ai_agentic_launcher

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private lateinit var inputEditText: EditText
    private lateinit var sendButton: Button
    private lateinit var agent: Agent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        inputEditText = findViewById(R.id.inputEditText)
        sendButton = findViewById(R.id.sendButton)

        val llmManager = LlmManager(this)
        agent = Agent(this, llmManager)

        sendButton.setOnClickListener {
            val query = inputEditText.text.toString()
            if (query.isNotEmpty()) {
                inputEditText.text.clear()
                processTask(query)
            }
        }
    }

    private fun processTask(query: String) {
        resultTextView.append("\n\nUser: $query")
        resultTextView.append("\nThinking...")
        
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    agent.processRequest(query)
                }
                resultTextView.append("\nAgent: $response")
            } catch (e: Exception) {
                resultTextView.append("\nError: ${e.message}")
            }
        }
    }
}
