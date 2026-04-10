package com.example.banking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking_system.entity.MemberEntity;

public interface IMemberRepository extends JpaRepository<MemberEntity, Long>{

}
