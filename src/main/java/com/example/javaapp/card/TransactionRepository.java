package com.example.javaapp.card;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Repository;

@Repository
public class TransactionRepository {

	private final List<Transaction> transactions = new CopyOnWriteArrayList<>();

	public void save(Transaction transaction) {
		transactions.add(transaction);
	}

	public List<Transaction> findByAccountId(String accountId) {
		return transactions.stream().filter(t -> t.accountId().equals(accountId)).toList();
	}

}
