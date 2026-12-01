package com.example.servicios.ejercicios.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R

class Ejercicio8Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 8: Receptor de Modo Avión"
        tvDescription.text = "El BroadcastReceiver 'ReceptorModoAvion' está registrado en el manifiesto. Cambia el estado del modo avión en el dispositivo/emulador para ver el Toast."
        btnPrimary.visibility = View.GONE
        tvStatus.text = "Estado: Escuchando cambios en Modo Avión..."
    }
}
