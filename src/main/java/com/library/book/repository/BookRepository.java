package com.library.book.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.library.book.entity.BookEntity;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

}
