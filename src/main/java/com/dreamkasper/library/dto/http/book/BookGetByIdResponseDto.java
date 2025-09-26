package com.dreamkasper.library.dto.http.book;

import com.dreamkasper.library.entity.book.Book;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookGetByIdResponseDto {
    private String message;
    private Book data;
}
