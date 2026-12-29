package com.example.javaapp.card;

import java.math.BigDecimal;
import java.time.Clock;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CardConfig {

	@Bean
	Clock clock() {
		return Clock.systemUTC();
	}

	@Bean
	CommandLineRunner demoAccounts(AccountRepository accounts) {
		return args -> {
			accounts.save(new Account("acc-1001", "Alex Rivera", new BigDecimal("1000.00"), BigDecimal.ZERO,
					AccountStatus.ACTIVE));
			accounts.save(new Account("acc-1002", "Sam Lee", new BigDecimal("5000.00"), BigDecimal.ZERO,
					AccountStatus.ACTIVE));
			accounts.save(new Account("acc-1003", "Jordan Kim", new BigDecimal("2000.00"), BigDecimal.ZERO,
					AccountStatus.FROZEN));
		};
	}

}
