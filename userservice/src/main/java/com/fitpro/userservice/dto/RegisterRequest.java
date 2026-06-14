package com.fitpro.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Email is required.")
    @Email(message = "Email format not supported.")
    private String email;
    @NotBlank(message = "Password can't be blank.")
    @Size(min=6, message = "Min Password size is 6.")
    private String password;
    @NotBlank(message="First Name required.")
    private String firstName;
    private String lastName;


}
