package com.plcoding.bookpedia.book.domain

data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val description: String?,
    val imageUrl: String,
    val languages: List<String>,
    val publishYear:String?,
    val averageRating: Double?,
    val ratingsCount: Int?,
    val numPages:Int?,
    val numEditions:Int
)
