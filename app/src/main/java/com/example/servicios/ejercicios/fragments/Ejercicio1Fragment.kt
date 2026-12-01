package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioContador

class Ejercicio1Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val btnSecondary = view.findViewById<Button>(R.id.btnSecondary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 1: Contador en segundo plano"
        tvDescription.text = "Ejecuta código en segundo plano sin bloquear la interfaz. El servicio cuenta del 1 al 10 con pausas de 1s. Revisa el Logcat con el filtro 'ServicioContador'."
        btnPrimary.text = "Arrancar Servicio"
        btnSecondary.text = "Detener Servicio"
        btnSecondary.visibility = View.VISIBLE

        btnPrimary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioContador::class.java)
            requireContext().startService(intent)
            tvStatus.text = "Estado: Servicio arrancado. Contando en Logcat..."
        }

        btnSecondary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioContador::class.java)
            requireContext().stopService(intent)
            tvStatus.text = "Estado: Servicio detenido."
        }
    }
}
