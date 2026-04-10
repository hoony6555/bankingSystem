package com.example.banking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.banking_system.dto.MemberDto;
import com.example.banking_system.service.MemberService;

@Controller
public class MainController {

	@Autowired
	MemberService service;

	@GetMapping("/")
	public String root() {
		System.out.println("root...");

		return "index";
	}

	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println("Go loginForm...");

		return "loginForm";
	}

	@GetMapping("/regiForm")
	public String registForm() {
		System.out.println("Go registForm...");

		return "registForm";
	}

	@PostMapping("/regist")
	public String regist(MemberDto dto) {
		
		service.regist(dto);
		System.out.println("로그인 페이지로..");
		return "loginForm";
	}
	
	@GetMapping("/deposit")
	public String deposit() {
		
		
		return "deposit";
	}
	
	@GetMapping("/member")
	public String member() {
		
		
		return "member";
	}
}
