package com.example.recomendaciones.model


import androidx.annotation.DrawableRes

data class Recomendaciones(
    val day: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)