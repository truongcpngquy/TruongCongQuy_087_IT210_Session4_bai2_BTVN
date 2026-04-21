package com.restaurant.bai2.service;

import com.restaurant.bai2.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {



    private final OrderRepository orderRepository;



    public OrderService(OrderRepository orderRepository) {

        this.orderRepository = orderRepository;

    }

    public String getAllOrders() {

        return orderRepository.getAllOrders();

    }



    public String getOrderById(Long id) {

        return orderRepository.getOrderById(id);

    }

}