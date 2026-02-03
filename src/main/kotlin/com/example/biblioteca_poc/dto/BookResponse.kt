package com.example.biblioteca_poc.dto

import com.example.biblioteca_poc.book.Book

data class BookResponse(val id: Long?,
                        val title: String,
                        val author: String,
                        val isbn: String,
                        val publishedYear: Int?)
