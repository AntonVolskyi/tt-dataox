package org.tt.dataox.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity(name = "clients")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String name;

    private String address;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean active;

    private LocalDateTime deactivatedAt;

    @Column(nullable = false, columnDefinition = "numeric default 0")
    private BigDecimal balance;

    @PrePersist
    protected void onCreate() {
        if (active == null) {
            active = true;
        }
        if (balance == null) {
            balance = BigDecimal.ZERO;
        }
    }
}