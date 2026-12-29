package com.example.javaapp.card;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StatementService {

	private final TransactionService transactionService;

	private final TransactionRepository transactions;

	private final RewardsCalculator rewards;

	public StatementService(TransactionService transactionService, TransactionRepository transactions,
			RewardsCalculator rewards) {
		this.transactionService = transactionService;
		this.transactions = transactions;
		this.rewards = rewards;
	}

	public Statement statementFor(String accountId, YearMonth month) {
		transactionService.getAccount(accountId);
		Instant start = month.atDay(1).atStartOfDay(ZoneOffset.UTC).toInstant();
		Instant end = month.plusMonths(1).atDay(1).atStartOfDay(ZoneOffset.UTC).toInstant();

		List<Transaction> approved = transactions.findByAccountId(accountId)
			.stream()
			.filter(t -> t.status() == TransactionStatus.APPROVED)
			.filter(t -> t.createdAt().isAfter(start) && t.createdAt().isBefore(end))
			.toList();

		long points = approved.stream().mapToLong(t -> rewards.pointsFor(t.amount(), t.category())).sum();

		return new Statement(accountId, month, total(approved, TransactionType.PURCHASE),
				total(approved, TransactionType.REFUND), points);
	}

	private BigDecimal total(List<Transaction> items, TransactionType type) {
		return items.stream()
			.filter(t -> t.type() == type)
			.map(Transaction::amount)
			.reduce(BigDecimal.ZERO, BigDecimal::add);
	}

}
