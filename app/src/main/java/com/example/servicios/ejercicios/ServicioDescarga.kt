package com.example.servicios.ejercicios

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ServicioDescarga : Service() {
    private var hilo: Thread? = null
    private var activo = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        activo = true
        hilo = Thread {
            for (i in 1..10) {
                if (!activo) break
                Log.d("ServicioDescarga", "Archivo descargado: $i de 10")
                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    break
                }
            }
            if (activo) {
                Log.d("ServicioDescarga", "Descarga completada")
            }
            stopSelf(startId)
        }
        hilo?.start()
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        activo = false
        hilo?.interrupt()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
