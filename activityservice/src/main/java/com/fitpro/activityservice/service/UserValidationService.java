package com.fitpro.activityservice.service;

import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
public class UserValidationService {
    private final WebClient userWebClient;

    public boolean validateUser(String userId){
        try {
            return Boolean.TRUE.equals(this.userWebClient
                    .get()
                    .uri("/api/user/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block());
        }
        catch (WebClientResponseException e){
            if(e.getStatusCode() == HttpStatus.NOT_FOUND){
                throw new RuntimeException("User Not Found "+ userId);
            }
            if(e.getStatusCode() == HttpStatus.BAD_REQUEST){
                throw new RuntimeException("Bad Request "+ userId);
            }
        }
        return false;
    }
}
