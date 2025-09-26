package com.dreamkasper.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dreamkasper.library.dto.http.book.BookCreateRequestDto;
import com.dreamkasper.library.dto.http.book.BookCreateResponseDto;
import com.dreamkasper.library.dto.http.book.BookGetAllResponseDto;
import com.dreamkasper.library.dto.http.book.BookGetByIdResponseDto;
import com.dreamkasper.library.entity.book.Book;
import com.dreamkasper.library.service.book.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookControllers {
    private final BookService bookService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<BookGetAllResponseDto> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(new BookGetAllResponseDto("Books fetched successfully", books));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<BookGetByIdResponseDto> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(new BookGetByIdResponseDto("Book fetched successfully", book));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookCreateResponseDto> createBook(@Valid @RequestBody BookCreateRequestDto bookDto) {
        Book createdBook = bookService.createBook(bookDto);
        return ResponseEntity.ok(new BookCreateResponseDto("Book created successfully", createdBook));
    }
}
