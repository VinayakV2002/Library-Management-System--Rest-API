package com.library.service;

import java.util.List;

import com.library.entity.MemberEntity;

public interface MemberService {

	MemberEntity saveMember(MemberEntity member);

    List<MemberEntity> getAllMembers();

    MemberEntity getMemberById(String mid);

    MemberEntity updateMember(String mid, MemberEntity member);

    void deleteMember(String mid);
}






