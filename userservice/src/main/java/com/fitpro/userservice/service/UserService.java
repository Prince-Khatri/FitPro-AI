package com.fitpro.userservice.service;

import com.fitpro.userservice.dto.RegisterRequest;
import com.fitpro.userservice.dto.UserResponse;
import com.fitpro.userservice.model.UserRole;
import com.fitpro.userservice.model.Users;
import com.fitpro.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public UserResponse getUser(String userId) {
        Users users = this.userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Doesn't exist"));
        System.out.println(users);
        return new UserResponse(users);
    }

    public UserResponse register(RegisterRequest request) {
        if(this.userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email Already Exist.");
        }
        Users newUser = new Users();
        newUser.setEmail(request.getEmail());
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setPassword(request.getPassword());
        System.out.println(newUser);
        this.userRepository.save(newUser);
        return new UserResponse(newUser);
    }

    public boolean validate(String userId) {
        return this.userRepository.existsById(userId);
    }
}
