package com.microservice.pojo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
public class User {
    private String userId;
    private String userName;
    private String emailId;
    private Long phoneNo;
}
