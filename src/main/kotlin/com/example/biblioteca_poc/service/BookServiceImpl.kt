package com.example.biblioteca_poc.service

import com.example.biblioteca_poc.book.Book
import com.example.biblioteca_poc.dto.BookUpdateRequest
import com.example.biblioteca_poc.repository.BookRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service

@Service
class BookServiceImpl(
    private val bookRepository: BookRepository
) : BookService {
    override fun findAll(): List<Book> {
        return bookRepository.findAll()
    }

    override fun findById(id: Int): Book? {
        return bookRepository.findById(id.toLong()).orElse(null)
    }

    override fun save(book: Book): Book {
        return bookRepository.save(book)
    }

    override fun update(id: Long, request: BookUpdateRequest): Book {
        val book = bookRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Book Not Found") }

        val updatedBook = Book(
            id = book.id,
            title = request.title,
            author = request.author,
            isbn = book.isbn,
            publishedYear = request.publishedYear
        )

        return bookRepository.save(updatedBook)
    }

    override fun delete(id: Long) {
        return bookRepository.deleteById(id)
    }
}