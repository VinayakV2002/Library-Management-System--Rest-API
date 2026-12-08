package com.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.library.entity.BookEntity;


@Repository
public interface BookRepo extends JpaRepository<BookEntity, String> {
	
	List<BookEntity> findByBorrowedByMid(String mid);

}

