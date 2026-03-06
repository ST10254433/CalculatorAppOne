package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculatorAppTheme {
                CalculatorUI()
            }
        }
    }
}

@Composable
fun CalculatorUI() {

    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operator by remember { mutableStateOf("") }
    var newNumber by remember { mutableStateOf(true) }

    fun onNumberClick(number: String) {
        display = if (newNumber) number else display + number
        newNumber = false
    }

    fun onOperatorClick(op: String) {
        firstNumber = display.toDouble()
        operator = op
        newNumber = true
    }

    fun calculate() {
        val secondNumber = display.toDouble()

        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> firstNumber / secondNumber
            else -> secondNumber
        }

        display = result.toString()
        newNumber = true
    }

    fun clear() {
        display = "0"
        firstNumber = 0.0
        operator = ""
        newNumber = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = display,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )

        val buttons = listOf(
            listOf("7","8","9","/"),
            listOf("4","5","6","*"),
            listOf("1","2","3","-"),
            listOf("0","C","=","+")
        )

        buttons.forEach { row ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                row.forEach { label ->

                    Button(
                        onClick = {

                            when(label){

                                "C" -> clear()

                                "=" -> calculate()

                                "+","-","*","/" ->
                                    onOperatorClick(label)

                                else ->
                                    onNumberClick(label)
                            }

                        },
                        modifier = Modifier
                            .padding(8.dp)
                            .size(70.dp)
                    ) {
                        Text(label, fontSize = 22.sp)
                    }
                }
            }
        }
    }
}