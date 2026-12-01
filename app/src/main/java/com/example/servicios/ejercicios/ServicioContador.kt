package com.example.servicios.ejercicios

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ServicioContador : Service() {
    private var hilo: Thread? = null
    private var activo = false

    override fun onCreate() {
        super.onCreate()
        Log.d("ServicioContador", "Servicio creado")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("ServicioContador", "Servicio arrancado $startId")
        activo = true
        hilo = Thread {
            for (i in 1..10) {
                if (!activo) break
                Log.d("ServicioContador", "Valor: $i")
                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    break
                }
            }
            stopSelf(startId)
        }
        hilo?.start()
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        activo = false
        hilo?.interrupt()
        Log.d("ServicioContador", "Servicio detenido")
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
