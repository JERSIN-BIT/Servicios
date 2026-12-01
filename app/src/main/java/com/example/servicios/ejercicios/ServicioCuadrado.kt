package com.example.servicios.ejercicios

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ServicioCuadrado : Service() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val n = intent?.getDoubleExtra("numero", 0.0) ?: 0.0
        val resultado = n * n
        Log.d("ServicioCuadrado", "El cuadrado de $n es $resultado")
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
