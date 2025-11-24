package com.example.a20251118_bai3_android

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AppAdapter(private val appList: List<AppModel>) : RecyclerView.Adapter<AppAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgIcon: ImageView = itemView.findViewById(R.id.imgAppIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvAppName)
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)

        fun bind(app: AppModel) {
            tvName.text = app.name
            tvCategory.text = app.category
            tvRating.text = app.rating
            // Trong thực tế bạn sẽ dùng Glide/Picasso để load ảnh
            imgIcon.setImageResource(app.imageRes)

            // Set màu nền ngẫu nhiên cho icon để nhìn cho đỡ chán
            imgIcon.setBackgroundColor(android.graphics.Color.rgb((100..255).random(), (100..255).random(), (100..255).random()))
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_app, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(appList[position])
    }

    override fun getItemCount(): Int = appList.size
}