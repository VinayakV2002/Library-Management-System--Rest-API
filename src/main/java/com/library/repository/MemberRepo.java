package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.library.entity.MemberEntity;


@Repository
public interface MemberRepo extends JpaRepository<MemberEntity, Long> {
	
	//Checks if a member already exists with given email
	boolean existsByEmail(String email);
}


