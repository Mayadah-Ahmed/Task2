package com.example.orders;

import org.springframework.stereotype.Service;

@Service
public class OrdersService {

    private final RestaurantClient restaurantClient;
    private final OrderRepository orderRepository;

    public OrdersService(
            RestaurantClient restaurantClient,
            OrderRepository orderRepository) {
        this.restaurantClient = restaurantClient;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(String customer, String item) {

        Double price = restaurantClient.getPrice(item);

        if (price == null) {
            throw new IllegalStateException(
                    "Restaurant Service returned no price"
            );
        }

        orderRepository.save(customer, item);

        return "Order for " + item + " costs " + price + " EGP";
    }
}