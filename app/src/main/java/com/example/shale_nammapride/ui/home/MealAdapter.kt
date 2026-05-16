package com.example.shale_nammapride.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.shale_nammapride.databinding.ItemMealCardBinding

class MealAdapter(private val meals: List<Meal>) :
    RecyclerView.Adapter<MealAdapter.MealViewHolder>() {

    data class Meal(val day: String, val menu: String, val imageRes: Int)

    class MealViewHolder(val binding: ItemMealCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val binding = ItemMealCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = meals[position]
        holder.binding.tvDayName.text = meal.day
        holder.binding.tvMealMenu.text = meal.menu
        holder.binding.imgMeal.setImageResource(meal.imageRes)
    }

    override fun getItemCount() = meals.size
}
