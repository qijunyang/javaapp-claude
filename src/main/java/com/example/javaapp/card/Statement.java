package com.example.javaapp.card;

import java.math.BigDecimal;
import java.time.YearMonth;

public record Statement(String accountId, YearMonth month, BigDecimal totalPurchases, BigDecimal totalRefunds,
		long rewardPoints) {
}
