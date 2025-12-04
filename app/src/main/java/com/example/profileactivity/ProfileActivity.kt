package com.example.profileactivity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Xử lý nút back
        findViewById<ImageButton>(R.id.back_button).setOnClickListener {
            finish()  // Quay lại màn hình trước
        }

        // Xử lý nút edit (bạn có thể thêm logic chỉnh sửa profile ở đây)
        findViewById<ImageButton>(R.id.edit_button).setOnClickListener {
            // TODO: Mở màn hình chỉnh sửa
        }

        // Nếu muốn set ảnh động từ bộ nhớ hoặc URL, dùng Glide hoặc Picasso
        // Ví dụ: Glide.with(this).load("path/to/your/photo").into(findViewById(R.id.profile_image))
    }
}