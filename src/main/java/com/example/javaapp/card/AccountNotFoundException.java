package com.example.javaapp.card;

public class AccountNotFoundException extends RuntimeException {

	public AccountNotFoundException(String accountId) {
		super("Account not found: " + accountId);
	}

}
