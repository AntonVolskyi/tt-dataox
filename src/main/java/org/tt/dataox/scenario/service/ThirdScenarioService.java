package org.tt.dataox.scenario.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.tt.dataox.model.Client;
import org.tt.dataox.repository.ClientRepository;
import org.tt.dataox.scenario.model.ScenarioOrderCreateRequest;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
@AllArgsConstructor
public class ThirdScenarioService {

    private final RestClient restClient;
    private final ClientRepository clientRepository;

    public void createNPlusOneDifferentOrdersAndDeactivateClient() {
        Client provider = new Client();
        provider.setEmail("scenario3provider@mail.com");
        provider.setName("Frank");
        provider.setAddress("Italy");
        provider.setBalance(BigDecimal.valueOf(0));
        provider.setActive(true);
        provider = clientRepository.save(provider);

        Client consumer = new Client();
        consumer.setEmail("scenario3consumer@mail.com");
        consumer.setName("Agatha");
        consumer.setAddress("United Kingdom");
        consumer.setBalance(BigDecimal.valueOf(0));
        consumer.setActive(true);
        consumer = clientRepository.save(consumer);

        int n = ThreadLocalRandom.current().nextInt(5, 11);
        int total = n + 1;
        int iterToDeactivate = total / 2;
        log.info("Creating {} different orders (providerId={}, consumerId={}) and deactivating client", total, provider.getId(), consumer.getId());

        for (int i = 0; i < total; i++) {
            if (i == iterToDeactivate) {
                Client finalConsumer = consumer;
                restClient.post()
                        .uri(uriBuilder -> uriBuilder
                                .path("/clients/deactivate")
                                .queryParam("userId", finalConsumer.getId())
                                .build()
                        )
                        .retrieve()
                        .toBodilessEntity();
            }
            try {
                restClient.post()
                        .uri("/orders/create")
                        .body(new ScenarioOrderCreateRequest(provider.getId(), consumer.getId(), "scenario3_" + i, BigDecimal.valueOf(25)))
                        .retrieve()
                        .toBodilessEntity();
            } catch (Exception e) {
                log.error("Error creating order No:{}", i);
            }
        }
        log.info("Finished creating {} orders", total);
    }
}
