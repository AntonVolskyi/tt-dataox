package org.tt.dataox.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.tt.dataox.model.Client;
import org.tt.dataox.model.request.ClientCreateRequest;
import org.tt.dataox.model.request.ClientUpdateRequest;
import org.tt.dataox.service.ClientService;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Clients", description = "Client management controller")
@RestController
@RequestMapping("/clients")
@AllArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @Operation(summary = "Get all users")
    @GetMapping(value = "/all")
    public List<Client> getAll() {
        return clientService.getAll();
    }

    @Operation(summary = "Search only active clients by name, email or address. Case insensitive")
    @GetMapping(value = "/search")
    public List<Client> search(@RequestParam String keyword) {
        return clientService.search(keyword);
    }

    @Operation(summary = "Get current client balance")
    @GetMapping(value = "/balance")
    public BigDecimal getBalance(@RequestParam Long id) {
        return clientService.getBalance(id);
    }

    @Operation(summary = "Find customers whose balance is in between")
    @GetMapping(value = "/balance/between")
    public List<Client> getActiveClients(@RequestParam BigDecimal from, @RequestParam BigDecimal to) {
        return clientService.getClientsWithBalanceBetween(from, to);
    }

    @Operation(summary = "Create a new user")
    @PostMapping(value = "/create")
    public Client create(@RequestBody ClientCreateRequest clientCreateRequest) {
        return clientService.create(clientCreateRequest);
    }

    @Operation(summary = "Update an existing user")
    @PostMapping(value = "/update")
    public Client update(@RequestBody ClientUpdateRequest clientUpdateRequest) {
        return clientService.update(clientUpdateRequest);
    }

    @Operation(summary = "Deactivate an existing user")
    @PostMapping(value = "/deactivate")
    public boolean deactivate(@RequestParam Long userId) {
        return clientService.deactivate(userId);
    }

}
