package com.example.calculadoradeimc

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

        val edtPeso = findViewById<EditText>(R.id.peso)
        val edtAltura = findViewById<EditText>(R.id.altura)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        val txtIMC = findViewById<TextView>(R.id.textView5)
        val txtClassificacao = findViewById<TextView>(R.id.textView6)

        btnCalcular.setOnClickListener {

            val peso = edtPeso.text.toString()
            val altura = edtAltura.text.toString()

            if (peso.isEmpty() || altura.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            } else {

                val p = peso.toDouble()
                val a = altura.toDouble()

                val imc = p / (a * a)

                txtIMC.text = String.format("%.2f", imc)

                if (imc < 18.5) {
                    txtClassificacao.text = "Abaixo do peso"
                } else if (imc < 25) {
                    txtClassificacao.text = "Peso normal"
                } else if (imc < 30) {
                    txtClassificacao.text = "Sobrepeso"
                } else if (imc < 35) {
                    txtClassificacao.text = "Obesidade I"
                } else if (imc < 40) {
                    txtClassificacao.text = "Obesidade II"
                } else {
                    txtClassificacao.text = "Obesidade III"
                }
            }
        }
    }
}