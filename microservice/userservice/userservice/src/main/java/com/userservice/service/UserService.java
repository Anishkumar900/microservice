package com.userservice.service;

import com.userservice.model.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    List<User> getAllUser();
    User getUserById(Long id);
}
