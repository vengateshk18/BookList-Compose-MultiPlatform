package com.plcoding.bookpedia.book.presentation.book_list

import com.plcoding.bookpedia.book.domain.Book
import com.plcoding.bookpedia.core.presentation.UiText

data class BookListState(
    val searchQuery: String = "Kotlin",
    val searchResults: List<Book> = books,
    val favoriteBooks:List<Book> = emptyList(),
    val isLoading:Boolean=false,
    val selectedTabIndex:Int=0,
    val errorMessage: UiText ?=null
)

val books=(1 ..100).map{
    Book(id = it.toString(),
        title = "Sample ${it}",
        authors = listOf("a","b"),
        description = "sample desc $it",
        imageUrl = "dd",
        languages = listOf("tamil","english"),
        publishYear = "2025",
        numPages = 25,
        averageRating = 0.5,
        ratingsCount = 5,
        numEditions = 2)
}
