package com.example.servicios

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.servicios.ejercicios.fragments.*

class EjerciciosPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 8

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> Ejercicio1Fragment()
            1 -> Ejercicio2Fragment()
            2 -> Ejercicio3Fragment()
            3 -> Ejercicio4Fragment()
            4 -> Ejercicio5Fragment()
            5 -> Ejercicio6Fragment()
            6 -> Ejercicio7Fragment()
            7 -> Ejercicio8Fragment()
            else -> Ejercicio1Fragment()
        }
    }
}
