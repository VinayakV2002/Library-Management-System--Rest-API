package com.library.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.entity.BookEntity;
import com.library.entity.MemberEntity;
import com.library.service.BookService;
import com.library.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController 
{

	@Autowired
	private MemberService memberService;
	
	@Autowired
	private BookService bookService;
	
	@PostMapping()
	public MemberEntity addMember(@RequestBody MemberEntity member)
	{
		return memberService.saveMember(member);//calling methods in bookService interface
	}
	
	@GetMapping()
	public List<MemberEntity> getAllMembers()
	{
		return memberService.getAllMembers();//calling methods in bookService interface
	}
	
	@GetMapping("/{id}")
	public MemberEntity getMemberById(@PathVariable String id)
	{
		return memberService.getMemberById(id);//calling methods in bookService interface
	}
	
	@PutMapping("/{id}")
	public MemberEntity updateMember(@PathVariable String id, @RequestBody MemberEntity member)
	{
		return memberService.updateMember(id, member);
	}
	
	@DeleteMapping("/{id}")
	public String deleteMember(@PathVariable String id)
	{
		memberService.deleteMember(id);
		return "Member Deleted Successfully";
	}
	
	@GetMapping("/{id}/books")
	public List<BookEntity> getBorrowedBooks(@PathVariable String id)
	{
		return bookService.getBooksBorrowedByMember(id);
	}
	
	
	
}
