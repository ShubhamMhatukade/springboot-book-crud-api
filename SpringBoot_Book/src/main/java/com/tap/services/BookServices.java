package com.tap.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tap.Entity.Book;
import com.tap.repository.BookRepository;

@Service
public class BookServices {
	
	@Autowired
	BookRepository br;
	
	public List<Book> getAllBooks() {
		
		 return (List<Book>)br.findAll();
	}

	public Book getOneBook(int bid) {
 		Book b= br.findById(bid);
 		return b;
 				
	}

	public String insertBook(Book b) {
		
		if(br.save(b) != null) {
			return "Book save";
		}
		else
		{
			return "book not save";
		}
	}

	public String updateBook(int bid ,Book b) {
		
		if(br.findById(bid) != null) {
			
			br.save(b);
			return "book Updated";
		}else {
			return "Book not updated";
		}
		
	}

	public String deleteBook(int bid) {
		
		br.deleteById(bid);
		return "Book Deleted successfully";
	}
	
	

	

}
