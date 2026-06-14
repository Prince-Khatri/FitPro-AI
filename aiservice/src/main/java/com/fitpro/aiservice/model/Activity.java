package com.fitpro.aiservice.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


import java.time.LocalDateTime;
import java.util.Map;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Activity {
    private String id;
    private String userId;
    private Integer duration;
    private Integer caloriesBurn;
    private ActivityType type;
    private LocalDateTime startDate;
    private Map<String, Object> additionalMapping;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
