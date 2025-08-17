package org.tt.dataox.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity(name = "orders")
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"name", "provider_id", "consumer_id"}))
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "provider_id", referencedColumnName = "id")
    private Client provider;

    @ManyToOne
    @JoinColumn(name = "consumer_id", referencedColumnName = "id")
    private Client consumer;

    private BigDecimal price;

    private LocalDateTime createdAt;

    private LocalDateTime processingStart;

    private LocalDateTime processingEnd;
}
