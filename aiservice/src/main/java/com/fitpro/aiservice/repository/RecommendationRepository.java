package com.fitpro.aiservice.repository;

import com.fitpro.aiservice.model.Recommendation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends MongoRepository<Recommendation, String> {
    List<Recommendation> findAllByUserId(String userId);
    Recommendation findAllByActivityId(String activityId);
}
