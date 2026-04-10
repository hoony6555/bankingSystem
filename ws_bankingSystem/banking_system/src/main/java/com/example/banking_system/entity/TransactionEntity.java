package com.example.banking_system.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="transaction")
@Data

public class TransactionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private int amount;
	
	private String type;
	
	@CreationTimestamp
	private LocalDateTime createAt;

	@ManyToOne
	@JoinColumn(name = "sender_account")
	private AccountEntity sender;

	@ManyToOne
	@JoinColumn(name = "receiver_account")
	private AccountEntity receiver;
}
