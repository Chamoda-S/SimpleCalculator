package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvDisplay: TextView
    private lateinit var tvHistory: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstValue = Double.NaN
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)
        tvHistory = findViewById(R.id.tvHistory)

        setNumberButtonListeners()
        setOperationButtonListeners()

        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { deleteLast() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { appendDecimal() }
    }

    private fun setNumberButtonListeners() {
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )
        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { view ->
                val button = view as Button
                appendNumber(button.text.toString())
            }
        }
    }

    private fun setOperationButtonListeners() {
        val operations = mapOf<Int, String>(
            R.id.btnAdd to "+",
            R.id.btnSubtract to "-",
            R.id.btnMultiply to "*",
            R.id.btnDivide to "/",
            R.id.btnRemainder to "%"
        )
        for ((id, op) in operations) {
            findViewById<Button>(id).setOnClickListener { setOperation(op) }
        }
    }

    private fun appendNumber(number: String) {
        if (isNewOp) {
            currentInput = ""
            isNewOp = false
        }
        currentInput += number
        tvDisplay.text = currentInput
    }

    private fun appendDecimal() {
        if (  ) {
            currentInput = "0"
            isNewOp = false
        }
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0"
            currentInput += "."--
            tvDisplay.text = currentInput
        }
    }

    private fun deleteLast() {
        if (currentInput.isNotEmpty() && !isNewOp) {
            currentInput = currentInput.substring(0, currentInput.length - 1)
            tvDisplay.text = if (currentInput.isEmpty()) "0" else currentInput
        }
    }

    private fun setOperation(op: String) {
        if (currentInput.isNotEmpty()) {
            try {
                firstValue = currentInput.toDouble()
                operator = op
                tvHistory.text = "$firstValue $operator"
                isNewOp = true
            } catch (e: Exception) {
                tvDisplay.text = getString(R.string.error_invalid)
            }
        }
    }

    private fun calculate() {
        if (!firstValue.isNaN() && currentInput.isNotEmpty() && operator.isNotEmpty()) {
            try {
                val secondValue = currentInput.toDouble()
                var result = 0.0
                var hasError = false
                var errorMessage = ""

                when (operator) {
                    "+" -> result = firstValue + secondValue
                    "-" -> result = firstValue - secondValue
                    "*" -> result = firstValue * secondValue
                    "/" -> {
                        if (secondValue != 0.0) {
                            result = firstValue / secondValue
                        } else {
                            hasError = true
                            errorMessage = getString(R.string.error_div_zero)
                        }
                    }
                    "%" -> {
                        if (secondValue != 0.0) {
                            result = firstValue % secondValue
                        } else {
                            hasError = true
                            errorMessage = "Invalid modulo"
                        }
                    }
                }

                if (hasError) {
                    tvDisplay.text = getString(R.string.error_invalid)
                    tvHistory.text = errorMessage
                    firstValue = Double.NaN
                    operator = ""
                } else {
                    val resultString = if (result % 1 == 0.0) result.toLong().toString() else result.toString()
                    tvHistory.text = "$firstValue $operator $secondValue ="
                    tvDisplay.text = resultString
                    currentInput = resultString
                    firstValue = result
                }
                isNewOp = true
                operator = ""
            } catch (e: Exception) {
                tvDisplay.text = getString(R.string.error_invalid)
            }
        }
    }

    private fun clear() {
        currentInput = ""
        operator = ""
        firstValue = Double.NaN
        isNewOp = true
        tvDisplay.text = "0"
        tvHistory.text = ""
    }
}
