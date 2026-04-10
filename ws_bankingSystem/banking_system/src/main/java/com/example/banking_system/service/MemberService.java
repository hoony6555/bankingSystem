package com.example.banking_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.banking_system.dto.MemberDto;
import com.example.banking_system.entity.MemberEntity;
import com.example.banking_system.repository.IMemberRepository;

@Service
public class MemberService {
	
	@Autowired
	private RegiAccountService aService;
	
	@Autowired
	private IMemberRepository mRepository;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	public void regist(MemberDto dto) {
		
		MemberEntity mEntity = new MemberEntity();
		
		mEntity.setUsername(dto.getUsername());
		String newPw = bCryptPasswordEncoder.encode(dto.getPassword());
		mEntity.setPassword(newPw);
		
		if(dto.getUsername().toLowerCase().indexOf("admin") > -1) {
			mEntity.setRole("ROLE_ADMIN");
		}else {
			mEntity.setRole("ROLE_MEMBER");
		}
		
		mRepository.save(mEntity);
		
		Long id = mEntity.getId();
		
		aService.regiAcoount(mEntity, id);
		
	}
}
