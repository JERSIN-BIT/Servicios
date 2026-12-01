package com.example.servicios.ejercicios.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.servicios.R

class Ejercicio7Fragment : Fragment(R.layout.fragment_ejercicio) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val btnPrimary = view.findViewById<Button>(R.id.btnPrimary)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        tvTitle.text = "Ejercicio 7: Receptor de Cargador"
        tvDescription.text = "El BroadcastReceiver 'ReceptorCargador' está registrado en el manifiesto. Conecta o desconecta el cargador físico o simúlalo en el emulador para ver el Toast."
        btnPrimary.visibility = View.GONE
        tvStatus.text = "Estado: Escuchando eventos de carga (ACTION_POWER_CONNECTED / DISCONNECTED)..."
    }
}
