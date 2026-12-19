package com.fundledger.controller;

import com.fundledger.dto.FundTransactionRequest;
import com.fundledger.dto.FundTransactionResponse;
import com.fundledger.service.FundTransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients/{clientId}/transactions")
public class FundTransactionController {

    private final FundTransactionService transactionService;

    public FundTransactionController(
            FundTransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FundTransactionResponse create(
            @PathVariable Long clientId,
            @Valid @RequestBody FundTransactionRequest request) {
        return transactionService.create(clientId, request);
    }

    @GetMapping
    public List<FundTransactionResponse> getAll(
            @PathVariable Long clientId) {
        return transactionService.getAll(clientId);
    }

    @GetMapping("/{transactionId}")
    public FundTransactionResponse getById(
            @PathVariable Long clientId,
            @PathVariable Long transactionId) {
        return transactionService.getById(clientId, transactionId);
    }

    @PutMapping("/{transactionId}")
    public FundTransactionResponse update(
            @PathVariable Long clientId,
            @PathVariable Long transactionId,
            @Valid @RequestBody FundTransactionRequest request) {
        return transactionService.update(
                clientId, transactionId, request);
    }

    @DeleteMapping("/{transactionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long clientId,
            @PathVariable Long transactionId) {
        transactionService.delete(clientId, transactionId);
    }
}
