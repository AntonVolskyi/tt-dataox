package org.tt.dataox.scenario.model;

import java.math.BigDecimal;

public record ScenarioOrderCreateRequest(Long providerId, Long consumerId, String name, BigDecimal price) {}
