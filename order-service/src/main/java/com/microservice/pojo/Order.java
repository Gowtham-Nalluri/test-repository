package com.microservice.pojo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("order")
public class Order {
    @Id
    private String orderId;
    private String productId;
    private String userId;
    private Long quantity;
    private Double totalPrice;
    private String orderedBy;
}
