package com.example.dispositivos

import android.widget.TextView
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: DispositivoAdapter
    private lateinit var tvTitulo: TextView
    private val listaCompleta = listOf(
        Dispositivo("Celular", "Samsung Galaxy - Teléfono inteligente", R.drawable.ic_telefono),
        Dispositivo("Laptop", "Dell XPS - Computadora portátil", R.drawable.ic_laptop),
        Dispositivo("Tablet", "iPad Pro - Tableta", R.drawable.ic_tablet),
        Dispositivo("Audífonos", "Sony WH-1000XM5 - Audífonos", R.drawable.ic_audifonos),
        Dispositivo("Cámara", "Canon EOS R50 - Cámara", R.drawable.ic_camara),
        Dispositivo("TV", "LG C3 OLED - Televisor", R.drawable.ic_tv),
        Dispositivo("Consola", "PlayStation 5 - Consola de videojuegos", R.drawable.ic_consola),
        Dispositivo("Reloj", "Apple Watch - Reloj inteligente", R.drawable.ic_reloj),
        Dispositivo("Plegable", "Samsung Z Fold - Teléfono plegable", R.drawable.ic_plegable),
        Dispositivo("Gafas XR", "Gafas de realidad mixta", R.drawable.ic_xr)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvTitulo = findViewById(R.id.tvTitulo)

        val rv = findViewById<RecyclerView>(R.id.rvDispositivos)
        val searchView = findViewById<SearchView>(R.id.searchView)

        adapter = DispositivoAdapter(listaCompleta) { dispositivo ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("nombre", dispositivo.nombre)
            intent.putExtra("descripcion", dispositivo.descripcion)
            intent.putExtra("icono", dispositivo.icono)
            startActivity(intent)
        }

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        actualizarTitulo()

        //Commit 2: Filtro por nombre y descripcion
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtrada = listaCompleta.filter {
                    it.nombre.contains(newText ?: "", ignoreCase = true) ||
                    it.descripcion.contains(newText ?: "", ignoreCase = true)
                }
                adapter.actualizarLista(filtrada)
                actualizarTitulo()
                return true
            }
        })
    }
    fun actualizarTitulo() {
        tvTitulo.text = "Dispositivos (${adapter.itemCount})"
    }
}