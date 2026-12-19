package com.fundledger;

import com.fundledger.dto.*;
import com.fundledger.model.TransactionType;
import com.fundledger.service.*;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class FundLedgerIntegrationTest {

    @Autowired
    private ClientService clientService;

    @Autowired
    private FundService fundService;

    @Autowired
    private InvestorService investorService;

    @Autowired
    private FundTransactionService transactionService;

    @Autowired
    private ReportingService reportingService;

    private Long clientId;
    private Long fundId;
    private Long investorId;

    @BeforeEach
    void setUp() {
        clientId = clientService.create(
                new ClientRequest("Test Client")).id();

        fundId = fundService.create(
                clientId, new FundRequest("Test Fund")).id();

        investorId = investorService.create(
                clientId, new InvestorRequest(
                        "Alice", "alice@example.com")).id();
    }

    @Test
    void shouldCalculateBalance() {
        transactionService.create(clientId,
                transaction("1000.00", TransactionType.CONTRIBUTION));

        transactionService.create(clientId,
                transaction("150.00", TransactionType.MANAGEMENT_FEE));

        BigDecimal balance = reportingService
                .getFundBalance(clientId, fundId).balance();

        assertEquals(0, new BigDecimal("850.00").compareTo(balance));
    }

    @Test
    void shouldReturnZeroBalance() {
        BigDecimal balance = reportingService
                .getFundBalance(clientId, fundId).balance();

        assertEquals(0, BigDecimal.ZERO.compareTo(balance));
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () ->
                transactionService.create(clientId,
                        transaction("-100", TransactionType.CONTRIBUTION)));
    }

    @Test
    void shouldRejectCrossClientTransaction() {
        Long otherClientId = clientService.create(
                new ClientRequest("Other Client")).id();

        Long otherInvestorId = investorService.create(
                otherClientId, new InvestorRequest(
                        "Bob", "bob@example.com")).id();

        FundTransactionRequest request = new FundTransactionRequest(
                fundId,
                otherInvestorId,
                new BigDecimal("100"),
                TransactionType.CONTRIBUTION,
                LocalDate.now()
        );

        assertThrows(EntityNotFoundException.class, () ->
                transactionService.create(clientId, request));
    }

    private FundTransactionRequest transaction(
            String amount, TransactionType type) {
        return new FundTransactionRequest(
                fundId,
                investorId,
                new BigDecimal(amount),
                type,
                LocalDate.now()
        );
    }
}