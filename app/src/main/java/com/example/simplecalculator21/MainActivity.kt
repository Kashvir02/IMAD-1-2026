package com.example.simplecalculator21

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)
        val operator = findViewById<EditText>(R.id.operator)
        val result = findViewById<TextView>(R.id.result)
        val button = findViewById<Button>(R.id.btnCalc)

        button.setOnClickListener {
            val s1 = num1.text.toString()
            val s2 = num2.text.toString()
            val op = operator.text.toString()

            if (s1.isEmpty() || s2.isEmpty() || op.isEmpty()) {
                Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val a = s1.toDoubleOrNull()
            val b = s2.toDoubleOrNull()

            if (a == null || b == null) {
                Toast.makeText(this, "Invalid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when (op) {
                "+" -> result.text = "Result: ${a + b}"
                "-" -> result.text = "Result: ${a - b}"
                "*" -> result.text = "Result: ${a * b}"
                "/" -> {
                    if (b == 0.0) {
                        result.text = "Error: Division by zero"
                    } else {
                        result.text = "Result: ${a / b}"
                    }
                }
                "%" -> {
                    if (b == 0.0) {
                        result.text = "Error: Modulo by zero"
                    } else {
                        result.text = "Result: ${a % b}"
                    }
                }
                else -> result.text = "Invalid Operator"
            }
        }
    }
}
