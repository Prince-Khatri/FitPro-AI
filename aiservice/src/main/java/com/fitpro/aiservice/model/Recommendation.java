package com.fitpro.aiservice.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.jmx.export.annotation.ManagedNotifications;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Document(collection="recommendation")
@AllArgsConstructor
@NoArgsConstructor
public class Recommendation {
    @Id
    private String id;
    private String activityId;
    private String userId;
    private ActivityType activityType;
    private String recommendation;
    private List<String> improvements;
    private List<String> suggestion;
    private List<String> safety;

    @CreatedDate
    private LocalDateTime createdAt;
}
