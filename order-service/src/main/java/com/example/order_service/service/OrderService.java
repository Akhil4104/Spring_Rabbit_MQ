package com.example.order_service.service;

import com.example.order_service.entity.Order;
import com.example.order_service.messaging.OrderProducer;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repo;

    @Autowired
    private OrderProducer producer;

    public Order createOrder(Order order){
        Order saved=repo.save(order);
        producer.sendOrder(order.getBookId(),order.getQuantity());
        return saved;
    }
}
