package com.example.demo.services;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CreateUpdateActivityDto;
import com.example.demo.entities.Activity;
import com.example.demo.entities.User;
import com.example.demo.repositories.ActivityRepository;
import com.example.demo.repositories.UserRepository;

@Service
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public ActivityService(ActivityRepository activityRepository, UserRepository userRepository) {
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    public List<Activity> getForDate(Long user_id, Long start, Long end) throws BadRequestException {
        try {
            User user = this.userRepository.findById(user_id).orElse(null);
            if (user == null) {
                throw new BadRequestException("User with this id does not exist");
            }

            return this.activityRepository.findAllForDate(user_id, start, end);
        } catch (Exception e) {
            throw new BadRequestException("Error in getForDate");
        }
    }

    public Activity create(CreateUpdateActivityDto data) throws BadRequestException {
        try {
            Activity activity = new Activity(data.getName(), data.getDescription(),
                    data.getTime_created(), data.getDuration(), data.getType(), data.getUser());
            return this.activityRepository.save(activity);
        } catch (Exception e) {
            throw new BadRequestException("Error on create");
        }
    }

    public Activity delete(Long id) throws BadRequestException {
        try {
            Activity activity = this.activityRepository.findById(id).orElse(null);
            if (activity == null) {
                throw new BadRequestException("Activity with this id does not exist");
            }
            this.activityRepository.delete(activity);
            return activity;
        } catch (Exception e) {
            throw new BadRequestException("Error in delete");
        }
    }
}
