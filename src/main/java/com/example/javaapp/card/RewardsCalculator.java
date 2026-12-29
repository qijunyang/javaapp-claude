package com.example.javaapp.card;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class RewardsCalculator {

	public long pointsFor(BigDecimal amount, Category category) {
		return amount.longValue() * rateFor(category);
	}

	private int rateFor(Category category) {
		return switch (category) {
			case DINING -> 3;
			case TRAVEL -> 2;
			case OTHER -> 1;
		};
	}

}
