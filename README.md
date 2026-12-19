# FundLedger

A Spring Boot REST API for managing clients, funds, investors and transactions. Balance reports show net credits minus debits.

## Run and test

Install JDK 21. From the repository root, start the API with the included Maven wrapper.

```bash
./mvnw spring-boot:run
```

H2 runs in memory and resets on restart. No external database is required.

Run the automated tests independently, with the server running or stopped.

```bash
./mvnw clean test
```

In Windows PowerShell, use `.\mvnw.cmd` in place of `./mvnw`.

## Try the API

In a second Bash or WSL terminal, run these commands against a fresh database. The first client, fund and investor each have ID 1.

```bash
base=http://localhost:8080/api/v1/clients
post() { curl -fsS -H 'Content-Type: application/json' -d "$2" "$base$1" && echo; }

post '' '{"name":"Example Capital"}'
post /1/funds '{"name":"Equity Fund"}'
post /1/investors '{"name":"Alice","email":"alice@example.com"}'
post /1/transactions '{"fundId":1,"investorId":1,"amount":1000.00,"type":"CONTRIBUTION","transactionDate":"2026-01-01"}'
curl -fsS "$base/1/funds/1/balance"
```

Expected fund balance is `{"balance":1000.00}`.

## API reference

All paths are relative to `http://localhost:8080/api/v1`. POST creates, GET lists or retrieves, PUT replaces and DELETE removes.

| Methods | Path |
|---|---|
| GET, POST | `/clients` |
| GET, PUT, DELETE | `/clients/{clientId}` |
| GET, POST | `/clients/{clientId}/funds` |
| GET, PUT, DELETE | `/clients/{clientId}/funds/{fundId}` |
| GET, POST | `/clients/{clientId}/investors` |
| GET, PUT, DELETE | `/clients/{clientId}/investors/{investorId}` |
| GET, POST | `/clients/{clientId}/transactions` |
| GET, PUT, DELETE | `/clients/{clientId}/transactions/{transactionId}` |
| GET | `/clients/{clientId}/balance` |
| GET | `/clients/{clientId}/funds/{fundId}/balance` |
| GET | `/clients/{clientId}/investors/{investorId}/balance` |

## Accounting rules and scope

Amounts use `BigDecimal` in one currency. Submit positive amounts with up to two decimal places. The transaction type determines the sign.

- Credits add to the balance. Use `CONTRIBUTION` or `INTEREST_INCOME`.
- Debits reduce the balance. Use `DISTRIBUTION`, `GENERAL_EXPENSE` or `MANAGEMENT_FEE`.

The fund and investor must belong to the same client. The API calculates balances from recorded transactions on each request. This demo has no authentication or authorization.