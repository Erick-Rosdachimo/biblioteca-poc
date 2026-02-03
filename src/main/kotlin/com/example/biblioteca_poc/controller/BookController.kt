package com.example.biblioteca_poc.controller

import com.example.biblioteca_poc.book.toBookResponse
import com.example.biblioteca_poc.dto.BookRequest
import com.example.biblioteca_poc.dto.BookResponse
import com.example.biblioteca_poc.dto.BookUpdateRequest
import com.example.biblioteca_poc.dto.toEntity
import com.example.biblioteca_poc.service.BookService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/books")
class BookController(
    private val bookService: BookService
) {
    init {
        println(">>> BookController carregado <<<")
    }

    @GetMapping
    fun findAll(): List<BookResponse> {
        return bookService.findAll().map { it.toBookResponse() }
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): BookResponse? {
        return bookService.findById(id)?.toBookResponse()
    }

    @PostMapping
    fun createBook(@RequestBody request: BookRequest): BookResponse {
        return bookService.save(request.toEntity()).toBookResponse()
    }

    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Long) {
        bookService.delete(id)
    }

    @PutMapping("/{id}")
    fun updateBook(@PathVariable id: Long, @RequestBody request: BookUpdateRequest): BookResponse {
        return bookService.update(id, request).toBookResponse()
    }

}