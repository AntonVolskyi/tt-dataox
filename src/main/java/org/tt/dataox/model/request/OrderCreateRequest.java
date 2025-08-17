package org.tt.dataox.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class OrderCreateRequest {
    @NotNull
    private Long providerId;

    @NotNull
    private Long consumerId;

    @NotBlank
    private String name;

    @NotNull
    private BigDecimal price;
}
