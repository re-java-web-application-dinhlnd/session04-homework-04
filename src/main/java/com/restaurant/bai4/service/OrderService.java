package com.restaurant.bai4.service;

import com.restaurant.bai4.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String getProductsByCategoryAndLimit(String category, int limit){
        return orderRepository.findProductsByCategoryAndLimit(category, limit);
    }
}
