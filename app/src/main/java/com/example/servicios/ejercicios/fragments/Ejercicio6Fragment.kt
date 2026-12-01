package com.example.servicios.ejercicios.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R
import com.example.servicios.ejercicios.ServicioNotificacionImagen

class Ejercicio6Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 6: Notificación con Imagen Grande"
        tvDescription.text = "Utiliza el estilo BigPictureStyle para mostrar una imagen grande en la notificación."
        btnPrimary.text = "Lanzar Notificación con Imagen"

        btnPrimary.setOnClickListener {
            val intent = Intent(requireContext(), ServicioNotificacionImagen::class.java)
            requireContext().startService(intent)
            tvStatus.text = "Estado: Notificación con imagen lanzada."
        }
    }
}
