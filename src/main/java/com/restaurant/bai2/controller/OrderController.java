package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bai2/orders")

public class OrderController {

    private final OrderService orderService;



    public OrderController(OrderService orderService){

        this.orderService = orderService;

    }


    @GetMapping
    public String getAllOrders() {

        return orderService.getAllOrders();

    }



    @GetMapping("/{id}")
    public String getOrderById(@PathVariable Long id) {

        return orderService.getOrderById(id);

    }

}