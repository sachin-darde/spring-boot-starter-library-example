package com.dreamkasper.library.dto.http.book;

import java.util.List;

import com.dreamkasper.library.entity.book.Book;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookGetAllResponseDto {
    private String message;
    private List<Book> data;
}
