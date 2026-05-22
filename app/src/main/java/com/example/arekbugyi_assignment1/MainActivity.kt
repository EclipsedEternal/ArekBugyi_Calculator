package com.example.arekbugyi_assignment1

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.arekbugyi_assignment1.ui.theme.ArekBugyi_Assignment1Theme

class MainActivity : ComponentActivity() {
    private lateinit var workingTV: TextView
    private lateinit var resultsTV: TextView

    private var workings: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        workingTV = findViewById(R.id.working)
        resultsTV = findViewById(R.id.results)

        workingTV.text = ""
        resultsTV.text = ""
    }

    // Number and decimal button clicks
    fun numberAction(view: View) {
        val button = view as Button
        workings += button.text.toString()
        workingTV.text = workings
    }

    // Operator button clicks (+, -, *, /)
    fun operatorAction(view: View) {
        val button = view as Button
        val value = button.text.toString()

        // Prevent two operators in a row
        if (workings.isNotEmpty()) {
            val lastChar = workings.last()

            if (lastChar == '+' ||
                lastChar == '-' ||
                lastChar == '*' ||
                lastChar == '/'
            ) {
                workings = workings.dropLast(1)
            }

            workings += value
            workingTV.text = workings
        }
    }

    // Clear everything
    fun allClearAction(view: View) {
        workings = ""
        workingTV.text = ""
        resultsTV.text = ""
    }

    // Remove last character
    fun backSpaceAction(view: View) {
        if (workings.isNotEmpty()) {
            workings = workings.dropLast(1)
            workingTV.text = workings
        }
    }

    // Calculate result
    fun equalsAction(view: View) {
        try {
            val result = calculateResult(workings)
            resultsTV.text = result
        } catch (e: Exception) {
            resultsTV.text = "Error"
        }
    }

    // Expression calculator
    private fun calculateResult(expression: String): String {
        val engine = ScriptEngineManager().getEngineByName("rhino")
        val result = engine.eval(expression).toString()

        // Remove .0 for whole numbers
        return if (result.endsWith(".0")) {
            result.dropLast(2)
        } else {
            result
        }
    }
}