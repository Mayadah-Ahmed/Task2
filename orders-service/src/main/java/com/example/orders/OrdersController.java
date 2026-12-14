package com.example.orders;

import org.springframework.web.bind.annotation.*;

@RestController
public class OrdersController {

    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @PostMapping("/orders")
    public String order(
            @RequestParam String customer,
            @RequestParam String item) {

        return ordersService.placeOrder(customer, item);
    }
}