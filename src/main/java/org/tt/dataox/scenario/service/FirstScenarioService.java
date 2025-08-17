package org.tt.dataox.scenario.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.tt.dataox.model.Client;
import org.tt.dataox.repository.ClientRepository;
import org.tt.dataox.scenario.model.ScenarioOrderCreateRequest;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
@Slf4j
public class FirstScenarioService {

    private final RestClient restClient;
    private final ClientRepository clientRepository;

    public void createNPlusOneIdenticalOrders() {

        Client provider = new Client();
        provider.setEmail("scenario1provider@mail.com");
        provider.setName("John");
        provider.setAddress("Canada");
        provider.setBalance(BigDecimal.valueOf(0));
        provider.setActive(true);
        provider = clientRepository.save(provider);

        Client consumer = new Client();
        consumer.setEmail("scenario1consumer@mail.com");
        consumer.setName("Clark");
        consumer.setAddress("Spain");
        consumer.setBalance(BigDecimal.valueOf(0));
        consumer.setActive(true);
        consumer = clientRepository.save(consumer);

        int n = ThreadLocalRandom.current().nextInt(5, 11);
        int total = n + 1;
        log.info("Creating {} identical orders (providerId={}, consumerId={}, name='{}', price=1)", total, provider.getId(), consumer.getId(), "scenario1");

        for (int i = 0; i < total; i++) {
            try {
                restClient.post()
                        .uri("/orders/create")
                        .body(new ScenarioOrderCreateRequest(provider.getId(), consumer.getId(), "scenario1", BigDecimal.ONE))
                        .retrieve()
                        .toBodilessEntity();
            } catch (Exception e) {
                log.error("Error creating order No:{}", i);
            }
        }

        log.info("Finished creating {} orders", total);
    }
}

