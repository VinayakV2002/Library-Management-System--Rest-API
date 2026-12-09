package com.library.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "members")
public class MemberEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long mid;
	
	//Member name required
	@NotBlank(message="Member name is Required!")
    private String mname;
	
	//Email should be Valid
	@Email(message="Enter a Valid Email!")
	@NotBlank(message="Email is Required!")
    private String email;
    
    @JsonIgnore
    @OneToMany(mappedBy="borrowedBy")
    private List<BookEntity> borrowedBooks;
    
    public MemberEntity() {
    }
    
    //Getters and Setters
    public Long getMid() {
        return mid;
    }

    public void setMid(Long mid) {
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
