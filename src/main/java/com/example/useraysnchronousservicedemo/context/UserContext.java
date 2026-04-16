package com.example.useraysnchronousservicedemo.context;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.entity.UserEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserContext {
    private final List<UserEntity> existingUsers;
    private final List<UserRequest> userRequests;
}
