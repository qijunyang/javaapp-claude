package com.example.javaapp.card;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.Clock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TransactionServiceTests {

	private final AccountRepository accounts = new AccountRepository();

	private final TransactionService service = new TransactionService(accounts, new TransactionRepository(),
			Clock.systemUTC());

	@BeforeEach
	void setUp() {
		accounts.save(new Account("a1", "Test User", new BigDecimal("500.00"), BigDecimal.ZERO, AccountStatus.ACTIVE));
		accounts.save(new Account("a2", "Frozen User", new BigDecimal("500.00"), BigDecimal.ZERO, AccountStatus.FROZEN));
	}

	@Test
	void approvesPurchaseAndUpdatesBalance() {
		assertThat(service.process("a1", purchase("120.00")).status()).isEqualTo(TransactionStatus.APPROVED);
		assertThat(service.getAccount("a1").getBalance()).isEqualByComparingTo("120.00");
	}

	@Test
	void declinesPurchaseOverLimit() {
		assertThat(service.process("a1", purchase("600.00")).status()).isEqualTo(TransactionStatus.DECLINED);
		assertThat(service.getAccount("a1").getBalance()).isEqualByComparingTo("0.00");
	}

	@Test
	void declinesPurchaseOnFrozenAccount() {
		assertThat(service.process("a2", purchase("10.00")).status()).isEqualTo(TransactionStatus.DECLINED);
	}

	@Test
	void rejectsUnknownAccount() {
		assertThatThrownBy(() -> service.process("nope", purchase("10.00")))
			.isInstanceOf(AccountNotFoundException.class);
	}

	private TransactionRequest purchase(String amount) {
		return new TransactionRequest(TransactionType.PURCHASE, new BigDecimal(amount), "Cafe", Category.DINING);
	}

}
