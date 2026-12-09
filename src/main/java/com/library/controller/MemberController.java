package com.library.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.library.entity.BookEntity;
import com.library.entity.MemberEntity;
import com.library.service.BookService;
import com.library.service.MemberService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/members")
public class MemberController 
{

	@Autowired
	private MemberService memberService;
	
	@Autowired
	private BookService bookService;
	
	@PostMapping()
	public ResponseEntity<?> addMember(@Valid @RequestBody MemberEntity member)
	{
		//Try to save member
		MemberEntity savedMember=memberService.saveMember(member);
		
		//Duplicate email found case
		if(savedMember==null)
		{
			return ResponseEntity
					.badRequest()
					.body("Email already exists!");
		}
		
		//Saving Member Successfully
		return ResponseEntity.ok(savedMember);
	}

	@GetMapping()
	public List<MemberEntity> getAllMembers()
	{
		return memberService.getAllMembers();//calling methods in bookService interface
	}
	
	@GetMapping("/{id}")
	public MemberEntity getMemberById(@PathVariable Long id)
	{
		return memberService.getMemberById(id);//calling methods in bookService interface
	}
	
	@PutMapping("/{id}")
	public MemberEntity updateMember(@Valid @PathVariable Long id, @RequestBody MemberEntity member)
	{
		return memberService.updateMember(id, member);
	}
	
	@DeleteMapping("/{id}")
	public String deleteMember(@PathVariable Long id)
	{
		memberService.deleteMember(id);
		return "Member Deleted Successfully";
	}
	
	@GetMapping("/{id}/books")
	public List<BookEntity> getBorrowedBooks(@PathVariable Long id)
	{
		return bookService.getBooksBorrowedByMember(id);
	}
	
	
	
}
