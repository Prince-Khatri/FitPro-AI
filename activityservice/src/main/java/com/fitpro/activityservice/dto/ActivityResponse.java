package com.fitpro.activityservice.dto;

import com.fitpro.activityservice.model.Activity;
import com.fitpro.activityservice.model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityResponse {
    private String id;
    private String userId;
    private ActivityType type;
    private Integer duration;
    private Integer caloriesBurn;
    private LocalDateTime startDate;
    private Map<String, Object> additionalMapping;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ActivityResponse(Activity activity){
        this.id= activity.getId();
        this.userId = activity.getUserId();
        this.type = activity.getType();
        this.duration = activity.getDuration();
        this.caloriesBurn = activity.getCaloriesBurn();
        this.additionalMapping = activity.getAdditionalMapping();
        this.startDate = activity.getStartDate();
        this.createdAt = activity.getCreatedAt();
        this.updatedAt = activity.getUpdatedAt();



    }
}
