package com.example.javaapp.card;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

@Repository
public class AccountRepository {

	private final Map<String, Account> accounts = new ConcurrentHashMap<>();

	public Optional<Account> findById(String id) {
		return Optional.ofNullable(accounts.get(id));
	}

	public void save(Account account) {
		accounts.put(account.getId(), account);
	}

}
