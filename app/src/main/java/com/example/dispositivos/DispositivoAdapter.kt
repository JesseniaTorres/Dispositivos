package com.example.dispositivos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DispositivoAdapter(
    private var lista: List<Dispositivo>,
    private val onClick: (Dispositivo) -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivIcono: ImageView = view.findViewById(R.id.ivIcono)
        val tvNombre: TextView = view.findViewById(R.id.tvNombre)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.ivIcono.setImageResource(item.icono)
        holder.tvNombre.text = item.nombre
        holder.tvDescripcion.text = item.descripcion
        val card = holder.itemView as androidx.cardview.widget.CardView
        if (position == 0) {
            // Primera tarjeta destacada
            card.setCardBackgroundColor(android.graphics.Color.parseColor("#FFF3CD"))
        } else {
            card.setCardBackgroundColor(android.graphics.Color.WHITE)
        }
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<Dispositivo>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}