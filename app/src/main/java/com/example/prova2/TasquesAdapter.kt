package com.example.prova2
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
class TasquesAdapter(private val onItemClick: (Tasca) -> Unit) : RecyclerView.Adapter<TascaViewHolder>() {

    private var tasques = listOf<Tasca>()

    fun setTasques(novesTasques: List<Tasca>) {
        tasques = novesTasques
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TascaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tasca, parent, false)
        return TascaViewHolder(view, onItemClick)
    }
    override fun getItemCount(): Int = tasques.size

    override fun onBindViewHolder(holder: TascaViewHolder, position: Int) {
        holder.bind(tasques[position])
    }

}