
package com.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.entity.BookEntity;
import com.library.repository.BookRepo;

import com.library.repository.MemberRepo;
import com.library.entity.MemberEntity;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepo bookRepo;
    
    @Autowired
    private MemberRepo memberRepo;

    @Override
    public BookEntity saveBook(BookEntity book) {
        return bookRepo.save(book);
    }

    @Override
    public List<BookEntity> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public BookEntity getbookById(String bid) {
        return bookRepo.findById(bid).orElse(null);
    }

    @Override
    public BookEntity updateBook(String bid, BookEntity book) {

    	BookEntity existingBook = bookRepo.findById(bid).orElse(null);

        if (existingBook != null) {
        	existingBook.setBtitle(book.getBtitle());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setIsbn(book.getIsbn());
            existingBook.setAvailable(book.isAvailable());


            return bookRepo.save(existingBook);
        }

        return null;
    }

    @Override
    public String deleteBook(String bid) {
    	
    	//Find the book by Id
        BookEntity book=bookRepo.findById(bid).orElse(null);
        
        //If the book does not exist, return 
        if(book==null)
        {
        	return "Book not Found";
        }
        
        /* 
         * if book is borrowed(available=false):
         * deletion not allowed
         */
        if(!book.isAvailable())
        {
        	return "Cannot Delete book because it is currently borrowed!";
        }
        
        //Delete book
        bookRepo.deleteById(bid);
        return "Book Deleted Successfully!";
        
    }
    
    @Override
    public String borrowBook(String bookId, String memberId)
    {
    	BookEntity book=bookRepo.findById(bookId).orElse(null);
    	
    	MemberEntity member=memberRepo.findById(memberId).orElse(null);
    	
    	if(book==null || member==null)
    	{
    		return "Book Not Found! Please Enter Valid Book Id!";
    	}
    	
    	if(!book.isAvailable())
    	{
    		return "Sorry, Book Already Borrowed!";
    	}
    	
    	book.setAvailable(false);
    	book.setBorrowedBy(member);
    	
    	bookRepo.save(book);
    	return "Book Borrowed Successfully!"+
    			"\n"+book.getBid()+
    			"\n"+book.getBtitle()+
    			"\n"+book.getAuthor()+
    			"\n"+book.getIsbn();
    
    }
    
    
    @Override
    public String returnBook(String bookId)
    {
    	BookEntity book=bookRepo.findById(bookId).orElse(null);
    	
    	if(book==null)
    	{
    		return null;
    	}
    	
    	book.setAvailable(true);
    	book.setBorrowedBy(null);
    	
    	bookRepo.save(book);
    	return "Book Returned Successfully!";
    }
    
    
    @Override
    public List<BookEntity> getBooksBorrowedByMember(String memberId)
    {
    	MemberEntity member=memberRepo.findById(memberId).orElse(null);
    	
    	if(member==null)
    	{
    		return null;
    	}
    	
    	return bookRepo.findByBorrowedByMid(memberId);
    }
}

