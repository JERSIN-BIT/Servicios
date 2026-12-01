package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioNotificacionAccion

class Ejercicio5Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 5: Notificación con Botones"
        tvDescription.text = "Crea una notificación con acciones: 'Ver detalles' (abre DetalleActivity) y 'Cancelar' (cierra la notificación)."
        btnPrimary.text = "Lanzar Notificación con Acciones"

        btnPrimary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioNotificacionAccion::class.java)
            requireContext().startService(intent)
            tvStatus.text = "Estado: Notificación lanzada. Revisa la barra de estado."
        }
    }
}
