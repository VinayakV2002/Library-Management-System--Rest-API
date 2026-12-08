package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.library.entity.MemberEntity;


@Repository
public interface MemberRepo extends JpaRepository<MemberEntity, String> {

}

