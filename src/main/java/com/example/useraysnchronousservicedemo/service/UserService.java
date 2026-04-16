package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.entity.UserEntity;
import com.example.useraysnchronousservicedemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public List<UserEntity> getAllUsers() {
        return userRepository.getAllUsers();
    }
    public void updateAllUsers() {

    }
}
