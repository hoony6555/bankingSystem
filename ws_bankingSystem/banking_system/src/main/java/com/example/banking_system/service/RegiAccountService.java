package com.example.banking_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.banking_system.dto.MemberDto;
import com.example.banking_system.entity.AccountEntity;
import com.example.banking_system.entity.MemberEntity;
import com.example.banking_system.repository.IAccountRepository;

@Service
public class RegiAccountService {
	
	@Autowired
	private IAccountRepository aRepository;

	public void regiAcoount(MemberEntity mEntity, Long id) {
		
		AccountEntity aEntity = new AccountEntity();
		
		aEntity.setId(id);
		aEntity.setBalance(0);
	}
}
	