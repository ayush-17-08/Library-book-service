package com.library.book_service.controller;


import com.library.book_service.dto.BookRequestDTO;
import com.library.book_service.dto.BookResponseDTO;
import com.library.book_service.dto.BookUpdateDTO;
import com.library.book_service.entity.BookEntity;
import com.library.book_service.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping("/healthCheck")
    ResponseEntity<?> healthCheck(){
        return ResponseEntity.status(HttpStatus.OK).body("Live");
    }

    @PostMapping("/createBook")
    ResponseEntity<?> create(@RequestBody BookRequestDTO book){
        BookRequestDTO bookRequestDTO = bookService.create(book);

        if(bookRequestDTO == null){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Entry already created for this book!");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(bookRequestDTO);
    }

    @PutMapping("/update/{id}")
    ResponseEntity<?> update(@PathVariable Long id,@RequestBody BookUpdateDTO bookUpdateDTO){
        BookUpdateDTO bookDTO = bookService.update(id,bookUpdateDTO);

        if(bookDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book is not present in the library!");
        }

        return ResponseEntity.status(HttpStatus.OK).body(bookDTO);
    }
    @GetMapping("/get/{id}")
    ResponseEntity<?> getBookByName(@PathVariable Long id){
        BookResponseDTO dto = bookService.getBookById(id);

        if(dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book is not present in the library!");
        }
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

}
