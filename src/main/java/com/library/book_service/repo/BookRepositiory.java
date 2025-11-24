package com.library.book_service.repo;

import com.library.book_service.entity.BookEntity;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepositiory extends JpaRepository<BookEntity,Long> {

    BookEntity findByIsbn(String isbn);
}
