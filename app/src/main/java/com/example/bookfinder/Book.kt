package com.example.bookfinder

data class Book(
    val title: String,
    val author: String,
    val coverResId: Int // Using Int for dummy drawable resource ID
)

object DummyData {
    fun getBooks(): List<Book> {
        return listOf(
            Book("The Lord of the Rings", "J.R.R. Tolkien", android.R.drawable.ic_menu_gallery),
            Book("1984", "George Orwell", android.R.drawable.ic_menu_gallery),
            Book("Pride and Prejudice", "Jane Austen", android.R.drawable.ic_menu_gallery),
            Book("To Kill a Mockingbird", "Harper Lee", android.R.drawable.ic_menu_gallery),
            Book("The Great Gatsby", "F. Scott Fitzgerald", android.R.drawable.ic_menu_gallery),
            Book("Moby-Dick", "Herman Melville", android.R.drawable.ic_menu_gallery),
            Book("War and Peace", "Leo Tolstoy", android.R.drawable.ic_menu_gallery),
            Book("The Catcher in the Rye", "J.D. Salinger", android.R.drawable.ic_menu_gallery)
        )
    }
}
