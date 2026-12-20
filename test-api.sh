BASE=http://localhost:8080/api/v1

post() {
    echo -e "\nPOST $1"
    curl -sS -X POST "$BASE$1" \
        -H "Content-Type: application/json" \
        -d "$2" \
        -w "\nHTTP Status: %{http_code}\n"
}

get() {
    echo -e "\nGET $1"
    curl -sS "$BASE$1" \
        -w "\nHTTP Status: %{http_code}\n"
}

# ==================== CLIENTS ====================

post /clients '{"name":"BlackRock"}'
post /clients '{"name":"Vanguard"}'

get /clients
get /clients/1
get /clients/2

# ==================== FUNDS ====================

post /clients/1/funds '{"name":"Global Equity Fund"}'
post /clients/1/funds '{"name":"Technology Fund"}'
post /clients/2/funds '{"name":"Growth Fund"}'

get /clients/1/funds
get /clients/1/funds/1
get /clients/1/funds/2
get /clients/2/funds

# ==================== INVESTORS ====================

post /clients/1/investors '{"name":"Alice Smith","email":"alice@example.com"}'
post /clients/1/investors '{"name":"Bob Johnson","email":"bob@example.com"}'
post /clients/2/investors '{"name":"Charlie Brown","email":"charlie@example.com"}'

get /clients/1/investors
get /clients/1/investors/1
get /clients/1/investors/2
get /clients/2/investors

# ==================== INITIAL BALANCE ====================

get /clients/1/balance                 # Expected: 0
get /clients/1/funds/1/balance         # Expected: 0
get /clients/1/investors/1/balance     # Expected: 0

# ==================== TRANSACTIONS ====================

# Alice contributes $10,000
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":10000.00,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-01-01"
}'

# Bob contributes $5,000
post /clients/1/transactions '{
    "fundId":1,
    "investorId":2,
    "amount":5000.00,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-01-02"
}'

# Alice earns $500 interest
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":500.00,
    "type":"INTEREST_INCOME",
    "transactionDate":"2026-02-01"
}'

# Alice pays $100 management fee
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":100.00,
    "type":"MANAGEMENT_FEE",
    "transactionDate":"2026-02-02"
}'

# Bob receives $2,000 distribution
post /clients/1/transactions '{
    "fundId":1,
    "investorId":2,
    "amount":2000.00,
    "type":"DISTRIBUTION",
    "transactionDate":"2026-03-01"
}'

# Bob incurs $50 general expense
post /clients/1/transactions '{
    "fundId":1,
    "investorId":2,
    "amount":50.00,
    "type":"GENERAL_EXPENSE",
    "transactionDate":"2026-03-02"
}'

# Alice contributes $8,000 to another fund
post /clients/1/transactions '{
    "fundId":2,
    "investorId":1,
    "amount":8000.00,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-04-01"
}'

# Charlie contributes $20,000 to Vanguard
post /clients/2/transactions '{
    "fundId":3,
    "investorId":3,
    "amount":20000.00,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-04-01"
}'

# ==================== GET TRANSACTIONS ====================

get /clients/1/transactions
get /clients/1/transactions/1
get /clients/2/transactions
get /clients/2/transactions/8

# ==================== CLIENT BALANCES ====================

get /clients/1/balance                 # Expected: 21350.00
get /clients/2/balance                 # Expected: 20000.00

# ==================== FUND BALANCES ====================

get /clients/1/funds/1/balance         # Expected: 13350.00
get /clients/1/funds/2/balance         # Expected: 8000.00
get /clients/2/funds/3/balance         # Expected: 20000.00

# ==================== INVESTOR BALANCES ====================

get /clients/1/investors/1/balance     # Expected: 18400.00
get /clients/1/investors/2/balance     # Expected: 2950.00
get /clients/2/investors/3/balance     # Expected: 20000.00

# ==================== ERROR HANDLING ====================

# Nonexistent client - 404
get /clients/999

# Nonexistent fund - 404
get /clients/1/funds/999

# Nonexistent investor - 404
get /clients/1/investors/999

# Access another client's fund - 404
get /clients/1/funds/3

# Access another client's investor - 404
get /clients/1/investors/3

# Access another client's transaction - 404
get /clients/1/transactions/8

# Cross-client transaction - 404
post /clients/1/transactions '{
    "fundId":1,
    "investorId":3,
    "amount":1000.00,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-05-01"
}'

# Negative amount - 400
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":-500,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-05-01"
}'

# Zero amount - 400
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":0,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-05-01"
}'

# Invalid transaction type - 400
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":500,
    "type":"INVALID_TYPE",
    "transactionDate":"2026-05-01"
}'

# Invalid decimal precision - 400
post /clients/1/transactions '{
    "fundId":1,
    "investorId":1,
    "amount":100.999,
    "type":"CONTRIBUTION",
    "transactionDate":"2026-05-01"
}'

# Duplicate investor email - 409
post /clients/1/investors '{"name":"Another Alice","email":"alice@example.com"}'

# Invalid email - 400
post /clients/1/investors '{"name":"David","email":"invalid-email"}'

# Empty fund name - 400
post /clients/1/funds '{"name":""}'

# ==================== FINAL VERIFICATION ====================

# Failed transactions should not affect balances
get /clients/1/balance                 # Expected: 21350.00
get /clients/2/balance                 # Expected: 20000.00