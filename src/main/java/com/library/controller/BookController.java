package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.entity.BookEntity;
import com.library.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {
	
	@Autowired 
	private BookService bookService;
	
	@PostMapping
	public BookEntity addBook(@Valid @RequestBody BookEntity book) 
	{
		return bookService.saveBook(book);//calling methods in bookService interface
	}
	
	@GetMapping
	public List<BookEntity> getAllBooks()
	{
		return bookService.getAllBooks(); //calling methods in bookService interface
	}
	
	@GetMapping("/{id}")
	public BookEntity getBookById(@PathVariable Long id)
	{
		return bookService.getbookById(id);
	}
	
	@PutMapping("/{id}")
	public BookEntity updateBook(@PathVariable Long id,
			@Valid @RequestBody BookEntity book)
	{
		return bookService.updateBook(id, book);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBook(@PathVariable Long id)
	{
		return bookService.deleteBook(id);
	}
	
	@PutMapping("/{bookId}/borrow/{memberId}")
	public String borrowBook(
			@PathVariable Long bookId,
			@PathVariable Long memberId)
	{
		return bookService.borrowBook(bookId,memberId);
	}
	
	@PutMapping("/{bookId}/return")
	public String returnBook(@PathVariable Long bookId)
	{
		return bookService.returnBook(bookId);
	}
	
	
}
