package com.example.palette

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class CardsAdapter(private val items: ArrayList<Tarjeta>) :
    RecyclerView.Adapter<CardsAdapter.TarjViewHolder>() {

    //Ahora onClick recibe una Tarjeta, no una View
    var onClick: ((Tarjeta, ImageView) -> Unit)? = null

    class TarjViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imagen: ImageView = itemView.findViewById(R.id.image1)

        fun bindTarjeta(t: Tarjeta, onClick: ((Tarjeta, ImageView) -> Unit)?) {
            imagen.setImageResource(t.imagen)
            imagen.transitionName = "tranphoto"
            itemView.setOnClickListener { onClick?.invoke(t, imagen) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarjViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cards, parent, false)
        return TarjViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: TarjViewHolder, position: Int) {
        val item = items[position]
        holder.bindTarjeta(item, onClick)
    }

    override fun getItemCount(): Int = items.size
}
