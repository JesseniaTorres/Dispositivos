package com.example.dispositivos

import androidx.annotation.DrawableRes

data class Libro(val titulo: String, val autor: String, @DrawableRes val portada: Int)