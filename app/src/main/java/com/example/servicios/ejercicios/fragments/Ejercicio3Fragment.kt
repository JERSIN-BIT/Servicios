package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioDescarga

class Ejercicio3Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val btnSecondary = view.findViewById<Button>(R.id.btnSecondary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 3: Simulación de Descarga"
        tvDescription.text = "Simula la descarga de 10 archivos en segundo plano (pausa de 1s por archivo). Revisa el Logcat ('ServicioDescarga')."
        btnPrimary.text = "Iniciar Descarga"
        btnSecondary.text = "Detener Descarga"
        btnSecondary.visibility = View.VISIBLE

        btnPrimary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioDescarga::class.java)
            requireContext().startService(intent)
            tvStatus.text = "Estado: Descargando archivos..."
        }

        btnSecondary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioDescarga::class.java)
            requireContext().stopService(intent)
            tvStatus.text = "Estado: Descarga cancelada."
        }
    }
}
