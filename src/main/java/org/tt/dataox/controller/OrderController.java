package org.tt.dataox.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.tt.dataox.model.Order;
import org.tt.dataox.model.request.OrderCreateRequest;
import org.tt.dataox.service.OrderService;

import java.util.List;

@Tag(name = "Orders", description = "Orders management controller")
@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Get all orders")
    @GetMapping(value = "/all")
    public List<Order> getAll() {
        return orderService.getAll();
    }

    @Operation(summary = "Get orders(provided/consumed) for client")
    @GetMapping(value = "/client")
    public List<Order> getClientOrders(@RequestParam Long clientId) {
        return orderService.getAllOrdersForClientId(clientId);
    }

    @Operation(summary = "Create new order")
    @PostMapping(value = "/create")
    public Order create(@RequestBody OrderCreateRequest orderCreateRequest) throws InterruptedException {
        return orderService.create(orderCreateRequest);
    }


}
