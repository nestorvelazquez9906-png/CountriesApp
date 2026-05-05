package com.example.countriesapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide



class CountryAdapter(
    private val list: List<Country>
) : RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    class CountryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgFlag: ImageView = view.findViewById(R.id.imgFlag)
        val txtCountryName: TextView = view.findViewById(R.id.txtCountryName)
        val txtCapital: TextView = view.findViewById(R.id.txtCapital)
        val txtPopulation: TextView = view.findViewById(R.id.txtPopulation)
        val txtRegion: TextView = view.findViewById(R.id.txtRegion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = list[position]

        holder.txtCountryName.text = country.name.common
        holder.txtCapital.text = "Capital: ${country.capital?.joinToString(", ") ?: "N/A"}"

        val formatter = java.text.NumberFormat.getNumberInstance(java.util.Locale.getDefault())
        holder.txtPopulation.text = "Población: ${formatter.format(country.population)}"
        holder.txtRegion.text = "Región: ${country.region}"

        Glide.with(holder.itemView.context)
            .load(country.flags.png)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_close_clear_cancel)
            .into(holder.imgFlag)
    }

    override fun getItemCount() = list.size
}