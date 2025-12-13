package com.burhanudinal.apipmob7

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.burhanudinal.apipmob7.adapter.BookAdapter
import com.burhanudinal.apipmob7.databinding.ActivityMainBinding
import com.burhanudinal.apipmob7.network.PotterApiService
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val apiService = PotterApiService.create()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Harry Potter Books"
        supportActionBar?.setBackgroundDrawable(ColorDrawable(Color.parseColor("#4CAF50")))
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        setupRecyclerView()
        fetchBooks()
    }

    private fun setupRecyclerView() {
        binding.rvBooks.layoutManager = LinearLayoutManager(this)
    }

    private fun fetchBooks() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val books = apiService.getBooks()
                val adapter = BookAdapter(books) { selectedBook ->
                    // Pindah ke DetailActivity
                    val intent = Intent(this@MainActivity, DetailActivity::class.java)
                    intent.putExtra("EXTRA_BOOK", selectedBook)
                    startActivity(intent)
                }
                binding.rvBooks.adapter = adapter
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Gagal memuat data: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}