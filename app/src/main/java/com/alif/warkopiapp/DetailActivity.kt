package com.alif.warkopiapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgMenu = findViewById<ImageView>(R.id.imgMenu)
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val tvDeskripsi = findViewById<TextView>(R.id.tvDeskripsi)
        val btnWhatsapp = findViewById<Button>(R.id.btnWhatsapp)
        val btnInstagram = findViewById<Button>(R.id.btnInstagram)
        val youtubePlayerView = findViewById<YouTubePlayerView>(R.id.youtubePlayerView)

        lifecycle.addObserver(youtubePlayerView)

        val title = intent.getStringExtra("title") ?: ""
        val price = intent.getIntExtra("price", 0)
        val image = intent.getStringExtra("image") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val instagram = intent.getStringExtra("instagram") ?: ""

        tvNama.text = title
        tvHarga.text = "Rp $price"
        tvDeskripsi.text = description

        Glide.with(this)
            .load(image)
            .into(imgMenu)

        btnWhatsapp.setOnClickListener {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://wa.me/$phone")
                )
            )
        }

        btnInstagram.setOnClickListener {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(instagram)
                )
            )
        }
    }
}