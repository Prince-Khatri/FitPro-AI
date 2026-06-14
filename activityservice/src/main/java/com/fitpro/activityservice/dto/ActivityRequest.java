package com.fitpro.activityservice.dto;

import com.fitpro.activityservice.model.ActivityType;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@ToString
public class  ActivityRequest {
    private String userId;
    private ActivityType type;
    private Integer duration;
    private Integer caloriesBurn;
    private LocalDateTime startDate;
    private Map<String, Object> additionalMapping;
}
