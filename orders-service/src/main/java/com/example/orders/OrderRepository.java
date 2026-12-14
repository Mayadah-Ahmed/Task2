package com.example.orders;

public interface OrderRepository {
    void save(String customer, String item);
}