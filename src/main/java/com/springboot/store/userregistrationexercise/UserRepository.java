package com.springboot.store.userregistrationexercise;

public interface UserRepository {
    void saveUser(User user);

    User getUser(String email);
}
