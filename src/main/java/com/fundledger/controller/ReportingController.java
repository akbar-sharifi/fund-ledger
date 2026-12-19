package com.fundledger.controller;

import com.fundledger.dto.BalanceResponse;
import com.fundledger.service.ReportingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clients/{clientId}")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/balance")
    public BalanceResponse getClientBalance(
            @PathVariable Long clientId) {
        return reportingService.getClientBalance(clientId);
    }

    @GetMapping("/funds/{fundId}/balance")
    public BalanceResponse getFundBalance(
            @PathVariable Long clientId,
            @PathVariable Long fundId) {
        return reportingService.getFundBalance(clientId, fundId);
    }

    @GetMapping("/investors/{investorId}/balance")
    public BalanceResponse getInvestorBalance(
            @PathVariable Long clientId,
            @PathVariable Long investorId) {
        return reportingService.getInvestorBalance(
                clientId, investorId);
    }
}