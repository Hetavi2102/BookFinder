package com.example.bookfinder

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.bookfinder.databinding.ItemBookBinding

class BookAdapter(private val books: List<Book>) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    class BookViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.binding.tvTitle.text = book.title
        holder.binding.tvAuthor.text = holder.itemView.context.getString(R.string.author_label, book.author)
        holder.binding.ivCover.setImageResource(book.coverResId)
        
        holder.itemView.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Clicked: ${book.title}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount() = books.size
}
