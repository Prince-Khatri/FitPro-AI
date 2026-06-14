package com.fitpro.userservice.controller;

import com.fitpro.userservice.dto.RegisterRequest;
import com.fitpro.userservice.dto.UserResponse;
import com.fitpro.userservice.service.UserService;
import jakarta.validation.Valid;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    UserService userService;
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getuser(@PathVariable String userId){
        return ResponseEntity.ok(this.userService.getUser(userId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request){
       return ResponseEntity.ok(this.userService.register(request));
    }

    @GetMapping("/{userId}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userId){
        return ResponseEntity.ok(this.userService.validate(userId));
    }


}
