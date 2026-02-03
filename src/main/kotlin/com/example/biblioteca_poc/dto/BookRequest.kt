package com.example.biblioteca_poc.dto

import com.example.biblioteca_poc.book.Book
import jakarta.persistence.Column
import jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyle

data class BookRequest(val title: String,
                       val author: String,
                       val isbn: String,
                       val publishedYear: Int?)

fun BookRequest.toEntity(): Book {
    return Book(
        title = title,
        author = author,
        isbn = isbn,
        publishedYear = publishedYear
    )
}
