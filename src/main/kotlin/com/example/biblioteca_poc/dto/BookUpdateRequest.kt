package com.example.biblioteca_poc.dto

data class BookUpdateRequest(val title: String,
                             val author: String,
                             val publishedYear: Int?)
