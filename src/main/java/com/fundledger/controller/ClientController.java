package com.fundledger.controller;

import com.fundledger.dto.ClientRequest;
import com.fundledger.dto.ClientResponse;
import com.fundledger.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponse create(
            @Valid @RequestBody ClientRequest request) {
        return clientService.create(request);
    }

    @GetMapping
    public List<ClientResponse> getAll() {
        return clientService.getAll();
    }

    @GetMapping("/{clientId}")
    public ClientResponse getById(@PathVariable Long clientId) {
        return clientService.getById(clientId);
    }

    @PutMapping("/{clientId}")
    public ClientResponse update(
            @PathVariable Long clientId,
            @Valid @RequestBody ClientRequest request) {
        return clientService.update(clientId, request);
    }

    @DeleteMapping("/{clientId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long clientId) {
        clientService.delete(clientId);
    }
}