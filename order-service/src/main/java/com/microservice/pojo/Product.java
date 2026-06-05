package com.microservice.pojo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
public class Product {
    private String id;
    private String name;
    private Double price;
    private Long stock;
}
