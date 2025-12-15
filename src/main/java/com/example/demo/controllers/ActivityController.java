package com.example.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CreateUpdateActivityDto;
import com.example.demo.entities.Activity;
import com.example.demo.services.ActivityService;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("activity")
public class ActivityController {
    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @GetMapping("{id}/{start}/{end}")
    public List<Activity> getAllForDate(
            @PathVariable("id") Long id,
            @PathVariable("start") Long start,
            @PathVariable("end") Long end) throws BadRequestException {
        return this.activityService.getForDate(id, start, end);
    }

    @PostMapping
    public Activity create(@RequestBody CreateUpdateActivityDto data) throws BadRequestException {
        return this.activityService.create(data);
    }

    @DeleteMapping("{id}")
    public Activity delete(@PathVariable("id") Long id) throws BadRequestException {
        return this.activityService.delete(id);
    }

}
