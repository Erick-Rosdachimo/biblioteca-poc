package com.example.biblioteca_poc.service

import com.example.biblioteca_poc.book.Book
import com.example.biblioteca_poc.dto.BookUpdateRequest

interface BookService {
    fun findAll(): List<Book>
    fun findById(id: Int): Book?
    fun save(book: Book): Book
    fun update(id: Long, request: BookUpdateRequest): Book
    fun delete(id: Long)
}