package com.example.a20251118_bai3_android

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SectionAdapter(private val sectionList: List<SectionModel>) : RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    inner class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvSectionTitle)
        val rvInner: RecyclerView = itemView.findViewById(R.id.rvInnerApps)

        fun bind(section: SectionModel) {
            tvTitle.text = section.title

            // Cấu hình RecyclerView con (NẰM NGANG)
            val appAdapter = AppAdapter(section.apps)
            rvInner.layoutManager = LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
            rvInner.adapter = appAdapter
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        holder.bind(sectionList[position])
    }

    override fun getItemCount(): Int = sectionList.size
}