package com.library.book_service.dto;

import lombok.Data;

@Data
public class BookUpdateDTO {
    private String name;
    private String author;
    private String isbn;
    private Integer totalCopies;
}

