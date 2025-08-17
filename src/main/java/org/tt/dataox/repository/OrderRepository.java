package org.tt.dataox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tt.dataox.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findAllByProviderIdIsOrConsumerIdIs(Long providerId, Long consumerId);

    boolean existsOrderByNameAndProviderIdAndConsumerId(String name, Long providerId, Long consumerId);
}
