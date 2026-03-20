package com.tap.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tap.Entity.Book;

@Repository
public interface BookRepository extends CrudRepository<Book, Integer>{

public Book findById(int id);
	
	

}
