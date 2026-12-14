package com.example.orders;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class OrdersController {

    private final RestTemplate restTemplate;
    private final List<String> orders = new ArrayList<>();

    public OrdersController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer,
                        @RequestParam String item) {
        try {
            Double price = restTemplate.getForObject(
                    "http://localhost:8081/menu/price?item={item}",
                    Double.class,
                    item
            );

            if (price == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Restaurant Service returned no price"
                );
            }

            orders.add(customer + ":" + item);
            return "Order for " + item + " costs " + price + " EGP";

        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        } catch (HttpClientErrorException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Could not retrieve the dish price from Restaurant Service",
                    e
            );
        } catch (org.springframework.web.client.ResourceAccessException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Restaurant Service is unavailable",
                    e
            );
        }
    }
}
