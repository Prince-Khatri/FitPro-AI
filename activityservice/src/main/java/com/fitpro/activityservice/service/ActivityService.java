package com.fitpro.activityservice.service;

import com.fitpro.activityservice.dto.ActivityRequest;
import com.fitpro.activityservice.dto.ActivityResponse;
import com.fitpro.activityservice.model.Activity;
import com.fitpro.activityservice.model.ActivityType;
import com.fitpro.activityservice.repository.ActivityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ActivityService {
    @Autowired
    ActivityRepository activityRepository;
    @Autowired
    UserValidationService userValidationService;
    @Autowired
    RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    public ActivityResponse save(ActivityRequest request) {
        if(
            !this
            .userValidationService
            .validateUser(request.getUserId())
        ) throw new RuntimeException("User Doesn't Exist"+ request.getUserId());


        Activity newActivity = new Activity();
        newActivity.setUserId(request.getUserId());
        newActivity.setType(request.getType());
        newActivity.setDuration(request.getDuration());
        newActivity.setStartDate(request.getStartDate());
        newActivity.setCaloriesBurn(request.getCaloriesBurn());
        newActivity.setAdditionalMapping(request.getAdditionalMapping());

        newActivity = this.activityRepository.save(newActivity);
        try{
            rabbitTemplate.convertAndSend(exchange, routingKey, newActivity);
        } catch (Exception e) {
            log.error("Failed while sending activity Message: "+e);
        }
        return new ActivityResponse(newActivity);
    }

    public List<ActivityResponse> findAllByUserId(String userId){
        List<ActivityResponse> activityResponseList = new java.util.ArrayList<>(List.of());
        List<Activity> activitiesList = this.activityRepository.findAllByUserId(userId);
        for(Activity a:activitiesList){
            activityResponseList.add(new ActivityResponse(a));
        }
        return activityResponseList;

    }
}
