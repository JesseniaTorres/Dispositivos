package com.example.dispositivos

import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity

class LibrosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_libros)

        val gvLibros = findViewById<GridView>(R.id.gvLibros)

        val libros = listOf(
            Libro("Cien años de soledad", "Gabriel García Márquez", R.drawable.libro1),
            Libro("Don Quijote de la Mancha", "Miguel de Cervantes", R.drawable.libro2),
            Libro("El Principito", "Antoine de Saint-Exupéry", R.drawable.libro3),
            Libro("Orgullo y prejuicio", "Jane Austen", R.drawable.libro4),
            Libro("1984", "George Orwell", R.drawable.libro5),
            Libro("El Hobbit", "J.R.R. Tolkien", R.drawable.libro6)
        )

        gvLibros.adapter = LibroAdapter(this, libros)
    }
}