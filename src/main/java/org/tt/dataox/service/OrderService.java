package org.tt.dataox.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tt.dataox.exception.OrderException;
import org.tt.dataox.model.Client;
import org.tt.dataox.model.Order;
import org.tt.dataox.model.request.OrderCreateRequest;
import org.tt.dataox.repository.ClientRepository;
import org.tt.dataox.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order create(OrderCreateRequest orderCreateRequest) throws InterruptedException {
        log.info("Creating new order with name: {}, providerId: {} consumerId: {}",
                orderCreateRequest.getName(), orderCreateRequest.getProviderId(), orderCreateRequest.getConsumerId());
        Client provider = clientRepository.findById(orderCreateRequest.getProviderId()).get();
        Client consumer = clientRepository.findById(orderCreateRequest.getConsumerId()).get();

        if (orderCreateRequest.getPrice().compareTo(BigDecimal.valueOf(0)) <= 0) {
            throw new OrderException("Price cannot be negative or zero");
        } else if (provider.getId().equals(consumer.getId())) {
            throw new OrderException("Provider and consumer cannot be the same");
        } else if (provider.getActive() == null || !provider.getActive()) {
            throw new OrderException("Provider is not active");
        } else if (consumer.getActive() == null || !consumer.getActive()) {
            throw new OrderException("Consumer is not active");
        } else if (consumer.getBalance().subtract(orderCreateRequest.getPrice()).compareTo(BigDecimal.valueOf(-1000)) < 0) {
            throw new OrderException("Insufficient balance in consumer");
        } else if (orderRepository
                .existsOrderByNameAndProviderIdAndConsumerId(orderCreateRequest.getName(), provider.getId(), consumer.getId())) {
            throw new OrderException("Order with this name already exists for this provider and consumer");
        }

        Order order = new Order();

        order.setName(orderCreateRequest.getName());
        order.setPrice(orderCreateRequest.getPrice());

        provider = changeProviderBalance(provider, order.getPrice());
        consumer = changeConsumerBalance(consumer, order.getPrice());
        order.setProvider(provider);
        order.setConsumer(consumer);

        LocalDateTime currentDateTime = LocalDateTime.now();
        order.setCreatedAt(currentDateTime);
        order.setProcessingStart(currentDateTime);
        Thread.sleep(((int) (Math.random() * 10) + 1) * 1000);
        order.setProcessingEnd(LocalDateTime.now());

        return orderRepository.save(order);
    }

    public List<Order> getAllOrdersForClientId(Long clientId) {
        log.info("Getting orders for client with id: {}", clientId);
        return orderRepository.findAllByProviderIdIsOrConsumerIdIs(clientId, clientId);
    }

    private Client changeProviderBalance(Client provider, BigDecimal orderPrice) {
        provider.setBalance(provider.getBalance().add(orderPrice));
        return clientRepository.save(provider);
    }

    private Client changeConsumerBalance(Client consumer, BigDecimal orderPrice) {
        consumer.setBalance(consumer.getBalance().subtract(orderPrice));
        return clientRepository.save(consumer);
    }
}
