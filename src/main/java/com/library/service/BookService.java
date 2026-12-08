package com.library.service;

import java.util.List;

import com.library.entity.BookEntity;

public interface BookService {

	BookEntity saveBook(BookEntity book);

    List<BookEntity> getAllBooks();

    BookEntity getbookById(String bid);

    BookEntity updateBook(String bid, BookEntity book);

    String deleteBook(String bid);
    
    String borrowBook(String bookId, String memberId);
    
    String returnBook(String bookId);
    
    List<BookEntity> getBooksBorrowedByMember(String memberId);
}
