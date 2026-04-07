package com.bluu.myapplication.view

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bluu.myapplication.R
import com.bluu.myapplication.databinding.ItemCountryBinding
import com.bluu.myapplication.model.Country

class CountryListAdapter(var data: ArrayList<Country>) :
    RecyclerView.Adapter<CountryListAdapter.CountryViewHolder>() {

    fun updateData(countries: List<Country>) {
        data.clear()
        data.addAll(countries)
        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = CountryViewHolder(
        LayoutInflater.from(parent.context).inflate(R.layout.item_country, parent, false)
    )

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        holder.bind(data[position])
    }

    override fun getItemCount(): Int = data.size


    class CountryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val binding = ItemCountryBinding.bind(view)
        private val countryName = binding.tvCountryName
        fun bind(country: Country) {
            countryName.text = country.countryName
        }
    }

}