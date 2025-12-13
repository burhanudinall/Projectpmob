package com.burhanudinal.apipmob7

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.burhanudinal.apipmob7.databinding.ActivityDetailBinding
import com.burhanudinal.apipmob7.model.Book

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDetail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        binding.toolbarDetail.navigationIcon?.setTint(Color.BLACK)
        // --------------------------


        @Suppress("DEPRECATION")
        val book = intent.getParcelableExtra<Book>("EXTRA_BOOK")

        if (book != null) {

            supportActionBar?.title = "Book Details"

            binding.apply {
                tvDetailTitle.text = book.title
                tvOriginalTitle.text = book.originalTitle
                tvDetailDate.text = book.releaseDate
                tvDescription.text = book.description
                tvPages.text = "Pages: ${book.pages}"

                Glide.with(this@DetailActivity)
                    .load(book.cover)
                    .into(ivDetailCover)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}