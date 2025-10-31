package com.example.c1tw.service;

public interface UserService {
    boolean emailExists(String email);
    void createUser(String displayName, String email, String rawPassword);
}
