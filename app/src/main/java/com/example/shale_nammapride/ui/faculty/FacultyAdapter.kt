package com.example.shale_nammapride.ui.faculty

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shale_nammapride.databinding.ItemFacultyBinding

class FacultyAdapter(private val facultyList: List<Faculty>) :
    RecyclerView.Adapter<FacultyAdapter.FacultyViewHolder>() {

    data class Faculty(
        val name: String,
        val qualification: String,
        val designation: String,
        val imagePath: String // Can be a drawable name or a Firebase Storage path
    )

    class FacultyViewHolder(val binding: ItemFacultyBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacultyViewHolder {
        val binding = ItemFacultyBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FacultyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FacultyViewHolder, position: Int) {
        val faculty = facultyList[position]
        holder.binding.tvFacultyName.text = faculty.name
        holder.binding.tvDesignation.text = faculty.designation
        holder.binding.tvQualification.text = faculty.qualification

        if (faculty.imagePath.isNotEmpty()) {
            val context = holder.itemView.context
            // Try to see if it's a drawable resource first
            val imageResId = context.resources.getIdentifier(faculty.imagePath, "drawable", context.packageName)
            
            if (imageResId != 0) {
                // It's a local drawable
                Glide.with(context)
                    .load(imageResId)
                    .circleCrop()
                    .into(holder.binding.imgFaculty)
            } else {
                // It might be a URL or Firebase path (handled via Storage shift later)
                // For now, just load as string if it looks like a URL
                Glide.with(context)
                    .load(faculty.imagePath)
                    .circleCrop()
                    .placeholder(android.R.drawable.ic_menu_myplaces)
                    .into(holder.binding.imgFaculty)
            }
        } else {
            // Default icon
            holder.binding.imgFaculty.setImageResource(android.R.drawable.ic_menu_myplaces)
        }
    }

    override fun getItemCount() = facultyList.size
}
