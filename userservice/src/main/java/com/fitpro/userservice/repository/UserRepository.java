package com.fitpro.userservice.repository;

import com.fitpro.userservice.model.Users;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users, String> {

    boolean existsByEmail(@NotBlank(message = "Email is required.") @Email(message = "Email format not supported.") String email);
    boolean existsById(@NonNull String id);
}
