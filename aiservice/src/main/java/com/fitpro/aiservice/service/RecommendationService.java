package com.fitpro.aiservice.service;

import com.fitpro.aiservice.model.Recommendation;
import com.fitpro.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    public List<Recommendation> getRecommendationByUserId(String userId) {
        System.out.println(userId);
        return this.recommendationRepository.findAllByUserId(userId);
    }

    public Recommendation getRecommendationByActivityId(String activityId) {
        return this.recommendationRepository.findAllByActivityId(activityId);
    }

    public void saveRecommendation(Recommendation recommendation){
        recommendationRepository.save(recommendation);
    }
}
