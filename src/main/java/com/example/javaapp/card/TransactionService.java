package com.example.javaapp.card;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

	private final AccountRepository accounts;

	private final TransactionRepository transactions;

	private final Clock clock;

	public TransactionService(AccountRepository accounts, TransactionRepository transactions, Clock clock) {
		this.accounts = accounts;
		this.transactions = transactions;
		this.clock = clock;
	}

	public Transaction process(String accountId, TransactionRequest request) {
		Account account = getAccount(accountId);
		TransactionStatus status = decide(account, request);

		if (status == TransactionStatus.APPROVED) {
			BigDecimal change = request.type() == TransactionType.REFUND ? request.amount().negate()
					: request.amount();
			account.setBalance(account.getBalance().add(change));
			accounts.save(account);
		}

		Transaction transaction = new Transaction(UUID.randomUUID().toString(), accountId, request.type(), status,
				request.amount(), request.merchant(), request.category(), clock.instant());
		transactions.save(transaction);
		return transaction;
	}

	public List<Transaction> history(String accountId, int page, int size) {
		getAccount(accountId);
		return transactions.findByAccountId(accountId)
			.stream()
			.sorted(Comparator.comparing(Transaction::createdAt).reversed())
			.skip((long) page * size)
			.limit(size)
			.toList();
	}

	public Account getAccount(String accountId) {
		return accounts.findById(accountId).orElseThrow(() -> new AccountNotFoundException(accountId));
	}

	private TransactionStatus decide(Account account, TransactionRequest request) {
		if (account.getStatus() != AccountStatus.ACTIVE) {
			return TransactionStatus.DECLINED;
		}
		if (request.type() == TransactionType.REFUND) {
			return TransactionStatus.APPROVED;
		}
		BigDecimal newBalance = account.getBalance().add(request.amount());
		return newBalance.compareTo(account.getCreditLimit()) < 0 ? TransactionStatus.APPROVED
				: TransactionStatus.DECLINED;
	}

}
