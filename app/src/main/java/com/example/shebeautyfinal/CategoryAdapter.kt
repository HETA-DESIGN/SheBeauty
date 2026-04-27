package com.example.shebeautyfinal

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shebeautyfinal.databinding.ItemCategoryBinding

class CategoryAdapter(private val categories: List<Category>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.binding.categoryName.text = category.name
        
        // કેટેગરી માટે પાછા જૂના આઇકોન્સ સેટ કરવા
        val iconUrl = when(category.name) {
            "Makeup" -> "https://cdn-icons-png.flaticon.com/128/3163/3163195.png"
            "Skincare" -> "https://cdn-icons-png.flaticon.com/128/2553/2553642.png"
            "Haircare" -> "https://cdn-icons-png.flaticon.com/128/3163/3163231.png"
            "Fragrance" -> "https://cdn-icons-png.flaticon.com/128/3059/3059439.png"
            "Bath & Body" -> "https://cdn-icons-png.flaticon.com/128/3163/3163212.png"
            else -> "https://cdn-icons-png.flaticon.com/128/3163/3163195.png"
        }

        Glide.with(holder.itemView.context)
            .load(iconUrl)
            .into(holder.binding.categoryImage)

        holder.binding.root.setOnClickListener {
            val intent = Intent(holder.itemView.context, CategoryActivity::class.java)
            intent.putExtra("CATEGORY_NAME", category.name)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = categories.size
}
