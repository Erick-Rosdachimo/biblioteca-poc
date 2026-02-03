package com.example.biblioteca_poc.book

import com.example.biblioteca_poc.dto.BookResponse
import com.example.biblioteca_poc.dto.BookUpdateRequest
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(
    name = "books",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["isbn"])
    ]
)
class Book (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val title: String,

    @Column(nullable = false)
    val author: String,

    @Column(nullable = false, unique = true)
    val isbn: String,

    @Column(name = "published_year")
    val publishedYear: Int?
)

fun Book.toBookResponse(): BookResponse {
    return BookResponse(
        id = id,
        title = title,
        author = author,
        isbn = isbn,
        publishedYear = publishedYear
    )
}

fun Book.toBookUpdateResponse(): BookUpdateRequest {
    return BookUpdateRequest(
        title = title,
        author = author,
        publishedYear = publishedYear
    )
}