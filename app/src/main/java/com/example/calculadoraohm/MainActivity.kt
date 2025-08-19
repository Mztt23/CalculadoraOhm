package com.example.calculadoraohm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.calculadoraohm.calculations.Calculator

class MainActivity : AppCompatActivity() {
    private lateinit var txtNmr1: EditText
    private lateinit var txtNmr2: EditText
    private lateinit var txvResultado: TextView
    private val calculator = Calculator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        
        txtNmr1 = findViewById(R.id.txtNmr1)
        txtNmr2 = findViewById(R.id.txtNmr2)
        txvResultado = findViewById(R.id.txvResultado)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun calcularOhm(view: View) {
        try {
            val resistance = txtNmr1.text.toString().toDoubleOrNull()
            val current = txtNmr2.text.toString().toDoubleOrNull()

            if (resistance == null || current == null) {
                Toast.makeText(this, "Insira números válidos", Toast.LENGTH_SHORT).show()
                return
            }

            val voltage = calculator.calculateVoltage(resistance, current)
            txvResultado.text = "Voltagem: $voltage V"
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
        }
    }
}