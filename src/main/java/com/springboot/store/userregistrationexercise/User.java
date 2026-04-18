package com.springboot.store.userregistrationexercise;

public class User {
    public String name;
    public String email;
    public String password;
    public Long id;

    public User(String name, String email, String password, Long id) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.id = id;
    }
}
