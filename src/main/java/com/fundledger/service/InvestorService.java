package com.fundledger.service;

import com.fundledger.dto.InvestorRequest;
import com.fundledger.dto.InvestorResponse;
import com.fundledger.model.Client;
import com.fundledger.model.Investor;
import com.fundledger.repository.InvestorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class InvestorService {

    private final InvestorRepository investorRepository;
    private final ClientService clientService;

    public InvestorService(InvestorRepository investorRepository,
                           ClientService clientService) {
        this.investorRepository = investorRepository;
        this.clientService = clientService;
    }

    @Transactional
    public InvestorResponse create(Long clientId,
                                   InvestorRequest request) {
        Client client = clientService.findClient(clientId);
        Investor investor = new Investor(
                request.name(),
                request.email(),
                client
        );

        return toResponse(investorRepository.save(investor));
    }

    public InvestorResponse getById(Long clientId, Long investorId) {
        return toResponse(findInvestor(clientId, investorId));
    }

    public List<InvestorResponse> getAll(Long clientId) {
        clientService.findClient(clientId);

        return investorRepository.findByClientId(clientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public InvestorResponse update(Long clientId, Long investorId,
                                   InvestorRequest request) {
        Investor investor = findInvestor(clientId, investorId);
        investor.setName(request.name());
        investor.setEmail(request.email());

        return toResponse(investor);
    }

    @Transactional
    public void delete(Long clientId, Long investorId) {
        Investor investor = findInvestor(clientId, investorId);
        investorRepository.delete(investor);
    }

    public Investor findInvestor(Long clientId, Long investorId) {
        return investorRepository
                .findByIdAndClientId(investorId, clientId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Investor not found with id: " + investorId));
    }

    private InvestorResponse toResponse(Investor investor) {
        return new InvestorResponse(
                investor.getId(),
                investor.getName(),
                investor.getEmail(),
                investor.getClient().getId()
        );
    }
}