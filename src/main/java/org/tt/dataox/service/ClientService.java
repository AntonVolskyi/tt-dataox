package org.tt.dataox.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.tt.dataox.exception.ClientException;
import org.tt.dataox.model.Client;
import org.tt.dataox.model.request.ClientCreateRequest;
import org.tt.dataox.model.request.ClientUpdateRequest;
import org.tt.dataox.repository.ClientRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

@Slf4j
@Service
@AllArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    public List<Client> search(String keyword) {
        log.info("Searching for clients with keyword: {}", keyword);
        if (Objects.isNull(keyword) || keyword.length() < 3) {
            throw new ClientException("Keyword must be at least 3 characters");
        }
        return clientRepository.search(keyword.toLowerCase());
    }

    public BigDecimal getBalance(Long id) {
        log.info("Getting balance for client with id: {}", id);
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ClientException("Client not found"));
        return client.getBalance();
    }

    public List<Client> getClientsWithBalanceBetween(BigDecimal from, BigDecimal to) {
        log.info("Getting clients with balance between {} and {}", from, to);
        return clientRepository.findAllByBalanceIsBetween(from, to);
    }

    public Client create(ClientCreateRequest clientCreateRequest) {
        log.info("Creating new client with email: {}", clientCreateRequest.getEmail());
        Client client = new Client();
        client.setEmail(clientCreateRequest.getEmail());
        client.setName(clientCreateRequest.getName());
        client.setAddress(clientCreateRequest.getAddress());
        client.setBalance(BigDecimal.valueOf(0));
        client.setActive(true);
        return clientRepository.save(client);
    }

    public Client update(ClientUpdateRequest clientUpdateRequest) {
        log.info("Updating client with id: {}", clientUpdateRequest.getId());
        Client client = clientRepository.findById(clientUpdateRequest.getId())
                .orElseThrow(() -> new ClientException("Client not found"));
        if (!Objects.isNull(clientUpdateRequest.getEmail())) {
            client.setEmail(clientUpdateRequest.getEmail());
        }
        if (!Objects.isNull(clientUpdateRequest.getName())) {
            client.setName(clientUpdateRequest.getName());
        }
        if (!Objects.isNull(clientUpdateRequest.getAddress())) {
            client.setAddress(clientUpdateRequest.getAddress());
        }
        return clientRepository.save(client);
    }

    public boolean deactivate(Long userId) {
        log.info("Deactivating client with id: {}", userId);
        Client client = clientRepository.findById(userId)
                .orElseThrow(() -> new ClientException("Client not found"));
        client.setActive(false);
        client.setDeactivatedAt(LocalDateTime.now());
        client = clientRepository.save(client);
        return !client.getActive();
    }
}
