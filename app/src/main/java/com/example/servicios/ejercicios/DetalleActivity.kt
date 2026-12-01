package com.example.servicios.ejercicios

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this).apply {
            text = "¡Detalles de la Notificación (Ejercicio 5)!"
            textSize = 20f
            setPadding(32, 32, 32, 32)
        }
        setContentView(textView)
    }
}
