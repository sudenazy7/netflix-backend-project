package com.netflix.netflix.controller;

import com.netflix.netflix.repository.UserRepository;
import com.netflix.netflix.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /* 1. Users with subscription plan and end date */
    @GetMapping("/subscriptions")
    public List<Object[]> getUsersWithSubscriptions() {
        return userRepository.findUsersWithSubscriptions();
    }

    /* 6. Average rating given by each user */
    @GetMapping("/average-ratings")
    public List<Object[]> getAverageRatingsByUsers() {
        return userRepository.findAverageRatingByUsers();
    }

    /* 8. Active Premium users */
    @GetMapping("/premium-active")
    public List<Object[]> getActivePremiumUsers() {
        return userRepository.findActivePremiumUsers();
    }

    /* 10. Users who watched more than one content */
    @GetMapping("/most-active")
    public List<Object[]> getUsersWhoWatchedMoreThanOneContent() {
        return userRepository.findUsersWhoWatchedMoreThanOneContent();
    }

    /* (Opsiyonel) All users */
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
