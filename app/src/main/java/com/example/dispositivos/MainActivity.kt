package com.example.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val adaptador = DispositivoAdapter(this, Catalogo.dispositivos)
        val lvDispositivos = findViewById<ListView>(R.id.lvDispositivos)
        lvDispositivos.adapter = adaptador

        lvDispositivos.setOnItemClickListener { _, _, position, _ ->
            val d = adaptador.getItem(position)
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnLibros).setOnClickListener {
            startActivity(Intent(this, LibrosActivity::class.java))
        }
    }
}