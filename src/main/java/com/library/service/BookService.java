package com.library.service;

import java.util.List;

import com.library.entity.BookEntity;

public interface BookService {

	BookEntity saveBook(BookEntity book);

    List<BookEntity> getAllBooks();

    BookEntity getbookById(Long bid);

    BookEntity updateBook(Long bid, BookEntity book);

    String deleteBook(Long bid);
    
    String borrowBook(Long bookId, Long memberId);
    
    String returnBook(Long bookId);
    
    List<BookEntity> getBooksBorrowedByMember(Long memberId);
}
