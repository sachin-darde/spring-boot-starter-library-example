package com.dreamkasper.library.service.book;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dreamkasper.library.dto.http.book.BookCreateRequestDto;
import com.dreamkasper.library.entity.book.Book;
import com.dreamkasper.library.repository.BookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        try {
            List<Book> books = bookRepository.findAll();
            return books;
        } catch (Exception e) {
            return List.of();
        }
    }

    @Override
    public Book getBookById(Long id) {
        try {
            return bookRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Book createBook(BookCreateRequestDto bookDto) {
        try {
            Book book = Book.builder()
                .title(bookDto.getTitle())
                .author(bookDto.getAuthor())
                .description(bookDto.getDescription())
                .image(bookDto.getImage())
                .price(bookDto.getPrice())
                .build();
            return bookRepository.save(book);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create book");
        }
    }

}
