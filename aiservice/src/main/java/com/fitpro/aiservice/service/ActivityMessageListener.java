package com.fitpro.aiservice.service;

import com.fitpro.aiservice.model.Activity;
import com.fitpro.aiservice.model.ActivityType;
import com.fitpro.aiservice.model.Recommendation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {
    private final GeminiService geminiService;
    private final RecommendationService recommendationService;

    private ArrayList<String> fillContent(String title){
        ArrayList<String> filler = new ArrayList<>();
        for(int i=0;i<3;i++){
            filler.add(geminiService.generateResponse(title+" "+i));
        }
        return filler;
    }

    @RabbitListener(queues = "activity.queue")
    public void processActivity(Activity activity){
        log.info("Received Activity:{}", activity.getId());
        Recommendation recommendation = new Recommendation();
        recommendation.setActivityId(activity.getId());
        recommendation.setUserId(activity.getUserId());
        recommendation.setActivityType(activity.getType());
        System.out.println(recommendation.getActivityType()+ " "+ activity.getType());
        recommendation.setRecommendation(geminiService.generateResponse("Recommendation"));
        recommendation.setImprovements(fillContent("Improvements"));
        recommendation.setSuggestion(fillContent("Suggestion"));
        recommendation.setSafety(fillContent("Safety"));
        recommendationService.saveRecommendation(recommendation);
    }

}
