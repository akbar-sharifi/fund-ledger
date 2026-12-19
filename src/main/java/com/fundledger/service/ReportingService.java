package com.fundledger.service;

import com.fundledger.dto.BalanceResponse;
import com.fundledger.model.FundTransaction;
import com.fundledger.repository.FundTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportingService {

    private final FundTransactionRepository transactionRepository;
    private final ClientService clientService;
    private final FundService fundService;
    private final InvestorService investorService;

    public ReportingService(
            FundTransactionRepository transactionRepository,
            ClientService clientService,
            FundService fundService,
            InvestorService investorService) {
        this.transactionRepository = transactionRepository;
        this.clientService = clientService;
        this.fundService = fundService;
        this.investorService = investorService;
    }

    public BalanceResponse getClientBalance(Long clientId) {
        clientService.findClient(clientId);

        return calculateBalance(
                transactionRepository.findByFundClientId(clientId)
        );
    }

    public BalanceResponse getFundBalance(Long clientId, Long fundId) {
        fundService.findFund(clientId, fundId);

        return calculateBalance(
                transactionRepository.findByFundId(fundId)
        );
    }

    public BalanceResponse getInvestorBalance(
            Long clientId, Long investorId) {

        investorService.findInvestor(clientId, investorId);

        return calculateBalance(
                transactionRepository.findByInvestorId(investorId)
        );
    }

    private BalanceResponse calculateBalance(
            List<FundTransaction> transactions) {

        BigDecimal balance = transactions.stream()
                .map(FundTransaction::getSignedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new BalanceResponse(balance);
    }
}