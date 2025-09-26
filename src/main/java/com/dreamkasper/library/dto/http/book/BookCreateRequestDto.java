package com.dreamkasper.library.dto.http.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BookCreateRequestDto {
    @NotBlank(message = "Title cannot be blank")
    private String title;
    @NotBlank(message = "Author cannot be blank")
    private String author;
    @NotBlank(message = "Description cannot be blank")
    private String description;
    private String image;
    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be positive")
    private Double price;
}