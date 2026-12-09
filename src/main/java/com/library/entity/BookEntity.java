package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "books")
public class BookEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long bid;

    //Title cannot be null or Empty
    @NotBlank(message="Book title is required")
    private String btitle;
    private String author;
    private String isbn;
    private boolean available=true;

    @ManyToOne
    @JoinColumn(name="member_id")
    private MemberEntity borrowedBy;
    

    //Constructor
    public BookEntity() {
    }

    //Getters and Setters
    public Long getBid() {
        return bid;
    }

    public void setBid(Long bid) {
        this.bid = bid;
    }

    public String getBtitle() {
        return btitle;
    } 

    public void setBtitle(String btitle) {
        this.btitle = btitle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

	public MemberEntity getBorrowedBy() {
		return borrowedBy;
	}

	public void setBorrowedBy(MemberEntity borrowedBy) {
		this.borrowedBy = borrowedBy;
	}
    
}