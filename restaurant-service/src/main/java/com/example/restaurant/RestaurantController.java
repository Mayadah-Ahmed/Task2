package com.example.restaurant;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RestaurantController {

    private final Map<String, Double> menuPrices = new HashMap<>(
            Map.of("pizza", 120.0, "burger", 90.0)
    );

    @GetMapping("/menu/price")
    public ResponseEntity<Double> price(@RequestParam String item) {
        Double price = menuPrices.get(item.toLowerCase());

        if (price == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(price);
    }
}
