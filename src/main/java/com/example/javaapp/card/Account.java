package com.example.javaapp.card;

import java.math.BigDecimal;

public class Account {

	private final String id;

	private final String holderName;

	private final BigDecimal creditLimit;

	private final AccountStatus status;

	private BigDecimal balance;

	public Account(String id, String holderName, BigDecimal creditLimit, BigDecimal balance, AccountStatus status) {
		this.id = id;
		this.holderName = holderName;
		this.creditLimit = creditLimit;
		this.balance = balance;
		this.status = status;
	}

	public String getId() {
		return id;
	}

	public String getHolderName() {
		return holderName;
	}

	public BigDecimal getCreditLimit() {
		return creditLimit;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public AccountStatus getStatus() {
		return status;
	}

}
