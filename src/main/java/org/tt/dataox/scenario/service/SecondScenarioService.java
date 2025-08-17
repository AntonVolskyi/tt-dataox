package org.tt.dataox.scenario.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.tt.dataox.model.Client;
import org.tt.dataox.repository.ClientRepository;
import org.tt.dataox.scenario.model.ScenarioOrderCreateRequest;

import java.math.BigDecimal;

@Slf4j
@Service
@AllArgsConstructor
public class SecondScenarioService {

    private final RestClient restClient;
    private final ClientRepository clientRepository;

    public void createTenIdenticalOrdersWithPriceFrom100To10() {
        Client provider = new Client();
        provider.setEmail("scenario2provider@mail.com");
        provider.setName("Samantha");
        provider.setAddress("Australia");
        provider.setBalance(BigDecimal.valueOf(0));
        provider.setActive(true);
        provider = clientRepository.save(provider);

        Client consumer = new Client();
        consumer.setEmail("scenario2consumer@mail.com");
        consumer.setName("Ben");
        consumer.setAddress("Japan");
        consumer.setBalance(BigDecimal.valueOf(-970));
        consumer.setActive(true);
        consumer = clientRepository.save(consumer);

        log.info("Creating identical orders with price from 100 to 10 (providerId={}, consumerId={}, name='{}')", provider.getId(), consumer.getId(), "scenario2");

        for (int i = 0; i < 10; i++) {
            try {
                restClient.post()
                        .uri("/orders/create")
                        .body(new ScenarioOrderCreateRequest(provider.getId(), consumer.getId(), "scenario2", BigDecimal.valueOf(100 - (i * 10))))
                        .retrieve()
                        .toBodilessEntity();
            } catch (Exception e) {
                log.error("Error creating order No:{}", i);
            }
        }
        log.info("Finished creating orders");
    }
}
