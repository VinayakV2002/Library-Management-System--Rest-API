package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.entity.BookEntity;
import com.library.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
	
	@Autowired 
	private BookService bookService;
	
	@PostMapping
	public BookEntity addBook(@RequestBody BookEntity book) 
	{
		return bookService.saveBook(book);//calling methods in bookService interface
	}
	
	@GetMapping
	public List<BookEntity> getAllBooks()
	{
		return bookService.getAllBooks(); //calling methods in bookService interface
	}
	
	@GetMapping("/{id}")
	public BookEntity getBookById(@PathVariable String id)
	{
		return bookService.getbookById(id);
	}
	
	@PutMapping("/{id}")
	public BookEntity updateBook(@PathVariable String id,
			@RequestBody BookEntity book)
	{
		return bookService.updateBook(id, book);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBook(@PathVariable String id)
	{
		return bookService.deleteBook(id);
	}
	
	@PutMapping("/{bookId}/borrow/{memberId}")
	public String borrowBook(
			@PathVariable String bookId,
			@PathVariable String memberId)
	{
		return bookService.borrowBook(bookId,memberId);
	}
	
	@PutMapping("/{bookId}/return")
	public String returnBook(@PathVariable String bookId)
	{
		return bookService.returnBook(bookId);
	}
	
	
}
