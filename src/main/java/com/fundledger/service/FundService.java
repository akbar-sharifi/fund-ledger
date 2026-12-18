package com.fundledger.service;

import com.fundledger.dto.FundRequest;
import com.fundledger.dto.FundResponse;
import com.fundledger.model.Client;
import com.fundledger.model.Fund;
import com.fundledger.repository.FundRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class FundService {

    private final FundRepository fundRepository;
    private final ClientService clientService;

    public FundService(FundRepository fundRepository,
                       ClientService clientService) {
        this.fundRepository = fundRepository;
        this.clientService = clientService;
    }

    @Transactional
    public FundResponse create(Long clientId, FundRequest request) {
        Client client = clientService.findClient(clientId);
        Fund fund = new Fund(request.name(), client);
        return toResponse(fundRepository.save(fund));
    }

    public FundResponse getById(Long clientId, Long fundId) {
        return toResponse(findFund(clientId, fundId));
    }

    public List<FundResponse> getAll(Long clientId) {
        clientService.findClient(clientId);

        return fundRepository.findByClientId(clientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public FundResponse update(Long clientId, Long fundId,
                               FundRequest request) {
        Fund fund = findFund(clientId, fundId);
        fund.setName(request.name());
        return toResponse(fund);
    }

    @Transactional
    public void delete(Long clientId, Long fundId) {
        Fund fund = findFund(clientId, fundId);
        fundRepository.delete(fund);
    }

    public Fund findFund(Long clientId, Long fundId) {
        return fundRepository.findByIdAndClientId(fundId, clientId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Fund not found with id: " + fundId));
    }

    private FundResponse toResponse(Fund fund) {
        return new FundResponse(
                fund.getId(),
                fund.getName(),
                fund.getClient().getId()
        );
    }
}