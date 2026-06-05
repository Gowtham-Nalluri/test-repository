package com.microservice.service;

import com.microservice.pojo.Order;
import com.microservice.pojo.Product;
import com.microservice.pojo.User;
import com.microservice.repository.OrderRepository;
import com.microservice.repository.ProductClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    ProductClient productClient;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    UserService userService;

    @CircuitBreaker(name = "productService" , fallbackMethod = "fallbackProduct")
    public Order createOrder(Order order){
        Product product = productClient.getProduct(order.getProductId());
        if(product == null)
            throw new RuntimeException("Product is not present");
        else if(product.getStock() < order.getQuantity())
            throw new RuntimeException("Out of stock !!");
        User user =  userService.getUserDetails(order.getUserId());
        double total = order.getQuantity() * product.getPrice();
        order.setTotalPrice(total);
        order.setOrderedBy(user.getUserName());
        productClient.updateProductStock(order.getProductId(), order.getQuantity());
        return orderRepository.save(order);
    }

    public Order getOrderDetailsById(String orderId){
        return orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order Not Found"));
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Order fallbackProduct(Order order, Exception ex) {
        order.setTotalPrice(Double.NaN);
        return order;
    }
}
