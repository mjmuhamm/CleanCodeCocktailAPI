package com.example.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.domain.model.Drink
import com.example.ui.databinding.ItemCocktailBinding

class CocktailAdapter(private val cocktailItems: List<Drink>): RecyclerView.Adapter<CocktailAdapter.CocktailViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CocktailViewHolder {
        val binding = ItemCocktailBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CocktailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CocktailViewHolder, position: Int) {
        val item = cocktailItems[position]

        holder.binding.apply {
            name.text = item.strDrink
            instructions.text = item.strInstructions

            Glide.with(holder.itemView.context).load(item.strDrinkThumb).circleCrop().into(imageView)
        }
    }

    override fun getItemCount(): Int {
       return cocktailItems.size
    }


    class CocktailViewHolder(val binding: ItemCocktailBinding) : RecyclerView.ViewHolder(binding.root)

}