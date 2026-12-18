package com.fundledger.service;

import com.fundledger.dto.FundTransactionRequest;
import com.fundledger.dto.FundTransactionResponse;
import com.fundledger.model.Fund;
import com.fundledger.model.FundTransaction;
import com.fundledger.model.Investor;
import com.fundledger.repository.FundTransactionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class FundTransactionService {

    private final FundTransactionRepository transactionRepository;
    private final FundService fundService;
    private final InvestorService investorService;
    private final ClientService clientService;

    public FundTransactionService(
            FundTransactionRepository transactionRepository,
            FundService fundService,
            InvestorService investorService,
            ClientService clientService) {
        this.transactionRepository = transactionRepository;
        this.fundService = fundService;
        this.investorService = investorService;
        this.clientService = clientService;
    }

    @Transactional
    public FundTransactionResponse create(
            Long clientId, FundTransactionRequest request) {

        validateAmount(request.amount());

        Fund fund = fundService.findFund(clientId, request.fundId());
        Investor investor = investorService.findInvestor(
                clientId, request.investorId());

        FundTransaction transaction = new FundTransaction(
                fund,
                investor,
                request.amount(),
                request.type(),
                request.transactionDate()
        );

        return toResponse(transactionRepository.save(transaction));
    }

    public FundTransactionResponse getById(
            Long clientId, Long transactionId) {

        return toResponse(findTransaction(clientId, transactionId));
    }

    public List<FundTransactionResponse> getAll(Long clientId) {
        clientService.findClient(clientId);

        return transactionRepository.findByFundClientId(clientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public FundTransactionResponse update(
            Long clientId, Long transactionId,
            FundTransactionRequest request) {

        validateAmount(request.amount());

        FundTransaction transaction =
                findTransaction(clientId, transactionId);

        Fund fund = fundService.findFund(clientId, request.fundId());
        Investor investor = investorService.findInvestor(
                clientId, request.investorId());

        transaction.update(
                fund,
                investor,
                request.amount(),
                request.type(),
                request.transactionDate()
        );

        return toResponse(transaction);
    }

    @Transactional
    public void delete(Long clientId, Long transactionId) {
        FundTransaction transaction =
                findTransaction(clientId, transactionId);

        transactionRepository.delete(transaction);
    }

    private FundTransaction findTransaction(
            Long clientId, Long transactionId) {

        return transactionRepository
                .findByIdAndFundClientId(transactionId, clientId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Transaction not found with id: "
                                        + transactionId));
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Transaction amount must be positive");
        }
    }

    private FundTransactionResponse toResponse(
            FundTransaction transaction) {

        return new FundTransactionResponse(
                transaction.getId(),
                transaction.getFund().getId(),
                transaction.getInvestor().getId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getTransactionDate()
        );
    }
}