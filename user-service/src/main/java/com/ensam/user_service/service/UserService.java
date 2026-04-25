package com.ensam.user_service.service;

import com.ensam.user_service.model.User;
import com.ensam.user_service.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

}
