package com.example.javaapp.card;

import java.time.YearMonth;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts/{accountId}")
public class CardController {

	private final TransactionService transactionService;

	private final StatementService statementService;

	public CardController(TransactionService transactionService, StatementService statementService) {
		this.transactionService = transactionService;
		this.statementService = statementService;
	}

	@GetMapping
	public Account account(@PathVariable("accountId") String accountId) {
		return transactionService.getAccount(accountId);
	}

	@PostMapping("/transactions")
	@ResponseStatus(HttpStatus.CREATED)
	public Transaction create(@PathVariable("accountId") String accountId, @RequestBody TransactionRequest request) {
		return transactionService.process(accountId, request);
	}

	@GetMapping("/transactions")
	public List<Transaction> history(@PathVariable("accountId") String accountId,
			@RequestParam(name = "page", defaultValue = "1") int page,
			@RequestParam(name = "size", defaultValue = "20") int size) {
		return transactionService.history(accountId, page, size);
	}

	@GetMapping("/statements/{month}")
	public Statement statement(@PathVariable("accountId") String accountId, @PathVariable("month") String month) {
		return statementService.statementFor(accountId, YearMonth.parse(month));
	}

}
