package com.fitpro.activityservice.controller;

import com.fitpro.activityservice.dto.ActivityRequest;
import com.fitpro.activityservice.dto.ActivityResponse;
import com.fitpro.activityservice.model.Activity;
import com.fitpro.activityservice.service.ActivityService;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    @Autowired
    ActivityService activityService;
    @PostMapping("/new")
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request){
        System.out.println(request);
        return ResponseEntity.ok(this.activityService.save(request));
    }
    @GetMapping("/{userId}")
    public ResponseEntity<List<ActivityResponse>> findAllByUserId(@PathVariable String userId){
        return ResponseEntity.ok(
                this.activityService.findAllByUserId(userId)
        );
    }



}
