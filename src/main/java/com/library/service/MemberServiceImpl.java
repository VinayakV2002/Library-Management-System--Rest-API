package com.library.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.entity.MemberEntity;
import com.library.repository.MemberRepo;


@Service
public class MemberServiceImpl implements MemberService {

	@Autowired
	private MemberRepo memberRepo;
	
	@Override
	public MemberEntity saveMember(MemberEntity member)
	{
		//Check if an email already exists in the Database
		if(memberRepo.existsByEmail(member.getEmail()))
		{
			//Returning null when duplicate email is found
			return null;
		}
		
		//Save member if email is unique
		return memberRepo.save(member);
	}
	
	@Override
	public List<MemberEntity> getAllMembers()
	{
		return memberRepo.findAll();
	}
	
	@Override
	public MemberEntity getMemberById(Long mid)
	{
		return memberRepo.findById(mid).orElse(null);
	}
	
	@Override
	public MemberEntity updateMember(Long mid, MemberEntity member)
	{
		MemberEntity existingMember=memberRepo.findById(mid).orElse(null);
		
		if(existingMember!=null)
		{
			existingMember.setMname(member.getMname());
			existingMember.setEmail(member.getEmail());
			
			return memberRepo.save(existingMember);
		}
		
		else
			return null;

	}
	
	@Override
	public void deleteMember(Long mid)
	{
		memberRepo.deleteById(mid);
	}
	
}


