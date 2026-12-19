package com.fundledger.controller;

import com.fundledger.dto.InvestorRequest;
import com.fundledger.dto.InvestorResponse;
import com.fundledger.service.InvestorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients/{clientId}/investors")
public class InvestorController {

    private final InvestorService investorService;

    public InvestorController(InvestorService investorService) {
        this.investorService = investorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvestorResponse create(
            @PathVariable Long clientId,
            @Valid @RequestBody InvestorRequest request) {
        return investorService.create(clientId, request);
    }

    @GetMapping
    public List<InvestorResponse> getAll(
            @PathVariable Long clientId) {
        return investorService.getAll(clientId);
    }

    @GetMapping("/{investorId}")
    public InvestorResponse getById(
            @PathVariable Long clientId,
            @PathVariable Long investorId) {
        return investorService.getById(clientId, investorId);
    }

    @PutMapping("/{investorId}")
    public InvestorResponse update(
            @PathVariable Long clientId,
            @PathVariable Long investorId,
            @Valid @RequestBody InvestorRequest request) {
        return investorService.update(clientId, investorId, request);
    }

    @DeleteMapping("/{investorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long clientId,
            @PathVariable Long investorId) {
        investorService.delete(clientId, investorId);
    }
}