package com.example.banking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking_system.entity.AccountEntity;

public interface IAccountRepository extends JpaRepository<AccountEntity, Long>{

}
