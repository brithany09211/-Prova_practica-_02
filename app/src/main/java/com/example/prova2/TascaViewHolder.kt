package com.example.prova2

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.prova2.Categoria
import com.example.prova2.Estat

class TascaViewHolder(itemView: View, private val onItemClick: (Tasca) -> Unit) : RecyclerView.ViewHolder(itemView) {
    private val nom: TextView = itemView.findViewById(R.id.tvNom)
    private val categoria: TextView = itemView.findViewById(R.id.tvCategoria)
    private val data: TextView = itemView.findViewById(R.id.tvData)
    private val estat: TextView = itemView.findViewById(R.id.tvEstat)

    fun bind(tasca: Tasca) {
        nom.text = tasca.nom
        categoria.Categoria = tasca.Categoria
        data.text = tasca.data
        estat.Estat = tasca.estat

        itemView.setOnClickListener {
            onItemClick(tasca)
        }
    }
}
