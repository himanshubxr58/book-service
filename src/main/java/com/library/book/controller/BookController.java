package com.library.book.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.library.book.entity.BookEntity;
import com.library.book.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
	@Autowired
	private BookService service;
	
	@PostMapping
	public BookEntity add(@RequestBody BookEntity book) {
		return service.save(book);
	}
	@GetMapping
	public List <BookEntity> getAll(){
		return service.getAll();
	}
	@GetMapping("/{Id}")
	public BookEntity getById(@PathVariable Long Id) {
		return service.getById(Id);
	}
	@PutMapping("/{Id}")
	public BookEntity update(@PathVariable Long Id ,@RequestBody BookEntity book) {
		return service.update(Id, book);
	}
	@DeleteMapping("/{Id}")
	public String delete(@PathVariable Long Id) {
		service.delete(Id);
		return "Book deleted sucessfully";
	}
	@PutMapping("/return/{Id}")
	public BookEntity returnBook(@PathVariable Long Id) {
		return service.returnBook(Id);
	}
}
