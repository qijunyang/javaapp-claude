# Card Transactions Service (interview practice)

A small REST API for credit card accounts. Data is kept in memory and resets on restart.

## Endpoints

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/accounts/{id}` | Account details and balance |
| POST | `/api/accounts/{id}/transactions` | Submit a purchase or refund |
| GET | `/api/accounts/{id}/transactions?page=1&size=20` | Transaction history |
| GET | `/api/accounts/{id}/statements/{yyyy-MM}` | Monthly statement |

Demo accounts: `acc-1001` (limit $1,000), `acc-1002` (limit $5,000), `acc-1003` (frozen).

Example body:

```json
{"type": "PURCHASE", "amount": 25.50, "merchant": "Cafe", "category": "DINING"}
```

## Business rules

- The balance is the amount owed. It may reach the credit limit but never exceed it.
- Every transaction on a frozen account is declined.
- Declined transactions are recorded but do not change the balance.
- History is sorted newest first. Pages start at 1.
- Statements cover one calendar month in UTC and include approved transactions only.
- Points are amount x rate, rounded down per transaction: dining 3, travel 2, other 1.
- Refunds take back the points for the refunded amount.
