package com.springboot.store.userregistrationexercise;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryUserRepository  implements UserRepository {
    private final Map<String, User> users = new HashMap<>();

    public User getUser(String email) {
        return users.getOrDefault(email, null);
    }
    @Override
    public void saveUser(User user) {
        String email = user.email;
        if(users.get(email) != null) {
            System.out.println("User already exists");
            return;
        }
        users.put(email, user);
    }
}
