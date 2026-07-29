package com.alif.warkopiapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.alif.warkopiapp.databinding.ActivityMainBinding
import com.alif.warkopiapp.model.WarkopiModel
import com.alif.warkopiapp.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvCatalog.layoutManager = LinearLayoutManager(this)

        loadData()
    }

    private fun loadData() {

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch(Dispatchers.IO) {

            try {

                val response = RetrofitClient.api.getWarkopiData()

                withContext(Dispatchers.Main) {

                    binding.progressBar.visibility = View.GONE

                    if (response.isSuccessful && response.body() != null) {

                        val list = response.body()!!

                        binding.rvCatalog.adapter =
                            WarkopiAdapter(list) { item ->

                                val intent = Intent(
                                    this@MainActivity,
                                    DetailActivity::class.java
                                )

                                intent.putExtra("title", item.title)
                                intent.putExtra("price", item.price)
                                intent.putExtra("image", item.image)
                                intent.putExtra("description", item.description)
                                intent.putExtra("phone", item.phone)
                                intent.putExtra("instagram", item.instagram)
                                intent.putExtra("youtube_id", item.youtube_id)

                                startActivity(intent)
                            }

                    } else {

                        Toast.makeText(
                            this@MainActivity,
                            "Data gagal dimuat",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                }

            } catch (e: Exception) {

                withContext(Dispatchers.Main) {

                    binding.progressBar.visibility = View.GONE

                    Toast.makeText(
                        this@MainActivity,
                        "Error: ${e.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()

                }

            }

        }

    }
}