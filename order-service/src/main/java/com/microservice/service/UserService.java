package com.microservice.service;

import com.microservice.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    public User getUserDetails(String userId){
        return webClientBuilder.build()
                .get()
                .uri("http://user-service/user/" + userId)
                .retrieve().bodyToMono(User.class).block();

    }
}
