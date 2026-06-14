package com.fitpro.aiservice.controller;


import com.fitpro.aiservice.model.Recommendation;
import com.fitpro.aiservice.service.RecommendationService;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;

    @GetMapping("/user/{userId}")
    ResponseEntity<List<Recommendation>> getRecommendationByUserId(@PathVariable String userId){
        System.out.println(userId);

        return ResponseEntity.ok(this.recommendationService.getRecommendationByUserId(userId));
    }

    @GetMapping("/activity/{activityId}")
    ResponseEntity<Recommendation> getRecommendationByActivityId(String activityId) {
        return ResponseEntity.ok(this.recommendationService.getRecommendationByActivityId(activityId));
    }
}
