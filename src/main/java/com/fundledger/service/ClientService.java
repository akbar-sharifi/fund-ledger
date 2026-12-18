package com.fundledger.service;

import com.fundledger.dto.ClientRequest;
import com.fundledger.dto.ClientResponse;
import com.fundledger.model.Client;
import com.fundledger.repository.ClientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional
    public ClientResponse create(ClientRequest request) {
        Client client = new Client(request.name());
        return toResponse(clientRepository.save(client));
    }

    public ClientResponse getById(Long id) {
        return toResponse(findClient(id));
    }

    public List<ClientResponse> getAll() {
        return clientRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public ClientResponse update(Long id, ClientRequest request) {
        Client client = findClient(id);
        client.setName(request.name());
        return toResponse(client);
    }

    @Transactional
    public void delete(Long id) {
        Client client = findClient(id);
        clientRepository.delete(client);
    }

    public Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Client not found with id: " + id));
    }

    private ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getName()
        );
    }
}