package com.tap.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tap.Entity.Book;
import com.tap.services.BookServices;

@RestController
public class BookController {
	@Autowired
	BookServices bs;

	@GetMapping("getAllBooks")
	public List<Book> getAllBooks() {
		return bs.getAllBooks();	 
	}

	@GetMapping("getOneBook/{id}")
	public Book getOneBook(@PathVariable("id") int bid) {
		return bs.getOneBook(bid);
	}
	
	@PostMapping("insertBook")
	public String insertBook(@RequestBody Book b) {
		return bs.insertBook(b);		
	}
	
	@PutMapping("updateBook/{id}")
	public String updateBook(@PathVariable("id") int bid , @RequestBody Book b) {
		return bs.updateBook(bid,b);
	}
 	
	@DeleteMapping("deleteBook/{id}")
	public String deleteBook(@PathVariable("id") int bid) {
		return bs.deleteBook(bid);
	}
	

}
