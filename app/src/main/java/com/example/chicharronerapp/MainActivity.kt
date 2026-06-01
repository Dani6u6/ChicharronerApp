package com.example.chicharronerapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale
import kotlin.math.sqrt
import kotlin.math.abs

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etA = findViewById<EditText>(R.id.coefficientA)
        val etB = findViewById<EditText>(R.id.coefficientB)
        val etC = findViewById<EditText>(R.id.coefficientC)
        val btnCalculate = findViewById<Button>(R.id.calculateButton)
        val tvResult = findViewById<TextView>(R.id.resultTextView)

        btnCalculate.setOnClickListener {
            val aStr = etA.text.toString()
            val bStr = etB.text.toString()
            val cStr = etC.text.toString()

            if (aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty()) {
                tvResult.text = "Por favor, ingresa todos los coeficientes"
                return@setOnClickListener
            }

            val a = aStr.toDoubleOrNull() ?: 0.0
            val b = bStr.toDoubleOrNull() ?: 0.0
            val c = cStr.toDoubleOrNull() ?: 0.0

            if (a == 0.0) {
                tvResult.text = "El coeficiente 'a' no puede ser 0 (división entre cero)"
                return@setOnClickListener
            }

            val discriminant = b * b - 4 * a * c

            when {
                discriminant > 0 -> {
                    val x1 = (-b + sqrt(discriminant)) / (2 * a)
                    val x2 = (-b - sqrt(discriminant)) / (2 * a)
                    tvResult.text = String.format(Locale.getDefault(), "Dos raíces reales:\nx1 = %.4f\nx2 = %.4f", x1, x2)
                }
                discriminant == 0.0 -> {
                    val x = -b / (2 * a)
                    tvResult.text = String.format(Locale.getDefault(), "Una raíz real única:\nx = %.4f", x)
                }
                else -> {
                    val realPart = -b / (2 * a)
                    val imaginaryPart = sqrt(abs(discriminant)) / (2 * a)
                    tvResult.text = String.format(
                        Locale.getDefault(),
                        "Raíces imaginarias:\nx1 = %.4f + %.4fi\nx2 = %.4f - %.4fi",
                        realPart, imaginaryPart, realPart, imaginaryPart
                    )
                }
            }
        }
    }
}
