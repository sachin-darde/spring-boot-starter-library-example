package com.dreamkasper.library.service.book;

import java.util.List;

import com.dreamkasper.library.dto.http.book.BookCreateRequestDto;
import com.dreamkasper.library.entity.book.Book;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book createBook(BookCreateRequestDto bookDto);
}
