package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioFactorial

class Ejercicio2Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 2: Factorial mediante Intent"
        tvDescription.text = "Envía información desde la actividad al servicio mediante Intent (número 5). El servicio calcula su factorial en un hilo. Revisa el Logcat ('ServicioFactorial')."
        btnPrimary.text = "Calcular Factorial (n = 5)"

        btnPrimary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioFactorial::class.java).apply {
                putExtra("numero", 5)
            }
            requireContext().startService(intent)
            tvStatus.text = "Estado: Intent enviado con n = 5. Revisa Logcat."
        }
    }
}
