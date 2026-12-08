package com.library.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "members")
public class MemberEntity {
	@Id
	private String mid;
    private String mname;
    private String email;
    
    @JsonIgnore
    @OneToMany(mappedBy="borrowedBy")
    private List<BookEntity> borrowedBooks;
    
    public MemberEntity() {
    }
    
    public String getMid() {
        return mid;
    }

    public void setMid(String mid) {
        this.mid = mid;
    }

    public String getMname() {
        return mname;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public List<BookEntity> getBorrowedBooks()
    {
    	return borrowedBooks;
    }
    
    public void setBorrowedBooks(List<BookEntity> borrowedBooks)
    {
    	this.borrowedBooks=borrowedBooks;
    }

    
}
