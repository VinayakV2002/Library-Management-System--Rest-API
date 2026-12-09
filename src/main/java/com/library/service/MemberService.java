package com.library.service;

import java.util.List;

import com.library.entity.MemberEntity;

public interface MemberService {

	MemberEntity saveMember(MemberEntity member);

    List<MemberEntity> getAllMembers();

    MemberEntity getMemberById(Long mid);

    MemberEntity updateMember(Long mid, MemberEntity member);

    void deleteMember(Long mid);
}







