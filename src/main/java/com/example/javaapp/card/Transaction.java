package com.example.javaapp.card;

import java.math.BigDecimal;
import java.time.Instant;

public record Transaction(String id, String accountId, TransactionType type, TransactionStatus status,
		BigDecimal amount, String merchant, Category category, Instant createdAt) {
}
