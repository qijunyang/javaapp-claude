package com.example.javaapp.card;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class RewardsCalculatorTests {

	private final RewardsCalculator rewards = new RewardsCalculator();

	@Test
	void usesCategoryRate() {
		assertThat(rewards.pointsFor(new BigDecimal("10.00"), Category.DINING)).isEqualTo(30);
		assertThat(rewards.pointsFor(new BigDecimal("10.00"), Category.TRAVEL)).isEqualTo(20);
		assertThat(rewards.pointsFor(new BigDecimal("10.00"), Category.OTHER)).isEqualTo(10);
	}

}
