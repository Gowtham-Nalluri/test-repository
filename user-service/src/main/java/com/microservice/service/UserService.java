package com.microservice.service;

import com.microservice.pojo.User;
import com.microservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User saveUser(User user){
        return userRepository.save(user);
    }

    public Optional<User> getUserById(String userId){
        return userRepository.findById(userId);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll(Sort.by(Sort.Direction.ASC,"userId"));
    }

}
