package com.springboot.store.userregistrationexercise;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class UserService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }
    @PostConstruct
    public void init() {
        System.out.println("UserService init");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("UserService destroy");
    }
    public void registerUser(User user) {
        if(userRepository.getUser(user.email) != null) {
            throw new IllegalArgumentException("User already exists");
        }
        System.out.println("Registering user " + user.name + " to the repository..");
        userRepository.saveUser(user);
        notificationService.sendNotification("Welcome Aboard!", user.email);
    }
}
