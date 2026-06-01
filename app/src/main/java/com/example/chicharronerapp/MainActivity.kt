package com.example.chicharronerapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlin.math.abs
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etA = findViewById<TextInputEditText>(R.id.coefficientA)
        val etB = findViewById<TextInputEditText>(R.id.coefficientB)
        val etC = findViewById<TextInputEditText>(R.id.coefficientC)
        val btnCalculate = findViewById<MaterialButton>(R.id.calculateButton)
        val btnReset = findViewById<MaterialButton>(R.id.resetButton)
        val tvResult = findViewById<TextView>(R.id.resultTextView)

        btnReset.setOnClickListener {
            etA.text?.clear()
            etB.text?.clear()
            etC.text?.clear()
            tvResult.text = getString(R.string.result_placeholder)
        }

        btnCalculate.setOnClickListener {
            val aStr = etA.text.toString()
            val bStr = etB.text.toString()
            val cStr = etC.text.toString()

            if (aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty()) {
                tvResult.text = getString(R.string.error_empty_fields)
                return@setOnClickListener
            }

            val a = aStr.toDoubleOrNull() ?: 0.0
            val b = bStr.toDoubleOrNull() ?: 0.0
            val c = cStr.toDoubleOrNull() ?: 0.0

            if (a == 0.0) {
                tvResult.text = getString(R.string.error_div_zero)
                return@setOnClickListener
            }

            val discriminant = b * b - 4 * a * c

            when {
                discriminant > 0 -> {
                    val x1 = (-b + sqrt(discriminant)) / (2 * a)
                    val x2 = (-b - sqrt(discriminant)) / (2 * a)
                    tvResult.text = getString(R.string.roots_real_two, x1, x2)
                }
                discriminant == 0.0 -> {
                    val x = -b / (2 * a)
                    tvResult.text = getString(R.string.roots_real_one, x)
                }
                else -> {
                    val realPart = -b / (2 * a)
                    val imaginaryPart = sqrt(abs(discriminant)) / (2 * a)
                    tvResult.text = getString(R.string.roots_imaginary, realPart, imaginaryPart, realPart, imaginaryPart)
                }
            }
        }
    }
}
