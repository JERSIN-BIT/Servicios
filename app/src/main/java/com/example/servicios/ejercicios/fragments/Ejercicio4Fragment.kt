package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioCuadrado

class Ejercicio4Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val etInput = view.findViewById<EditText>(R.id.etInput)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 4: Parámetros con EditText"
        tvDescription.text = "Solicita al usuario un número mediante un EditText y envíalo al servicio para calcular su cuadrado. Revisa el Logcat ('ServicioCuadrado')."
        etInput.visibility = View.VISIBLE
        etInput.setText("4.0")
        btnPrimary.text = "Calcular Cuadrado"

        btnPrimary.setOnClickListener {
            val valor = etInput.text.toString().toDoubleOrNull() ?: 0.0
            val intent = Intent(requireContext(), ServicioCuadrado::class.java).apply {
                putExtra("numero", valor)
            }
            requireContext().startService(intent)
            tvStatus.text = "Estado: Enviado valor $valor para calcular cuadrado."
        }
    }
}
