package com.example.servicios.ejercicios

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.widget.Toast

class ReceptorModoAvion : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_AIRPLANE_MODE_CHANGED) {
            val isEnabled = Settings.Global.getInt(
                context.contentResolver,
                Settings.Global.AIRPLANE_MODE_ON, 0
            ) != 0

            val mensaje = if (isEnabled) "Modo avión activado" else "Modo avión desactivado"
            Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
        }
    }
}
