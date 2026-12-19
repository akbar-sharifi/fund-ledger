package com.fundledger.controller;

import com.fundledger.dto.FundRequest;
import com.fundledger.dto.FundResponse;
import com.fundledger.service.FundService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients/{clientId}/funds")
public class FundController {

    private final FundService fundService;

    public FundController(FundService fundService) {
        this.fundService = fundService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FundResponse create(
            @PathVariable Long clientId,
            @Valid @RequestBody FundRequest request) {
        return fundService.create(clientId, request);
    }

    @GetMapping
    public List<FundResponse> getAll(@PathVariable Long clientId) {
        return fundService.getAll(clientId);
    }

    @GetMapping("/{fundId}")
    public FundResponse getById(
            @PathVariable Long clientId,
            @PathVariable Long fundId) {
        return fundService.getById(clientId, fundId);
    }

    @PutMapping("/{fundId}")
    public FundResponse update(
            @PathVariable Long clientId,
            @PathVariable Long fundId,
            @Valid @RequestBody FundRequest request) {
        return fundService.update(clientId, fundId, request);
    }

    @DeleteMapping("/{fundId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long clientId,
            @PathVariable Long fundId) {
        fundService.delete(clientId, fundId);
    }
}