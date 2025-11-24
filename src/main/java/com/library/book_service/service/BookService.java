package com.library.book_service.service;

import com.library.book_service.dto.BookRequestDTO;
import com.library.book_service.dto.BookResponseDTO;
import com.library.book_service.dto.BookUpdateDTO;
import com.library.book_service.entity.BookEntity;
import com.library.book_service.repo.BookRepositiory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookService {
    @Autowired
    BookRepositiory bookRepositiory;


    public BookRequestDTO create(BookRequestDTO bookRequestDTO) {
        BookEntity isBookPresent = bookRepositiory.findByIsbn(bookRequestDTO.getIsbn());
        if(isBookPresent!=null){
            return null ;
        }

        // converting dto to entity before saving
        BookEntity bookEntity = new BookEntity();
        bookEntity.setName(bookRequestDTO.getName());
        bookEntity.setAuthor(bookRequestDTO.getAuthor());
        bookEntity.setIsbn(bookRequestDTO.getIsbn());
        bookEntity.setTotalCopies(bookRequestDTO.getTotalCopies());
        bookEntity.setAvailableCopies(bookRequestDTO.getTotalCopies());
//        bookEntity.setCreatedAt(LocalDateTime.now());

        bookRepositiory.save(bookEntity);
        return bookRequestDTO;
    }


    public BookUpdateDTO update(Long id, BookUpdateDTO dto) {
        BookEntity bookEntity = bookRepositiory.findById(id).orElse(null);

        if (bookEntity == null) {
            return null;
        }

        // Update allowed fields
        if (dto.getName() != null)
            bookEntity.setName(dto.getName());

        if (dto.getAuthor() != null)
            bookEntity.setAuthor(dto.getAuthor());

        if (dto.getIsbn() != null)
            bookEntity.setIsbn(dto.getIsbn());

        // Handle totalCopies update
        if (dto.getTotalCopies() != null) {
            int diff = dto.getTotalCopies() - bookEntity.getTotalCopies();

            bookEntity.setTotalCopies(dto.getTotalCopies());
            bookEntity.setAvailableCopies(bookEntity.getAvailableCopies() + diff);
        }

        // Save updated entity
        bookRepositiory.save(bookEntity);

        return dto;
    }

    public BookResponseDTO getBookById(Long id) {
        BookEntity book = bookRepositiory.findById(id).orElse(null);

        if(book == null) return  null;

        BookResponseDTO dto = new BookResponseDTO();
        dto.setName(book.getName());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setAvailableCopies(book.getAvailableCopies());

        return dto;
    }
}
