package org.tt.dataox.scenario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tt.dataox.scenario.service.FirstScenarioService;
import org.tt.dataox.scenario.service.SecondScenarioService;
import org.tt.dataox.scenario.service.ThirdScenarioService;

@Tag(name = "Scenario", description = "Scenario controller")
@Slf4j
@RestController
@RequestMapping("/scenarios")
@RequiredArgsConstructor
public class ScenarioController {

    private final FirstScenarioService firstScenarioService;
    private final SecondScenarioService secondScenarioService;
    private final ThirdScenarioService thirdScenarioService;

    @Operation(summary = "Runs first scenario. Creating n(5-10)+1 identical orders with price 1.")
    @GetMapping("/1")
    public void runFirstScenario() {
        log.info("Running first scenario");
        firstScenarioService.createNPlusOneIdenticalOrders();
        log.info("Finished first scenario");
    }

    @Operation(summary = "Runs second scenario. Creating 10 identical orders with price from 100 to 10.")
    @GetMapping("/2")
    public void runSecondScenario() {
        log.info("Running second scenario");
        secondScenarioService.createTenIdenticalOrdersWithPriceFrom100To10();
        log.info("Finished second scenario");
    }

    @Operation(summary = "Runs third scenario. Creating n(5-10)+1 identical orders and deactivate client.")
    @GetMapping("/3")
    public void runThirdScenario() {
        log.info("Running third scenario");
        thirdScenarioService.createNPlusOneDifferentOrdersAndDeactivateClient();
        log.info("Finished third scenario");
    }
}
