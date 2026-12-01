package com.example.servicios.ejercicios

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ServicioFactorial : Service() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val numero = intent?.getIntExtra("numero", 5) ?: 5
        Thread {
            var factorial = 1L
            for (i in 1..numero) {
                factorial *= i
            }
            Log.d("ServicioFactorial", "El factorial de $numero es $factorial")
        }.start()
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
