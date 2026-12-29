package com.example.javaapp.card;

import java.math.BigDecimal;

public record TransactionRequest(TransactionType type, BigDecimal amount, String merchant, Category category) {
}
