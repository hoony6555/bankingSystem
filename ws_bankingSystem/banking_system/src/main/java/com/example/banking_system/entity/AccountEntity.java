package com.example.banking_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="account")
@Data
public class AccountEntity {

	@Id
	private Long id;

	@Column(unique = true, length = 11, nullable = false)
	private String accountNumber;

	private int balance;

	@ManyToOne
	@JoinColumn(name = "member_id", insertable = false)
	private MemberEntity member;
	
}
