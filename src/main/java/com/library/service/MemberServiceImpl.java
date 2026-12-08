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
		return memberRepo.save(member);
	}
	
	@Override
	public List<MemberEntity> getAllMembers()
	{
		return memberRepo.findAll();
	}
	
	@Override
	public MemberEntity getMemberById(String mid)
	{
		return memberRepo.findById(mid).orElse(null);
	}
	
	@Override
	public MemberEntity updateMember(String mid, MemberEntity member)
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
	public void deleteMember(String mid)
	{
		memberRepo.deleteById(mid);
	}
	
}


