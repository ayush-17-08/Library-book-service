package com.library.book_service.dto;

import lombok.Data;

@Data
public class BookRequestDTO {
        private String name;
        private String author;
        private String isbn;
        private Integer totalCopies;
}
