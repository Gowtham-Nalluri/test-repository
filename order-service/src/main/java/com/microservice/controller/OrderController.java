package com.microservice.controller;

import com.microservice.pojo.Order;
import com.microservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping
    public Order create(@RequestBody Order order) {
        return orderService.createOrder(order);
    }

    @GetMapping("/{id}")
    public Order findOrderById(@PathVariable String id){
        return orderService.getOrderDetailsById(id);
    }

    @GetMapping
    public List<Order> finalAllOrders(){
        return orderService.getAllOrders();
    }
}
