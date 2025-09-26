package com.dreamkasper.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamkasper.library.entity.book.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}
