package com.example.a20251118_bai3_android

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMain = findViewById<RecyclerView>(R.id.rvMain)

        // Tạo dữ liệu giả (Dummy Data)
        val sections = createDummyData()

        // Setup RecyclerView Cha (Vertical)
        val sectionAdapter = SectionAdapter(sections)
        rvMain.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        rvMain.adapter = sectionAdapter
    }

    private fun createDummyData(): List<SectionModel> {
        val sections = mutableListOf<SectionModel>()

        // Nhóm 1
        val apps1 = listOf(
            AppModel("Mech Assemble", "Action", "4.8", android.R.drawable.ic_menu_camera),
            AppModel("MU: Hong Hoa Dao", "Role Playing", "4.8", android.R.drawable.ic_menu_compass),
            AppModel("War Inc: Rising", "Strategy", "4.9", android.R.drawable.ic_menu_mapmode),
            AppModel("Genshin Impact", "Adventure", "4.7", android.R.drawable.ic_menu_gallery)
        )
        sections.add(SectionModel("Suggested for you", apps1))

        // Nhóm 2
        val apps2 = listOf(
            AppModel("Suno - AI Music", "Music", "4.5", android.R.drawable.ic_media_play),
            AppModel("Claude by AI", "Productivity", "4.6", android.R.drawable.ic_menu_edit),
            AppModel("DramaBox", "Entertainment", "4.2", android.R.drawable.ic_menu_slideshow),
            AppModel("Duolingo", "Education", "4.9", android.R.drawable.ic_menu_my_calendar)
        )
        sections.add(SectionModel("Recommended for you", apps2))

        // Nhóm 3
        val apps3 = listOf(
            AppModel("Facebook", "Social", "4.0", android.R.drawable.ic_menu_share),
            AppModel("Instagram", "Social", "4.5", android.R.drawable.ic_menu_camera),
            AppModel("Tiktok", "Video", "4.8", android.R.drawable.ic_menu_upload),
            AppModel("Zalo", "Communication", "4.5", android.R.drawable.ic_menu_call)
        )
        sections.add(SectionModel("Top Charts", apps3))

        // Thêm nhiều nhóm nữa nếu thích
        sections.add(SectionModel("New & Updated", apps1))

        return sections
    }
}