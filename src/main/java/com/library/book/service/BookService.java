package com.library.book.service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.library.book.entity.BookEntity;
import com.library.book.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repo ;
	
	public BookEntity save(BookEntity book) {
		return repo.save(book);
	}
	
	public List <BookEntity> getAll(){
		return repo.findAll();
	}
	public BookEntity getById(Long Id) {
		return repo.findById(Id).orElseThrow(() -> new RuntimeException("Book not found"));
	}
	public BookEntity update(Long Id, BookEntity book) {
		BookEntity b = getById(Id);
		b.setTitle(book.getTitle());
		b.setAuthor(book.getAuthor());
		b.setCategory(book.getCategory());
		b.setAvailable(book.isAvailable());
				return repo.save(b);
	}
	public void delete(Long Id) {
		 repo.deleteById(Id);
		}
	
	public BookEntity returnBook(Long Id) {
		BookEntity book = repo.findById(Id).orElseThrow(()-> new RuntimeException("Book not found"));
		 book.setAvailable(true);
		return repo.save(book);
	}

}
