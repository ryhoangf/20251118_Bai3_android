package com.example.a20251118_bai3_android

// Model cho từng ứng dụng (Item con)
data class AppModel(
    val name: String,
    val category: String,
    val rating: String,
    val imageRes: Int // ID hình ảnh (R.drawable...)
)

// Model cho từng nhóm tiêu đề (Item cha)
data class SectionModel(
    val title: String,
    val apps: List<AppModel>
)