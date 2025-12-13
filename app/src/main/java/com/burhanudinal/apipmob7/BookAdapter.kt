package com.burhanudinal.apipmob7.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.burhanudinal.apipmob7.databinding.ItemBookBinding
import com.burhanudinal.apipmob7.model.Book

class BookAdapter(
    private val books: List<Book>,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.binding.apply {
            tvTitle.text = book.title
            tvDate.text = book.releaseDate

            Glide.with(root.context)
                .load(book.cover)
                .into(ivBookCover)

            root.setOnClickListener {
                onItemClick(book)
            }
        }
    }

    override fun getItemCount() = books.size
}