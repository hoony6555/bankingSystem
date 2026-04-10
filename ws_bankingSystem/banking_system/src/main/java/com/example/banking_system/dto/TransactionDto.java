package com.example.banking_system.dto;

import lombok.Data;

@Data
public class TransactionDto {

	private String id;
	private String sender_account;
	private String receiver_account;
	private String amount;
	private String type;
	private String createAt;
}
